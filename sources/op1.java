// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements fe, j99, zx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ kp7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ op1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (kp7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // zx4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        sxa sxaVar = (sxa) this.c;
        ay4 ay4Var = (ay4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        pk pkVar = (pk) this.f;
        sxaVar.getClass();
        if (ay4Var.F1) {
            return;
        }
        sxaVar.f2.setLoading(true);
        ay4Var.G0(true);
        e0b u = e0b.u(sxaVar.a, pkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new kua(sxaVar, ay4Var, pkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // j99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final zla zlaVar = (zla) this.c;
        bja bjaVar = (bja) this.d;
        final Context context = (Context) this.e;
        wqb wqbVar = (wqb) this.f;
        lka lkaVar = zlaVar.T;
        kla klaVar = zlaVar.U;
        lla llaVar = zlaVar.V;
        mka mkaVar = zlaVar.d0;
        e eVar = zlaVar.y1;
        int i2 = bjaVar.F;
        if (i2 == 7) {
            if (view instanceof xdc) {
                int intValue = !mkaVar.e.isEmpty() ? ((Integer) mkaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = mkaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= mkaVar.d.participants.participants.size()) {
                    return;
                }
                zlaVar.O0(chatParticipant, false, view);
                return;
            }
            aa9 adapter = bjaVar.h.getAdapter();
            ska skaVar = zlaVar.m0;
            if (adapter == skaVar) {
                TLObject E = skaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = s67.B1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(ow6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof il6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{zlaVar.S.F()});
                re5 re5Var = new re5(bundle);
                re5Var.Z = new jja(zlaVar);
                eVar.presentFragment(re5Var);
                return;
            }
            if (view instanceof rx8) {
                TLRPC.Chat chat = ((rx8) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new zv1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = u2c.s1;
                        eVar.presentFragment(u2c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof tha)) {
            zlaVar.M0(i, view, ((tha) view).getMessage(), bjaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof wha)) {
            zlaVar.M0(i, view, ((wha) view).getMessage(), bjaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof pha)) {
            zlaVar.M0(i, view, ((pha) view).getMessage(), bjaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof by2)) {
            zlaVar.M0(i, view, (s67) ((by2) view).getParentObject(), bjaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof dma)) {
            final dma dmaVar = (dma) view;
            s67 messageObject = dmaVar.getMessageObject();
            if (messageObject != null && messageObject.o4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final ye7 t1 = ye7.t1(currentAccount);
                    final ie ieVar = new ie(3, null, context);
                    ieVar.q(200L);
                    t1.S0(new rfc() { // from class: nia
                        @Override // rfc
                        public final void a(Object obj) {
                            zla zlaVar2 = zla.this;
                            ie ieVar2 = ieVar;
                            final ye7 ye7Var = t1;
                            final Context context2 = context;
                            final dma dmaVar2 = dmaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            ieVar2.b(200L);
                            final boolean z2 = ye7Var.m4.l.f && !TextUtils.isEmpty(ye7Var.m4.X2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = zlaVar2.y1;
                                ai2 ai2Var = new ai2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ai2Var.setBackground(brb.L0(false));
                                ai2Var.e(nd6.M0(2131748204, null), "", zArr[0], false, false);
                                ai2Var.setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                                frameLayout.addView(ai2Var, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ai2Var.setOnClickListener(new df(zArr, (byte) 14));
                            }
                            e eVar3 = zlaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = nd6.M0(2131748195, null);
                            alertDialog$Builder.a.U = nd6.M0(z3 ? 2131748197 : 2131748198, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(nd6.M0(z3 ? 2131748196 : 2131752538, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(nd6.M0(2131748203, null), new fe() { // from class: ria
                                    @Override // fe
                                    public final void v(ie ieVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        wv5 wv5Var = new wv5(dma.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            wv5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            wv5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new xt9(ye7Var, wv5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = zlaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                zlaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            s67 s67Var = dmaVar.n;
            if (s67Var != null && s67Var.t2() && dmaVar.j0 == 0.0f && !dmaVar.n.P0) {
                dmaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    zlaVar.M0(i, view, messageObject, bjaVar.F);
                    return;
                }
                return;
            }
        }
        if (zla.j0(i2) && (view instanceof dma)) {
            s67 messageObject2 = ((dma) view).getMessageObject();
            if (messageObject2 != null) {
                zlaVar.M0(i, view, messageObject2, bjaVar.F);
                return;
            }
            return;
        }
        int i3 = bjaVar.F;
        if (i3 == 10) {
            if (((view instanceof rx8) || f2 < hm.L(60.0f)) && i >= 0 && i < lkaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) lkaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new zv1(bundle3));
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 15 && (view instanceof bd2)) {
                bd2 bd2Var = (bd2) view;
                s67 messageObject3 = bd2Var.getMessageObject();
                bjaVar.h.E0();
                int currentAccount2 = eVar.getCurrentAccount();
                ye7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j2));
                bw5 G = bw5.G(bjaVar, wqbVar, bd2Var);
                G.i0 = true;
                G.W(messageObject3.O3() ? 5 : 3);
                G.b(R.drawable.msg_message, nd6.M0(2131754873, null), new as6((Object) zlaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia n1 = s67.n1(messageObject3.k);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) n1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                G.b(R.drawable.msg_unvote, nd6.M0(2131743447, null), new oia(zlaVar, wqbVar, currentAccount2, messageObject3), false);
                            }
                            if (!s67.l3(messageObject3.k) && ((messageObject3.N3() && (!de2.T(N0) || N0.megagroup)) || (de2.T(N0) && !N0.megagroup && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                G.b(R.drawable.msg_pollstop, nd6.M0(messageObject3.b4() ? 2131744451 : 2131744456, null), new oia(zlaVar, wqbVar, messageObject3, currentAccount2), false);
                            }
                        }
                        G.a0();
                        return;
                    }
                }
                z = false;
                if (!z) {
                }
                G.a0();
                return;
            }
            return;
        }
        if (bjaVar.h.getAdapter() != llaVar) {
            if (zlaVar.F1) {
                if (klaVar.w.E == 0) {
                    klaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= klaVar.f.size()) {
                return;
            }
            fw9 fw9Var = (fw9) klaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            zv1 zv1Var = new zv1(bundle4);
            zv1Var.s4 = fw9Var.a;
            eVar.presentFragment(zv1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = llaVar.e;
            ArrayList arrayList2 = llaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = llaVar.e;
            if (i < size) {
                fw9 fw9Var2 = (fw9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                zv1 zv1Var2 = new zv1(bundle5);
                zv1Var2.s4 = fw9Var2.a;
                eVar.presentFragment(zv1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                s67 s67Var2 = (s67) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", s67Var2.e1());
                kja kjaVar = new kja(zlaVar, bundle6, size2);
                kjaVar.d8 = s67Var2.e1();
                eVar.presentFragment(kjaVar);
            }
        }
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                ((zv1) kp7Var).G9((TLRPC.TL_game) obj3, (s67) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                m4c m4cVar = (m4c) kp7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                kd kdVar = (kd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        m4cVar.l0.addAll(hashSet);
                        m4cVar.n();
                        d41.b0(m4cVar.s).U(nd6.J0(hashSet.size(), "TopicsDeleted"), false, new o39((Object) m4cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new wbb(m4cVar, arrayList, kdVar)).j();
                        ieVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            m4cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((sxa) kp7Var).k1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], ieVar.g(i, true, true), (uy4) obj);
                break;
        }
    }

    public /* synthetic */ op1(sxa sxaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, uy4 uy4Var) {
        this.a = (byte) 2;
        this.c = sxaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = uy4Var;
    }

    public /* synthetic */ op1(m4c m4cVar, ArrayList arrayList, long j, HashSet hashSet, kd kdVar) {
        this.a = (byte) 4;
        this.c = m4cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = kdVar;
    }

    public /* synthetic */ op1(zv1 zv1Var, TLRPC.TL_game tL_game, s67 s67Var, String str, long j) {
        this.a = (byte) 0;
        this.c = zv1Var;
        this.d = tL_game;
        this.e = s67Var;
        this.f = str;
        this.b = j;
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
