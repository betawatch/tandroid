// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up1 implements vd, qh9, j25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ tw7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ up1(zv1 zv1Var, TLRPC.TL_game tL_game, fc7 fc7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = zv1Var;
        this.d = tL_game;
        this.e = fc7Var;
        this.f = str;
        this.b = j;
    }

    @Override // j25
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        o6b o6bVar = (o6b) this.c;
        k25 k25Var = (k25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (k25Var.B1) {
            return;
        }
        o6bVar.b2.setLoading(true);
        k25Var.A0(true);
        a9b u = a9b.u(o6bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new g3b(o6bVar, k25Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // qh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final kua kuaVar = (kua) this.c;
        qra qraVar = (qra) this.d;
        final Context context = (Context) this.e;
        k0c k0cVar = (k0c) this.f;
        xsa xsaVar = kuaVar.G;
        vta vtaVar = kuaVar.H;
        wta wtaVar = kuaVar.I;
        ysa ysaVar = kuaVar.N;
        e eVar = kuaVar.h1;
        int i2 = qraVar.y;
        if (i2 == 7) {
            if (view instanceof wnc) {
                int intValue = !ysaVar.e.isEmpty() ? ((Integer) ysaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = ysaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= ysaVar.d.participants.participants.size()) {
                    return;
                }
                kuaVar.U0(chatParticipant, false, view);
                return;
            }
            gi9 adapter = qraVar.h.getAdapter();
            eta etaVar = kuaVar.U;
            if (adapter == etaVar) {
                TLObject E = etaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = fc7.F1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(j47.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof uq6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{kuaVar.F.F()});
                uj5 uj5Var = new uj5(bundle);
                uj5Var.X = new vra(kuaVar);
                eVar.presentFragment(uj5Var);
                return;
            }
            if (view instanceof d69) {
                TLRPC.Chat chat = ((d69) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new zv1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = scc.s1;
                        eVar.presentFragment(scc.G0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof jqa)) {
            kuaVar.S0(i, view, ((jqa) view).getMessage(), qraVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof mqa)) {
            kuaVar.S0(i, view, ((mqa) view).getMessage(), qraVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof fqa)) {
            kuaVar.S0(i, view, ((fqa) view).getMessage(), qraVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof jz2)) {
            kuaVar.S0(i, view, (fc7) ((jz2) view).getParentObject(), qraVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof nua)) {
            final nua nuaVar = (nua) view;
            fc7 messageObject = nuaVar.getMessageObject();
            if (messageObject != null && messageObject.y4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final pk7 u1 = pk7.u1(currentAccount);
                    final de deVar = new de(3, null, context);
                    deVar.r(200L);
                    u1.R0(new cqc() { // from class: fra
                        @Override // cqc
                        public final void a(Object obj) {
                            kua kuaVar2 = kua.this;
                            de deVar2 = deVar;
                            final pk7 pk7Var = u1;
                            final Context context2 = context;
                            final nua nuaVar2 = nuaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            deVar2.b(200L);
                            final boolean z2 = pk7Var.n4.l.f && !TextUtils.isEmpty(pk7Var.n4.e3.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = kuaVar2.h1;
                                dj2 dj2Var = new dj2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                dj2Var.setBackground(p0c.L0(false));
                                dj2Var.e(wi6.M0(2131748151, null), "", zArr[0], false, false);
                                dj2Var.setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                frameLayout.addView(dj2Var, o6f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                dj2Var.setOnClickListener(new xe(zArr, (byte) 14));
                            }
                            e eVar3 = kuaVar2.h1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = wi6.M0(2131748142, null);
                            alertDialog$Builder.a.U = wi6.M0(z3 ? 2131748144 : 2131748145, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(wi6.M0(z3 ? 2131748143 : 2131752564, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(wi6.M0(2131748150, null), new vd() { // from class: jra
                                    @Override // vd
                                    public final void u(de deVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        b16 b16Var = new b16(nua.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            b16Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            b16Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.J0(i3, T == null ? null : T.getResourceProvider(), new co9(pk7Var, b16Var, (byte) 12), context2);
                                    }
                                });
                            }
                            e eVar4 = kuaVar2.h1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                kuaVar2.h1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            fc7 fc7Var = nuaVar.n;
            if (fc7Var != null && fc7Var.y2() && nuaVar.j0 == 0.0f && !nuaVar.n.P0) {
                nuaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    kuaVar.S0(i, view, messageObject, qraVar.y);
                    return;
                }
                return;
            }
        }
        if (kua.m0(i2) && (view instanceof nua)) {
            fc7 messageObject2 = ((nua) view).getMessageObject();
            if (messageObject2 != null) {
                kuaVar.S0(i, view, messageObject2, qraVar.y);
                return;
            }
            return;
        }
        int i3 = qraVar.y;
        if (i3 == 10) {
            if (((view instanceof d69) || f2 < bm.M(60.0f)) && i >= 0 && i < xsaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) xsaVar.d.get(i);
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
        if (i3 == 11) {
            if (qraVar.h.getAdapter() != wtaVar) {
                if (kuaVar.o1) {
                    if (vtaVar.w.E == 0) {
                        vtaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= vtaVar.f.size()) {
                    return;
                }
                g4a g4aVar = (g4a) vtaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                zv1 zv1Var = new zv1(bundle4);
                zv1Var.t4 = g4aVar.a;
                eVar.presentFragment(zv1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = wtaVar.e;
                ArrayList arrayList2 = wtaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = wtaVar.e;
                if (i < size) {
                    g4a g4aVar2 = (g4a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    zv1 zv1Var2 = new zv1(bundle5);
                    zv1Var2.t4 = g4aVar2.a;
                    eVar.presentFragment(zv1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    fc7 fc7Var2 = (fc7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", fc7Var2.i1());
                    xra xraVar = new xra(kuaVar, bundle6, size2);
                    xraVar.g8 = fc7Var2.i1();
                    eVar.presentFragment(xraVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof yd2)) {
            yd2 yd2Var = (yd2) view;
            fc7 messageObject3 = yd2Var.getMessageObject();
            qraVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            pk7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            g16 I = g16.I(qraVar, k0cVar, yd2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                im0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.Y3() ? 5 : 3);
            I.b(R.drawable.msg_message, wi6.M0(2131754873, null), new kx6((Object) kuaVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia r1 = fc7.r1(messageObject3.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) r1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, wi6.M0(2131743301, null), new gra(kuaVar, k0cVar, currentAccount2, messageObject3), false);
                        }
                        if (!fc7.v3(messageObject3.k) && ((messageObject3.X3() && (!bf2.T(M0) || M0.megagroup)) || (bf2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, wi6.M0(messageObject3.l4() ? 2131744307 : 2131744312, null), new gra(kuaVar, k0cVar, messageObject3, currentAccount2), false);
                        }
                    }
                    I.c0();
                }
            }
            z = false;
            if (!z) {
            }
            I.c0();
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                ((zv1) tw7Var).E9((TLRPC.TL_game) obj3, (fc7) obj2, (String) obj, this.b);
                break;
            case 4:
                ((o6b) tw7Var).i1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (e35) obj);
                break;
            default:
                kec kecVar = (kec) tw7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        kecVar.l0.addAll(hashSet);
                        kecVar.n();
                        j41.b0(kecVar.s).U(wi6.J0(hashSet.size(), "TopicsDeleted"), false, new zb9((Object) kecVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new ijb(kecVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            kecVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    public /* synthetic */ up1(tw7 tw7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ up1(o6b o6bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, e35 e35Var) {
        this.a = (byte) 4;
        this.c = o6bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = e35Var;
    }

    public /* synthetic */ up1(kec kecVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = kecVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
