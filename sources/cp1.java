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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements ed, jb9, uy4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ kr7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (kr7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // uy4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        xza xzaVar = (xza) this.c;
        vy4 vy4Var = (vy4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        oj ojVar = (oj) this.f;
        xzaVar.getClass();
        if (vy4Var.B1) {
            return;
        }
        xzaVar.b2.setLoading(true);
        vy4Var.A0(true);
        j2b u = j2b.u(xzaVar.a, ojVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new owa(xzaVar, vy4Var, ojVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // jb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final foa foaVar = (foa) this.c;
        gla glaVar = (gla) this.d;
        final Context context = (Context) this.e;
        atb atbVar = (atb) this.f;
        qma qmaVar = foaVar.T;
        qna qnaVar = foaVar.U;
        rna rnaVar = foaVar.V;
        rma rmaVar = foaVar.d0;
        e eVar = foaVar.y1;
        int i2 = glaVar.F;
        if (i2 == 7) {
            if (view instanceof agc) {
                int intValue = !rmaVar.e.isEmpty() ? ((Integer) rmaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = rmaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= rmaVar.d.participants.participants.size()) {
                    return;
                }
                foaVar.O0(chatParticipant, false, view);
                return;
            }
            cc9 adapter = glaVar.h.getAdapter();
            xma xmaVar = foaVar.m0;
            if (adapter == xmaVar) {
                TLObject E = xmaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = z77.B1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(rw6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof om6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{foaVar.S.F()});
                xf5 xf5Var = new xf5(bundle);
                xf5Var.Z = new ola(foaVar);
                eVar.presentFragment(xf5Var);
                return;
            }
            if (view instanceof uz8) {
                TLRPC.Chat chat = ((uz8) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new ov1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = y4c.s1;
                        eVar.presentFragment(y4c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof yja)) {
            foaVar.M0(i, view, ((yja) view).getMessage(), glaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof bka)) {
            foaVar.M0(i, view, ((bka) view).getMessage(), glaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof uja)) {
            foaVar.M0(i, view, ((uja) view).getMessage(), glaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof zx2)) {
            foaVar.M0(i, view, (z77) ((zx2) view).getParentObject(), glaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof joa)) {
            final joa joaVar = (joa) view;
            z77 messageObject = joaVar.getMessageObject();
            if (messageObject != null && messageObject.o4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final fg7 s1 = fg7.s1(currentAccount);
                    final hd hdVar = new hd(3, null, context);
                    hdVar.q(200L);
                    s1.R0(new vhc() { // from class: ska
                        @Override // vhc
                        public final void a(Object obj) {
                            foa foaVar2 = foa.this;
                            hd hdVar2 = hdVar;
                            final fg7 fg7Var = s1;
                            final Context context2 = context;
                            final joa joaVar2 = joaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            hdVar2.b(200L);
                            final boolean z2 = fg7Var.l4.l.f && !TextUtils.isEmpty(fg7Var.l4.Y2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = foaVar2.y1;
                                vh2 vh2Var = new vh2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                vh2Var.setBackground(etb.L0(false));
                                vh2Var.e(ue6.M0(2131748228, null), "", zArr[0], false, false);
                                vh2Var.setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                frameLayout.addView(vh2Var, vxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                vh2Var.setOnClickListener(new ce(zArr, (byte) 14));
                            }
                            e eVar3 = foaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = ue6.M0(2131748219, null);
                            alertDialog$Builder.a.U = ue6.M0(z3 ? 2131748221 : 2131748222, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(ue6.M0(z3 ? 2131748220 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(ue6.M0(2131748227, null), new ed() { // from class: vka
                                    @Override // ed
                                    public final void r(hd hdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        cx5 cx5Var = new cx5(joa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            cx5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            cx5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new zv9(fg7Var, cx5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = foaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                foaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            z77 z77Var = joaVar.n;
            if (z77Var != null && z77Var.t2() && joaVar.j0 == 0.0f && !joaVar.n.P0) {
                joaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    foaVar.M0(i, view, messageObject, glaVar.F);
                    return;
                }
                return;
            }
        }
        if (foa.j0(i2) && (view instanceof joa)) {
            z77 messageObject2 = ((joa) view).getMessageObject();
            if (messageObject2 != null) {
                foaVar.M0(i, view, messageObject2, glaVar.F);
                return;
            }
            return;
        }
        int i3 = glaVar.F;
        if (i3 == 10) {
            if (((view instanceof uz8) || f2 < gl.M(60.0f)) && i >= 0 && i < qmaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) qmaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new ov1(bundle3));
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 15 && (view instanceof yc2)) {
                yc2 yc2Var = (yc2) view;
                z77 messageObject3 = yc2Var.getMessageObject();
                glaVar.h.G0();
                int currentAccount2 = eVar.getCurrentAccount();
                fg7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                hx5 I = hx5.I(glaVar, atbVar, yc2Var);
                I.n0 = true;
                I.Y(messageObject3.O3() ? 5 : 3);
                I.b(R.drawable.msg_message, ue6.M0(2131754873, null), new ft6((Object) foaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia n1 = z77.n1(messageObject3.k);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) n1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, ue6.M0(2131743469, null), new tka(foaVar, atbVar, currentAccount2, messageObject3), false);
                            }
                            if (!z77.l3(messageObject3.k) && ((messageObject3.N3() && (!ae2.T(M0) || M0.megagroup)) || (ae2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, ue6.M0(messageObject3.b4() ? 2131744473 : 2131744478, null), new tka(foaVar, atbVar, messageObject3, currentAccount2), false);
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
        if (glaVar.h.getAdapter() != rnaVar) {
            if (foaVar.F1) {
                if (qnaVar.w.E == 0) {
                    qnaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= qnaVar.f.size()) {
                return;
            }
            gy9 gy9Var = (gy9) qnaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            ov1 ov1Var = new ov1(bundle4);
            ov1Var.s4 = gy9Var.a;
            eVar.presentFragment(ov1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = rnaVar.e;
            ArrayList arrayList2 = rnaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = rnaVar.e;
            if (i < size) {
                gy9 gy9Var2 = (gy9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                ov1 ov1Var2 = new ov1(bundle5);
                ov1Var2.s4 = gy9Var2.a;
                eVar.presentFragment(ov1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                z77 z77Var2 = (z77) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", z77Var2.e1());
                pla plaVar = new pla(foaVar, bundle6, size2);
                plaVar.e8 = z77Var2.e1();
                eVar.presentFragment(plaVar);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ((ov1) kr7Var).F9((TLRPC.TL_game) obj3, (z77) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                q6c q6cVar = (q6c) kr7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                jc jcVar = (jc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        q6cVar.l0.addAll(hashSet);
                        q6cVar.n();
                        p31.b0(q6cVar.s).U(ue6.J0(hashSet.size(), "TopicsDeleted"), false, new r59((Object) q6cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new pdb(q6cVar, arrayList, jcVar)).j();
                        hdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            q6cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((xza) kr7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], hdVar.g(i, true, true), (pz4) obj);
                break;
        }
    }

    public /* synthetic */ cp1(xza xzaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, pz4 pz4Var) {
        this.a = (byte) 2;
        this.c = xzaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = pz4Var;
    }

    public /* synthetic */ cp1(q6c q6cVar, ArrayList arrayList, long j, HashSet hashSet, jc jcVar) {
        this.a = (byte) 4;
        this.c = q6cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = jcVar;
    }

    public /* synthetic */ cp1(ov1 ov1Var, TLRPC.TL_game tL_game, z77 z77Var, String str, long j) {
        this.a = (byte) 0;
        this.c = ov1Var;
        this.d = tL_game;
        this.e = z77Var;
        this.f = str;
        this.b = j;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
