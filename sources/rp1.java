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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp1 implements nd, bc9, qz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ as7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (as7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // qz4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        q0b q0bVar = (q0b) this.c;
        rz4 rz4Var = (rz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        xj xjVar = (xj) this.f;
        q0bVar.getClass();
        if (rz4Var.B1) {
            return;
        }
        q0bVar.b2.setLoading(true);
        rz4Var.A0(true);
        c3b u = c3b.u(q0bVar.a, xjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new hxa(q0bVar, rz4Var, xjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final uoa uoaVar = (uoa) this.c;
        wla wlaVar = (wla) this.d;
        final Context context = (Context) this.e;
        stb stbVar = (stb) this.f;
        gna gnaVar = uoaVar.T;
        foa foaVar = uoaVar.U;
        goa goaVar = uoaVar.V;
        hna hnaVar = uoaVar.d0;
        e eVar = uoaVar.y1;
        int i2 = wlaVar.F;
        if (i2 == 7) {
            if (view instanceof vgc) {
                int intValue = !hnaVar.e.isEmpty() ? ((Integer) hnaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = hnaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= hnaVar.d.participants.participants.size()) {
                    return;
                }
                uoaVar.S0(chatParticipant, false, view);
                return;
            }
            sc9 adapter = wlaVar.h.getAdapter();
            nna nnaVar = uoaVar.m0;
            if (adapter == nnaVar) {
                TLObject E = nnaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = u87.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(x07.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof jn6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{uoaVar.S.F()});
                tg5 tg5Var = new tg5(bundle);
                tg5Var.Z = new ema(uoaVar);
                eVar.presentFragment(tg5Var);
                return;
            }
            if (view instanceof m09) {
                TLRPC.Chat chat = ((m09) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new cw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = r5c.s1;
                        eVar.presentFragment(r5c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof oka)) {
            uoaVar.Q0(i, view, ((oka) view).getMessage(), wlaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof rka)) {
            uoaVar.Q0(i, view, ((rka) view).getMessage(), wlaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof kka)) {
            uoaVar.Q0(i, view, ((kka) view).getMessage(), wlaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof ty2)) {
            uoaVar.Q0(i, view, (u87) ((ty2) view).getParentObject(), wlaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof yoa)) {
            final yoa yoaVar = (yoa) view;
            u87 messageObject = yoaVar.getMessageObject();
            if (messageObject != null && messageObject.p4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final ah7 s1 = ah7.s1(currentAccount);
                    final qd qdVar = new qd(3, null, context);
                    qdVar.q(200L);
                    s1.R0(new qic() { // from class: jla
                        @Override // qic
                        public final void a(Object obj) {
                            uoa uoaVar2 = uoa.this;
                            qd qdVar2 = qdVar;
                            final ah7 ah7Var = s1;
                            final Context context2 = context;
                            final yoa yoaVar2 = yoaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            qdVar2.b(200L);
                            final boolean z2 = ah7Var.n4.l.f && !TextUtils.isEmpty(ah7Var.n4.Z2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = uoaVar2.y1;
                                ji2 ji2Var = new ji2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ji2Var.setBackground(wtb.L0(false));
                                ji2Var.e(qf6.M0(2131748225, null), "", zArr[0], false, false);
                                ji2Var.setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                frameLayout.addView(ji2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ji2Var.setOnClickListener(new le(zArr, (byte) 14));
                            }
                            e eVar3 = uoaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = qf6.M0(2131748216, null);
                            alertDialog$Builder.a.U = qf6.M0(z3 ? 2131748218 : 2131748219, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(qf6.M0(z3 ? 2131748217 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(qf6.M0(2131748224, null), new nd() { // from class: nla
                                    @Override // nd
                                    public final void n(qd qdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        yx5 yx5Var = new yx5(yoa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            yx5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            yx5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new pw9(ah7Var, yx5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = uoaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                uoaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            u87 u87Var = yoaVar.n;
            if (u87Var != null && u87Var.u2() && yoaVar.j0 == 0.0f && !yoaVar.n.P0) {
                yoaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    uoaVar.Q0(i, view, messageObject, wlaVar.F);
                    return;
                }
                return;
            }
        }
        if (uoa.m0(i2) && (view instanceof yoa)) {
            u87 messageObject2 = ((yoa) view).getMessageObject();
            if (messageObject2 != null) {
                uoaVar.Q0(i, view, messageObject2, wlaVar.F);
                return;
            }
            return;
        }
        int i3 = wlaVar.F;
        if (i3 == 10) {
            if (((view instanceof m09) || f2 < pl.M(60.0f)) && i >= 0 && i < gnaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) gnaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new cw1(bundle3));
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 15 && (view instanceof md2)) {
                md2 md2Var = (md2) view;
                u87 messageObject3 = md2Var.getMessageObject();
                wlaVar.h.G0();
                int currentAccount2 = eVar.getCurrentAccount();
                ah7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                dy5 I = dy5.I(wlaVar, stbVar, md2Var);
                I.n0 = true;
                I.Y(messageObject3.P3() ? 5 : 3);
                I.b(R.drawable.msg_message, qf6.M0(2131754873, null), new au6((Object) uoaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia o1 = u87.o1(messageObject3.k);
                    if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, qf6.M0(2131743462, null), new kla(uoaVar, stbVar, currentAccount2, messageObject3), false);
                            }
                            if (!u87.m3(messageObject3.k) && ((messageObject3.O3() && (!oe2.T(M0) || M0.megagroup)) || (oe2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, qf6.M0(messageObject3.c4() ? 2131744466 : 2131744471, null), new kla(uoaVar, stbVar, messageObject3, currentAccount2), false);
                            }
                        }
                        I.c0();
                        return;
                    }
                }
                z = false;
                if (!z) {
                }
                I.c0();
                return;
            }
            return;
        }
        if (wlaVar.h.getAdapter() != goaVar) {
            if (uoaVar.F1) {
                if (foaVar.w.E == 0) {
                    foaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= foaVar.f.size()) {
                return;
            }
            wy9 wy9Var = (wy9) foaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            cw1 cw1Var = new cw1(bundle4);
            cw1Var.s4 = wy9Var.a;
            eVar.presentFragment(cw1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = goaVar.e;
            ArrayList arrayList2 = goaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = goaVar.e;
            if (i < size) {
                wy9 wy9Var2 = (wy9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                cw1 cw1Var2 = new cw1(bundle5);
                cw1Var2.s4 = wy9Var2.a;
                eVar.presentFragment(cw1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                u87 u87Var2 = (u87) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", u87Var2.f1());
                fma fmaVar = new fma(uoaVar, bundle6, size2);
                fmaVar.e8 = u87Var2.f1();
                eVar.presentFragment(fmaVar);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ((cw1) as7Var).F9((TLRPC.TL_game) obj3, (u87) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                j7c j7cVar = (j7c) as7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                sc scVar = (sc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        j7cVar.l0.addAll(hashSet);
                        j7cVar.n();
                        c41.b0(j7cVar.s).U(qf6.J0(hashSet.size(), "TopicsDeleted"), false, new j69((Object) j7cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new ieb(j7cVar, arrayList, scVar)).j();
                        qdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            j7cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((q0b) as7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], qdVar.g(i, true, true), (l05) obj);
                break;
        }
    }

    public /* synthetic */ rp1(q0b q0bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, l05 l05Var) {
        this.a = (byte) 2;
        this.c = q0bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = l05Var;
    }

    public /* synthetic */ rp1(j7c j7cVar, ArrayList arrayList, long j, HashSet hashSet, sc scVar) {
        this.a = (byte) 4;
        this.c = j7cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = scVar;
    }

    public /* synthetic */ rp1(cw1 cw1Var, TLRPC.TL_game tL_game, u87 u87Var, String str, long j) {
        this.a = (byte) 0;
        this.c = cw1Var;
        this.d = tL_game;
        this.e = u87Var;
        this.f = str;
        this.b = j;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
