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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr1 implements we, jn9, i75 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ r28 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pr1(wx1 wx1Var, TLRPC.TL_game tL_game, qh7 qh7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = wx1Var;
        this.d = tL_game;
        this.e = qh7Var;
        this.f = str;
        this.b = j;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // i75
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        ndb ndbVar = (ndb) this.c;
        j75 j75Var = (j75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        kl klVar = (kl) this.f;
        if (j75Var.F1) {
            return;
        }
        ndbVar.e2.setLoading(true);
        j75Var.A0(true);
        zfb u = zfb.u(ndbVar.a, klVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new dab(ndbVar, j75Var, klVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // jn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final a1b a1bVar = (a1b) this.c;
        hya hyaVar = (hya) this.d;
        final Context context = (Context) this.e;
        z6c z6cVar = (z6c) this.f;
        nza nzaVar = a1bVar.J;
        l0b l0bVar = a1bVar.K;
        m0b m0bVar = a1bVar.L;
        oza ozaVar = a1bVar.Q;
        e eVar = a1bVar.k1;
        int i2 = hyaVar.y;
        if (i2 == 7) {
            if (view instanceof vuc) {
                int intValue = !ozaVar.e.isEmpty() ? ((Integer) ozaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = ozaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= ozaVar.d.participants.participants.size()) {
                    return;
                }
                a1bVar.U0(chatParticipant, false, view);
                return;
            }
            zn9 adapter = hyaVar.h.getAdapter();
            uza uzaVar = a1bVar.a0;
            if (adapter == uzaVar) {
                TLObject E = uzaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = qh7.F1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(jz6.j(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof sw6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{a1bVar.I.F()});
                fp5 fp5Var = new fp5(bundle);
                fp5Var.a0 = new mya(a1bVar);
                eVar.presentFragment(fp5Var);
                return;
            }
            if (view instanceof ub9) {
                TLRPC.Chat chat = ((ub9) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new wx1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = gjc.v1;
                        eVar.presentFragment(gjc.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof zwa)) {
            a1bVar.S0(i, view, ((zwa) view).getMessage(), hyaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof cxa)) {
            a1bVar.S0(i, view, ((cxa) view).getMessage(), hyaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof vwa)) {
            a1bVar.S0(i, view, ((vwa) view).getMessage(), hyaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof r13)) {
            a1bVar.S0(i, view, (qh7) ((r13) view).getParentObject(), hyaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof d1b)) {
            final d1b d1bVar = (d1b) view;
            qh7 messageObject = d1bVar.getMessageObject();
            if (messageObject != null && messageObject.A4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final cq7 w1 = cq7.w1(currentAccount);
                    final ef efVar = new ef(3, null, context);
                    efVar.r(200L);
                    w1.T0(new cxc() { // from class: vxa
                        @Override // cxc
                        public final void a(Object obj) {
                            a1b a1bVar2 = a1b.this;
                            ef efVar2 = efVar;
                            final cq7 cq7Var = w1;
                            final Context context2 = context;
                            final d1b d1bVar2 = d1bVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            efVar2.b(200L);
                            final boolean z2 = cq7Var.r4.l.f && !TextUtils.isEmpty(cq7Var.r4.e3.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = a1bVar2.k1;
                                hl2 hl2Var = new hl2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                hl2Var.setBackground(d7c.L0(false));
                                hl2Var.e(uo6.M0(2131748121, null), "", zArr[0], false, false);
                                hl2Var.setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                frameLayout.addView(hl2Var, eff.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                hl2Var.setOnClickListener(new zf(zArr, (byte) 14));
                            }
                            e eVar3 = a1bVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = uo6.M0(2131748112, null);
                            alertDialog$Builder.a.X = uo6.M0(z3 ? 2131748114 : 2131748115, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(uo6.M0(z3 ? 2131748113 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(uo6.M0(2131748120, null), new we() { // from class: aya
                                    @Override // we
                                    public final void y(ef efVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        y66 y66Var = new y66(d1b.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            y66Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            y66Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new ut9(cq7Var, y66Var, (byte) 12), context2);
                                    }
                                });
                            }
                            e eVar4 = a1bVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                a1bVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            qh7 qh7Var = d1bVar.n;
            if (qh7Var != null && qh7Var.C2() && d1bVar.m0 == 0.0f && !d1bVar.n.P0) {
                d1bVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    a1bVar.S0(i, view, messageObject, hyaVar.y);
                    return;
                }
                return;
            }
        }
        if (a1b.m0(i2) && (view instanceof d1b)) {
            qh7 messageObject2 = ((d1b) view).getMessageObject();
            if (messageObject2 != null) {
                a1bVar.S0(i, view, messageObject2, hyaVar.y);
                return;
            }
            return;
        }
        int i3 = hyaVar.y;
        if (i3 == 10) {
            if (((view instanceof ub9) || f2 < cn.M(60.0f)) && i >= 0 && i < nzaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) nzaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new wx1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (hyaVar.h.getAdapter() != m0bVar) {
                if (a1bVar.r1) {
                    if (l0bVar.w.H == 0) {
                        l0bVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= l0bVar.f.size()) {
                    return;
                }
                paa paaVar = (paa) l0bVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                wx1 wx1Var = new wx1(bundle4);
                wx1Var.w4 = paaVar.a;
                eVar.presentFragment(wx1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = m0bVar.e;
                ArrayList arrayList2 = m0bVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = m0bVar.e;
                if (i < size) {
                    paa paaVar2 = (paa) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    wx1 wx1Var2 = new wx1(bundle5);
                    wx1Var2.w4 = paaVar2.a;
                    eVar.presentFragment(wx1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    qh7 qh7Var2 = (qh7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", qh7Var2.i1());
                    oya oyaVar = new oya(a1bVar, bundle6, size2);
                    oyaVar.j8 = qh7Var2.i1();
                    eVar.presentFragment(oyaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof dg2)) {
            dg2 dg2Var = (dg2) view;
            qh7 messageObject3 = dg2Var.getMessageObject();
            hyaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            cq7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
            d76 I = d76.I(hyaVar, z6cVar, dg2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                zn0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.a4() ? 5 : 3);
            I.b(R.drawable.msg_message, uo6.M0(2131754873, null), new wxa(a1bVar, j2, messageObject3, (byte) 0), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia r1 = qh7.r1(messageObject3.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) r1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, uo6.M0(2131743273, null), new xxa(a1bVar, z6cVar, currentAccount2, messageObject3), false);
                        }
                        if (!qh7.x3(messageObject3.k) && ((messageObject3.Z3() && (!fh2.T(O0) || O0.megagroup)) || (fh2.T(O0) && !O0.megagroup && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, uo6.M0(messageObject3.n4() ? 2131744279 : 2131744284, null), new xxa(a1bVar, z6cVar, messageObject3, currentAccount2), false);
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

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                ((wx1) r28Var).N9((TLRPC.TL_game) obj3, (qh7) obj2, (String) obj, this.b);
                break;
            case 4:
                ((ndb) r28Var).i1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], efVar.h(i, true, true), (e85) obj);
                break;
            default:
                ykc ykcVar = (ykc) r28Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                wd wdVar = (wd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        ykcVar.o0.addAll(hashSet);
                        ykcVar.n();
                        b61.b0(ykcVar.s).U(uo6.J0(hashSet.size(), "TopicsDeleted"), false, new th9((Object) ykcVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new wbc(ykcVar, arrayList, wdVar)).j();
                        efVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            ykcVar.k(0L, false);
                        }
                    }
                }
        }
    }

    public /* synthetic */ pr1(r28 r28Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = r28Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ pr1(ndb ndbVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, e85 e85Var) {
        this.a = (byte) 4;
        this.c = ndbVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = e85Var;
    }

    public /* synthetic */ pr1(ykc ykcVar, ArrayList arrayList, long j, HashSet hashSet, wd wdVar) {
        this.a = (byte) 5;
        this.c = ykcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = wdVar;
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
