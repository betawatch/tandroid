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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements ed, ib9, vy4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ jr7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (jr7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // vy4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        wza wzaVar = (wza) this.c;
        wy4 wy4Var = (wy4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        oj ojVar = (oj) this.f;
        wzaVar.getClass();
        if (wy4Var.B1) {
            return;
        }
        wzaVar.b2.setLoading(true);
        wy4Var.A0(true);
        i2b u = i2b.u(wzaVar.a, ojVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new nwa(wzaVar, wy4Var, ojVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // ib9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final eoa eoaVar = (eoa) this.c;
        gla glaVar = (gla) this.d;
        final Context context = (Context) this.e;
        ysb ysbVar = (ysb) this.f;
        qma qmaVar = eoaVar.T;
        pna pnaVar = eoaVar.U;
        qna qnaVar = eoaVar.V;
        rma rmaVar = eoaVar.d0;
        e eVar = eoaVar.y1;
        int i2 = glaVar.F;
        if (i2 == 7) {
            if (view instanceof yfc) {
                int intValue = !rmaVar.e.isEmpty() ? ((Integer) rmaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = rmaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= rmaVar.d.participants.participants.size()) {
                    return;
                }
                eoaVar.O0(chatParticipant, false, view);
                return;
            }
            bc9 adapter = glaVar.h.getAdapter();
            xma xmaVar = eoaVar.m0;
            if (adapter == xmaVar) {
                TLObject E = xmaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = a87.B1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(sw6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof pm6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{eoaVar.S.F()});
                yf5 yf5Var = new yf5(bundle);
                yf5Var.Z = new ola(eoaVar);
                eVar.presentFragment(yf5Var);
                return;
            }
            if (view instanceof tz8) {
                TLRPC.Chat chat = ((tz8) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new ov1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = w4c.s1;
                        eVar.presentFragment(w4c.E0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof xja)) {
            eoaVar.M0(i, view, ((xja) view).getMessage(), glaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof aka)) {
            eoaVar.M0(i, view, ((aka) view).getMessage(), glaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof tja)) {
            eoaVar.M0(i, view, ((tja) view).getMessage(), glaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof zx2)) {
            eoaVar.M0(i, view, (a87) ((zx2) view).getParentObject(), glaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof ioa)) {
            final ioa ioaVar = (ioa) view;
            a87 messageObject = ioaVar.getMessageObject();
            if (messageObject != null && messageObject.o4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final fg7 s1 = fg7.s1(currentAccount);
                    final hd hdVar = new hd(3, null, context);
                    hdVar.q(200L);
                    s1.R0(new shc() { // from class: rka
                        @Override // shc
                        public final void a(Object obj) {
                            eoa eoaVar2 = eoa.this;
                            hd hdVar2 = hdVar;
                            final fg7 fg7Var = s1;
                            final Context context2 = context;
                            final ioa ioaVar2 = ioaVar;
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
                                e eVar2 = eoaVar2.y1;
                                vh2 vh2Var = new vh2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                vh2Var.setBackground(ctb.L0(false));
                                vh2Var.e(ve6.M0(2131748228, null), "", zArr[0], false, false);
                                vh2Var.setPadding(ve6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ve6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                frameLayout.addView(vh2Var, uxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                vh2Var.setOnClickListener(new ce(zArr, (byte) 14));
                            }
                            e eVar3 = eoaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = ve6.M0(2131748219, null);
                            alertDialog$Builder.a.U = ve6.M0(z3 ? 2131748221 : 2131748222, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(ve6.M0(z3 ? 2131748220 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(ve6.M0(2131748227, null), new ed() { // from class: uka
                                    @Override // ed
                                    public final void r(hd hdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        dx5 dx5Var = new dx5(ioa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            dx5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            dx5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.G0(i3, S == null ? null : S.getResourceProvider(), new yv9(fg7Var, dx5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = eoaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                eoaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            a87 a87Var = ioaVar.n;
            if (a87Var != null && a87Var.t2() && ioaVar.j0 == 0.0f && !ioaVar.n.P0) {
                ioaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    eoaVar.M0(i, view, messageObject, glaVar.F);
                    return;
                }
                return;
            }
        }
        if (eoa.j0(i2) && (view instanceof ioa)) {
            a87 messageObject2 = ((ioa) view).getMessageObject();
            if (messageObject2 != null) {
                eoaVar.M0(i, view, messageObject2, glaVar.F);
                return;
            }
            return;
        }
        int i3 = glaVar.F;
        if (i3 == 10) {
            if (((view instanceof tz8) || f2 < gl.M(60.0f)) && i >= 0 && i < qmaVar.d.size()) {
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
                a87 messageObject3 = yc2Var.getMessageObject();
                glaVar.h.G0();
                int currentAccount2 = eVar.getCurrentAccount();
                fg7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                ix5 I = ix5.I(glaVar, ysbVar, yc2Var);
                I.n0 = true;
                I.Y(messageObject3.O3() ? 5 : 3);
                I.b(R.drawable.msg_message, ve6.M0(2131754873, null), new gt6((Object) eoaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia n1 = a87.n1(messageObject3.k);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) n1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, ve6.M0(2131743471, null), new ska(eoaVar, ysbVar, currentAccount2, messageObject3), false);
                            }
                            if (!a87.l3(messageObject3.k) && ((messageObject3.N3() && (!ae2.T(M0) || M0.megagroup)) || (ae2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, ve6.M0(messageObject3.b4() ? 2131744475 : 2131744480, null), new ska(eoaVar, ysbVar, messageObject3, currentAccount2), false);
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
        if (glaVar.h.getAdapter() != qnaVar) {
            if (eoaVar.F1) {
                if (pnaVar.w.E == 0) {
                    pnaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= pnaVar.f.size()) {
                return;
            }
            fy9 fy9Var = (fy9) pnaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            ov1 ov1Var = new ov1(bundle4);
            ov1Var.s4 = fy9Var.a;
            eVar.presentFragment(ov1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = qnaVar.e;
            ArrayList arrayList2 = qnaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = qnaVar.e;
            if (i < size) {
                fy9 fy9Var2 = (fy9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                ov1 ov1Var2 = new ov1(bundle5);
                ov1Var2.s4 = fy9Var2.a;
                eVar.presentFragment(ov1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                a87 a87Var2 = (a87) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", a87Var2.e1());
                pla plaVar = new pla(eoaVar, bundle6, size2);
                plaVar.e8 = a87Var2.e1();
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
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                ((ov1) jr7Var).E9((TLRPC.TL_game) obj3, (a87) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                o6c o6cVar = (o6c) jr7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                jc jcVar = (jc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        o6cVar.l0.addAll(hashSet);
                        o6cVar.n();
                        p31.b0(o6cVar.s).U(ve6.J0(hashSet.size(), "TopicsDeleted"), false, new p59((Object) o6cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new sdb(o6cVar, arrayList, jcVar)).j();
                        hdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            o6cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((wza) jr7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], hdVar.g(i, true, true), (qz4) obj);
                break;
        }
    }

    public /* synthetic */ cp1(wza wzaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, qz4 qz4Var) {
        this.a = (byte) 2;
        this.c = wzaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = qz4Var;
    }

    public /* synthetic */ cp1(o6c o6cVar, ArrayList arrayList, long j, HashSet hashSet, jc jcVar) {
        this.a = (byte) 4;
        this.c = o6cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = jcVar;
    }

    public /* synthetic */ cp1(ov1 ov1Var, TLRPC.TL_game tL_game, a87 a87Var, String str, long j) {
        this.a = (byte) 0;
        this.c = ov1Var;
        this.d = tL_game;
        this.e = a87Var;
        this.f = str;
        this.b = j;
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
