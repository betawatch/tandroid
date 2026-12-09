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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements vd, we9, i15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ zu7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ aq1(kw1 kw1Var, TLRPC.TL_game tL_game, pa7 pa7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = kw1Var;
        this.d = tL_game;
        this.e = pa7Var;
        this.f = str;
        this.b = j;
    }

    @Override // i15
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        h3b h3bVar = (h3b) this.c;
        j15 j15Var = (j15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        h3bVar.getClass();
        if (j15Var.B1) {
            return;
        }
        h3bVar.b2.setLoading(true);
        j15Var.A0(true);
        s5b u = s5b.u(h3bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new b0b(h3bVar, j15Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // we9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final kra kraVar = (kra) this.c;
        loa loaVar = (loa) this.d;
        final Context context = (Context) this.e;
        iwb iwbVar = (iwb) this.f;
        vpa vpaVar = kraVar.T;
        vqa vqaVar = kraVar.U;
        wqa wqaVar = kraVar.V;
        wpa wpaVar = kraVar.d0;
        e eVar = kraVar.y1;
        int i2 = loaVar.F;
        if (i2 == 7) {
            if (view instanceof kjc) {
                int intValue = !wpaVar.e.isEmpty() ? ((Integer) wpaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = wpaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= wpaVar.d.participants.participants.size()) {
                    return;
                }
                kraVar.S0(chatParticipant, false, view);
                return;
            }
            mf9 adapter = loaVar.h.getAdapter();
            cqa cqaVar = kraVar.m0;
            if (adapter == cqaVar) {
                TLObject E = cqaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = pa7.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(j07.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof gp6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{kraVar.S.F()});
                ki5 ki5Var = new ki5(bundle);
                ki5Var.Z = new toa(kraVar);
                eVar.presentFragment(ki5Var);
                return;
            }
            if (view instanceof m39) {
                TLRPC.Chat chat = ((m39) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new kw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = f8c.s1;
                        eVar.presentFragment(f8c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof dna)) {
            kraVar.Q0(i, view, ((dna) view).getMessage(), loaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof gna)) {
            kraVar.Q0(i, view, ((gna) view).getMessage(), loaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof yma)) {
            kraVar.Q0(i, view, ((yma) view).getMessage(), loaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof cz2)) {
            kraVar.Q0(i, view, (pa7) ((cz2) view).getParentObject(), loaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof ora)) {
            final ora oraVar = (ora) view;
            pa7 messageObject = oraVar.getMessageObject();
            if (messageObject != null && messageObject.p4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final xi7 s1 = xi7.s1(currentAccount);
                    final de deVar = new de(3, null, context);
                    deVar.r(200L);
                    s1.R0(new glc() { // from class: xna
                        @Override // glc
                        public final void a(Object obj) {
                            kra kraVar2 = kra.this;
                            de deVar2 = deVar;
                            final xi7 xi7Var = s1;
                            final Context context2 = context;
                            final ora oraVar2 = oraVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            deVar2.b(200L);
                            final boolean z2 = xi7Var.n4.l.f && !TextUtils.isEmpty(xi7Var.n4.a3.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = kraVar2.y1;
                                ri2 ri2Var = new ri2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ri2Var.setBackground(nwb.M0(false));
                                ri2Var.e(kh6.M0(2131748217, null), "", zArr[0], false, false);
                                ri2Var.setPadding(kh6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, kh6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                frameLayout.addView(ri2Var, k1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ri2Var.setOnClickListener(new xe(zArr, (byte) 14));
                            }
                            e eVar3 = kraVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = kh6.M0(2131748208, null);
                            alertDialog$Builder.a.U = kh6.M0(z3 ? 2131748210 : 2131748211, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(kh6.M0(z3 ? 2131748209 : 2131752563, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(kh6.M0(2131748216, null), new vd() { // from class: boa
                                    @Override // vd
                                    public final void m(de deVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        rz5 rz5Var = new rz5(ora.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            rz5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            rz5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new jp9(xi7Var, rz5Var, (byte) 8), context2);
                                    }
                                });
                            }
                            e eVar4 = kraVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                kraVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            pa7 pa7Var = oraVar.n;
            if (pa7Var != null && pa7Var.u2() && oraVar.j0 == 0.0f && !oraVar.n.P0) {
                oraVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    kraVar.Q0(i, view, messageObject, loaVar.F);
                    return;
                }
                return;
            }
        }
        if (kra.m0(i2) && (view instanceof ora)) {
            pa7 messageObject2 = ((ora) view).getMessageObject();
            if (messageObject2 != null) {
                kraVar.Q0(i, view, messageObject2, loaVar.F);
                return;
            }
            return;
        }
        int i3 = loaVar.F;
        if (i3 == 10) {
            if (((view instanceof m39) || f2 < bm.M(60.0f)) && i >= 0 && i < vpaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) vpaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new kw1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (loaVar.h.getAdapter() != wqaVar) {
                if (kraVar.F1) {
                    if (vqaVar.w.E == 0) {
                        vqaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= vqaVar.f.size()) {
                    return;
                }
                j1a j1aVar = (j1a) vqaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                kw1 kw1Var = new kw1(bundle4);
                kw1Var.s4 = j1aVar.a;
                eVar.presentFragment(kw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = wqaVar.e;
                ArrayList arrayList2 = wqaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = wqaVar.e;
                if (i < size) {
                    j1a j1aVar2 = (j1a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    kw1 kw1Var2 = new kw1(bundle5);
                    kw1Var2.s4 = j1aVar2.a;
                    eVar.presentFragment(kw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    pa7 pa7Var2 = (pa7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", pa7Var2.f1());
                    uoa uoaVar = new uoa(kraVar, bundle6, size2);
                    uoaVar.e8 = pa7Var2.f1();
                    eVar.presentFragment(uoaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof vd2)) {
            vd2 vd2Var = (vd2) view;
            pa7 messageObject3 = vd2Var.getMessageObject();
            loaVar.h.G0();
            int currentAccount2 = eVar.getCurrentAccount();
            xi7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            wz5 I = wz5.I(loaVar, iwbVar, vd2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                im0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.P3() ? 5 : 3);
            I.b(R.drawable.msg_message, kh6.M0(2131754873, null), new vv6((Object) kraVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = pa7.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, kh6.M0(2131743412, null), new yna(kraVar, iwbVar, currentAccount2, messageObject3), false);
                        }
                        if (!pa7.m3(messageObject3.k) && ((messageObject3.O3() && (!we2.T(M0) || M0.megagroup)) || (we2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, kh6.M0(messageObject3.c4() ? 2131744416 : 2131744421, null), new yna(kraVar, iwbVar, messageObject3, currentAccount2), false);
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
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                ((kw1) zu7Var).F9((TLRPC.TL_game) obj3, (pa7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((h3b) zu7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (d25) obj);
                break;
            default:
                x9c x9cVar = (x9c) zu7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        x9cVar.l0.addAll(hashSet);
                        x9cVar.n();
                        m41.b0(x9cVar.s).U(kh6.J0(hashSet.size(), "TopicsDeleted"), false, new g99((Object) x9cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new rqb(x9cVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            x9cVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    public /* synthetic */ aq1(zu7 zu7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ aq1(h3b h3bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, d25 d25Var) {
        this.a = (byte) 3;
        this.c = h3bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = d25Var;
    }

    public /* synthetic */ aq1(x9c x9cVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = x9cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
