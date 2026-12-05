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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp1 implements nd, id9, yz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ nt7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (nt7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // yz4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        d2b d2bVar = (d2b) this.c;
        zz4 zz4Var = (zz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        xj xjVar = (xj) this.f;
        d2bVar.getClass();
        if (zz4Var.B1) {
            return;
        }
        d2bVar.b2.setLoading(true);
        zz4Var.A0(true);
        o4b u = o4b.u(d2bVar.a, xjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new vya(d2bVar, zz4Var, xjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // id9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final bqa bqaVar = (bqa) this.c;
        ena enaVar = (ena) this.d;
        final Context context = (Context) this.e;
        hvb hvbVar = (hvb) this.f;
        ooa ooaVar = bqaVar.T;
        mpa mpaVar = bqaVar.U;
        npa npaVar = bqaVar.V;
        poa poaVar = bqaVar.d0;
        e eVar = bqaVar.y1;
        int i2 = enaVar.F;
        if (i2 == 7) {
            if (view instanceof kic) {
                int intValue = !poaVar.e.isEmpty() ? ((Integer) poaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = poaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= poaVar.d.participants.participants.size()) {
                    return;
                }
                bqaVar.S0(chatParticipant, false, view);
                return;
            }
            yd9 adapter = enaVar.h.getAdapter();
            voa voaVar = bqaVar.m0;
            if (adapter == voaVar) {
                TLObject E = voaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = e97.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(wx6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof tn6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{bqaVar.S.F()});
                ah5 ah5Var = new ah5(bundle);
                ah5Var.Z = new mna(bqaVar);
                eVar.presentFragment(ah5Var);
                return;
            }
            if (view instanceof t19) {
                TLRPC.Chat chat = ((t19) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new bw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = f7c.s1;
                        eVar.presentFragment(f7c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof vla)) {
            bqaVar.Q0(i, view, ((vla) view).getMessage(), enaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof yla)) {
            bqaVar.Q0(i, view, ((yla) view).getMessage(), enaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof qla)) {
            bqaVar.Q0(i, view, ((qla) view).getMessage(), enaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof sy2)) {
            bqaVar.Q0(i, view, (e97) ((sy2) view).getParentObject(), enaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof fqa)) {
            final fqa fqaVar = (fqa) view;
            e97 messageObject = fqaVar.getMessageObject();
            if (messageObject != null && messageObject.p4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final kh7 s1 = kh7.s1(currentAccount);
                    final qd qdVar = new qd(3, null, context);
                    qdVar.q(200L);
                    s1.R0(new fkc() { // from class: qma
                        @Override // fkc
                        public final void a(Object obj) {
                            bqa bqaVar2 = bqa.this;
                            qd qdVar2 = qdVar;
                            final kh7 kh7Var = s1;
                            final Context context2 = context;
                            final fqa fqaVar2 = fqaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            qdVar2.b(200L);
                            final boolean z2 = kh7Var.n4.l.f && !TextUtils.isEmpty(kh7Var.n4.a3.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = bqaVar2.y1;
                                ii2 ii2Var = new ii2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ii2Var.setBackground(lvb.L0(false));
                                ii2Var.e(ag6.M0(2131748225, null), "", zArr[0], false, false);
                                ii2Var.setPadding(ag6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, ag6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                                frameLayout.addView(ii2Var, j0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ii2Var.setOnClickListener(new le(zArr, (byte) 14));
                            }
                            e eVar3 = bqaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = ag6.M0(2131748216, null);
                            alertDialog$Builder.a.U = ag6.M0(z3 ? 2131748218 : 2131748219, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(ag6.M0(z3 ? 2131748217 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(ag6.M0(2131748224, null), new nd() { // from class: uma
                                    @Override // nd
                                    public final void n(qd qdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        iy5 iy5Var = new iy5(fqa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            iy5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            iy5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new xx9(kh7Var, iy5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = bqaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                bqaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            e97 e97Var = fqaVar.n;
            if (e97Var != null && e97Var.u2() && fqaVar.j0 == 0.0f && !fqaVar.n.P0) {
                fqaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    bqaVar.Q0(i, view, messageObject, enaVar.F);
                    return;
                }
                return;
            }
        }
        if (bqa.m0(i2) && (view instanceof fqa)) {
            e97 messageObject2 = ((fqa) view).getMessageObject();
            if (messageObject2 != null) {
                bqaVar.Q0(i, view, messageObject2, enaVar.F);
                return;
            }
            return;
        }
        int i3 = enaVar.F;
        if (i3 == 10) {
            if (((view instanceof t19) || f2 < pl.M(60.0f)) && i >= 0 && i < ooaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) ooaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new bw1(bundle3));
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 15 && (view instanceof ld2)) {
                ld2 ld2Var = (ld2) view;
                e97 messageObject3 = ld2Var.getMessageObject();
                enaVar.h.G0();
                int currentAccount2 = eVar.getCurrentAccount();
                kh7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                ny5 I = ny5.I(enaVar, hvbVar, ld2Var);
                I.t0 = true;
                I.Y(messageObject3.P3() ? 5 : 3);
                I.b(R.drawable.msg_message, ag6.M0(2131754873, null), new ku6((Object) bqaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia o1 = e97.o1(messageObject3.k);
                    if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, ag6.M0(2131743420, null), new rma(bqaVar, hvbVar, currentAccount2, messageObject3), false);
                            }
                            if (!e97.m3(messageObject3.k) && ((messageObject3.O3() && (!ne2.T(M0) || M0.megagroup)) || (ne2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, ag6.M0(messageObject3.c4() ? 2131744424 : 2131744429, null), new rma(bqaVar, hvbVar, messageObject3, currentAccount2), false);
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
        if (enaVar.h.getAdapter() != npaVar) {
            if (bqaVar.F1) {
                if (mpaVar.w.E == 0) {
                    mpaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= mpaVar.f.size()) {
                return;
            }
            d0a d0aVar = (d0a) mpaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            bw1 bw1Var = new bw1(bundle4);
            bw1Var.s4 = d0aVar.a;
            eVar.presentFragment(bw1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = npaVar.e;
            ArrayList arrayList2 = npaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = npaVar.e;
            if (i < size) {
                d0a d0aVar2 = (d0a) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                bw1 bw1Var2 = new bw1(bundle5);
                bw1Var2.s4 = d0aVar2.a;
                eVar.presentFragment(bw1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                e97 e97Var2 = (e97) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", e97Var2.f1());
                nna nnaVar = new nna(bqaVar, bundle6, size2);
                nnaVar.e8 = e97Var2.f1();
                eVar.presentFragment(nnaVar);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                ((bw1) nt7Var).F9((TLRPC.TL_game) obj3, (e97) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                x8c x8cVar = (x8c) nt7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                sc scVar = (sc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        x8cVar.l0.addAll(hashSet);
                        x8cVar.n();
                        c41.b0(x8cVar.s).U(ag6.J0(hashSet.size(), "TopicsDeleted"), false, new s79((Object) x8cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new q0c(x8cVar, arrayList, scVar)).j();
                        qdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            x8cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((d2b) nt7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], qdVar.g(i, true, true), (t05) obj);
                break;
        }
    }

    public /* synthetic */ qp1(d2b d2bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, t05 t05Var) {
        this.a = (byte) 2;
        this.c = d2bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = t05Var;
    }

    public /* synthetic */ qp1(x8c x8cVar, ArrayList arrayList, long j, HashSet hashSet, sc scVar) {
        this.a = (byte) 4;
        this.c = x8cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = scVar;
    }

    public /* synthetic */ qp1(bw1 bw1Var, TLRPC.TL_game tL_game, e97 e97Var, String str, long j) {
        this.a = (byte) 0;
        this.c = bw1Var;
        this.d = tL_game;
        this.e = e97Var;
        this.f = str;
        this.b = j;
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
