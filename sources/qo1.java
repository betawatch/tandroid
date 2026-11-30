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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements ed, a99, dx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ap7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qo1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ap7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // dx4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        kxa kxaVar = (kxa) this.c;
        ex4 ex4Var = (ex4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        oj ojVar = (oj) this.f;
        kxaVar.getClass();
        if (ex4Var.F1) {
            return;
        }
        kxaVar.f2.setLoading(true);
        ex4Var.G0(true);
        wza u = wza.u(kxaVar.a, ojVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new bua(kxaVar, ex4Var, ojVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // a99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final sla slaVar = (sla) this.c;
        uia uiaVar = (uia) this.d;
        final Context context = (Context) this.e;
        kqb kqbVar = (kqb) this.f;
        eka ekaVar = slaVar.T;
        dla dlaVar = slaVar.U;
        ela elaVar = slaVar.V;
        fka fkaVar = slaVar.d0;
        e eVar = slaVar.y1;
        int i2 = uiaVar.F;
        if (i2 == 7) {
            if (view instanceof mdc) {
                int intValue = !fkaVar.e.isEmpty() ? ((Integer) fkaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = fkaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= fkaVar.d.participants.participants.size()) {
                    return;
                }
                slaVar.O0(chatParticipant, false, view);
                return;
            }
            r99 adapter = uiaVar.h.getAdapter();
            lka lkaVar = slaVar.m0;
            if (adapter == lkaVar) {
                TLObject E = lkaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = y57.B1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(uv6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof nk6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{slaVar.S.F()});
                vd5 vd5Var = new vd5(bundle);
                vd5Var.Z = new cja(slaVar);
                eVar.presentFragment(vd5Var);
                return;
            }
            if (view instanceof hx8) {
                TLRPC.Chat chat = ((hx8) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new cv1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = k2c.s1;
                        eVar.presentFragment(k2c.E0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof mha)) {
            slaVar.M0(i, view, ((mha) view).getMessage(), uiaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof pha)) {
            slaVar.M0(i, view, ((pha) view).getMessage(), uiaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof iha)) {
            slaVar.M0(i, view, ((iha) view).getMessage(), uiaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof ex2)) {
            slaVar.M0(i, view, (y57) ((ex2) view).getParentObject(), uiaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof vla)) {
            final vla vlaVar = (vla) view;
            y57 messageObject = vlaVar.getMessageObject();
            if (messageObject != null && messageObject.o4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final ce7 s1 = ce7.s1(currentAccount);
                    final hd hdVar = new hd(3, null, context);
                    hdVar.q(200L);
                    s1.R0(new gfc() { // from class: gia
                        @Override // gfc
                        public final void a(Object obj) {
                            sla slaVar2 = sla.this;
                            hd hdVar2 = hdVar;
                            final ce7 ce7Var = s1;
                            final Context context2 = context;
                            final vla vlaVar2 = vlaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            hdVar2.b(200L);
                            final boolean z2 = ce7Var.l4.l.f && !TextUtils.isEmpty(ce7Var.l4.X2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = slaVar2.y1;
                                bh2 bh2Var = new bh2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                bh2Var.setBackground(pqb.L0(false));
                                bh2Var.e(sc6.M0(2131748228, null), "", zArr[0], false, false);
                                bh2Var.setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                frameLayout.addView(bh2Var, que.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                bh2Var.setOnClickListener(new ce(zArr, (byte) 14));
                            }
                            e eVar3 = slaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = sc6.M0(2131748219, null);
                            alertDialog$Builder.a.U = sc6.M0(z3 ? 2131748221 : 2131748222, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(sc6.M0(z3 ? 2131748220 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(sc6.M0(2131748227, null), new ed() { // from class: jia
                                    @Override // ed
                                    public final void w(hd hdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        bv5 bv5Var = new bv5(vla.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            bv5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            bv5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.G0(i3, S == null ? null : S.getResourceProvider(), new tw9(ce7Var, bv5Var, (byte) 5), context2);
                                    }
                                });
                            }
                            e eVar4 = slaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                slaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            y57 y57Var = vlaVar.n;
            if (y57Var != null && y57Var.t2() && vlaVar.j0 == 0.0f && !vlaVar.n.P0) {
                vlaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    slaVar.M0(i, view, messageObject, uiaVar.F);
                    return;
                }
                return;
            }
        }
        if (sla.j0(i2) && (view instanceof vla)) {
            y57 messageObject2 = ((vla) view).getMessageObject();
            if (messageObject2 != null) {
                slaVar.M0(i, view, messageObject2, uiaVar.F);
                return;
            }
            return;
        }
        int i3 = uiaVar.F;
        if (i3 == 10) {
            if (((view instanceof hx8) || f2 < gl.M(60.0f)) && i >= 0 && i < ekaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) ekaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new cv1(bundle3));
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 15 && (view instanceof ec2)) {
                ec2 ec2Var = (ec2) view;
                y57 messageObject3 = ec2Var.getMessageObject();
                uiaVar.h.F0();
                int currentAccount2 = eVar.getCurrentAccount();
                ce7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                gv5 I = gv5.I(uiaVar, kqbVar, ec2Var);
                I.n0 = true;
                I.Y(messageObject3.O3() ? 5 : 3);
                I.b(R.drawable.msg_message, sc6.M0(2131754873, null), new fr6((Object) slaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia n1 = y57.n1(messageObject3.k);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) n1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, sc6.M0(2131743471, null), new hia(slaVar, kqbVar, currentAccount2, messageObject3), false);
                            }
                            if (!y57.l3(messageObject3.k) && ((messageObject3.N3() && (!fd2.T(M0) || M0.megagroup)) || (fd2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, sc6.M0(messageObject3.b4() ? 2131744475 : 2131744480, null), new hia(slaVar, kqbVar, messageObject3, currentAccount2), false);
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
        if (uiaVar.h.getAdapter() != elaVar) {
            if (slaVar.F1) {
                if (dlaVar.w.E == 0) {
                    dlaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= dlaVar.f.size()) {
                return;
            }
            vv9 vv9Var = (vv9) dlaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            cv1 cv1Var = new cv1(bundle4);
            cv1Var.s4 = vv9Var.a;
            eVar.presentFragment(cv1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = elaVar.e;
            ArrayList arrayList2 = elaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = elaVar.e;
            if (i < size) {
                vv9 vv9Var2 = (vv9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                cv1 cv1Var2 = new cv1(bundle5);
                cv1Var2.s4 = vv9Var2.a;
                eVar.presentFragment(cv1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                y57 y57Var2 = (y57) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", y57Var2.e1());
                dja djaVar = new dja(slaVar, bundle6, size2);
                djaVar.d8 = y57Var2.e1();
                eVar.presentFragment(djaVar);
            }
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                ((cv1) ap7Var).F9((TLRPC.TL_game) obj3, (y57) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                c4c c4cVar = (c4c) ap7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                jc jcVar = (jc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        c4cVar.l0.addAll(hashSet);
                        c4cVar.n();
                        e31.b0(c4cVar.s).U(sc6.J0(hashSet.size(), "TopicsDeleted"), false, new h39((Object) c4cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new pbb(c4cVar, arrayList, jcVar)).j();
                        hdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            c4cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((kxa) ap7Var).k1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], hdVar.g(i, true, true), (yx4) obj);
                break;
        }
    }

    public /* synthetic */ qo1(kxa kxaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, yx4 yx4Var) {
        this.a = (byte) 2;
        this.c = kxaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = yx4Var;
    }

    public /* synthetic */ qo1(c4c c4cVar, ArrayList arrayList, long j, HashSet hashSet, jc jcVar) {
        this.a = (byte) 4;
        this.c = c4cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = jcVar;
    }

    public /* synthetic */ qo1(cv1 cv1Var, TLRPC.TL_game tL_game, y57 y57Var, String str, long j) {
        this.a = (byte) 0;
        this.c = cv1Var;
        this.d = tL_game;
        this.e = y57Var;
        this.f = str;
        this.b = j;
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
