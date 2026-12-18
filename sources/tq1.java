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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq1 implements wd, qm9, d65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ r18 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tq1(zw1 zw1Var, TLRPC.TL_game tL_game, ug7 ug7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = zw1Var;
        this.d = tL_game;
        this.e = ug7Var;
        this.f = str;
        this.b = j;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // d65
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        pcb pcbVar = (pcb) this.c;
        e65 e65Var = (e65) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        kk kkVar = (kk) this.f;
        if (e65Var.E1) {
            return;
        }
        pcbVar.e2.setLoading(true);
        e65Var.y0(true);
        afb u = afb.u(pcbVar.a, kkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new c9b(pcbVar, e65Var, kkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // qm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final m0b m0bVar = (m0b) this.c;
        qxa qxaVar = (qxa) this.d;
        final Context context = (Context) this.e;
        f6c f6cVar = (f6c) this.f;
        xya xyaVar = m0bVar.J;
        xza xzaVar = m0bVar.K;
        yza yzaVar = m0bVar.L;
        yya yyaVar = m0bVar.Q;
        e eVar = m0bVar.i1;
        int i2 = qxaVar.y;
        if (i2 == 7) {
            if (view instanceof wtc) {
                int intValue = !yyaVar.e.isEmpty() ? ((Integer) yyaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = yyaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= yyaVar.d.participants.participants.size()) {
                    return;
                }
                m0bVar.T0(chatParticipant, false, view);
                return;
            }
            gn9 adapter = qxaVar.h.getAdapter();
            fza fzaVar = m0bVar.a0;
            if (adapter == fzaVar) {
                TLObject E = fzaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = ug7.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(ny6.i(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof lv6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{m0bVar.I.F()});
                co5 co5Var = new co5(bundle);
                co5Var.a0 = new vxa(m0bVar);
                eVar.presentFragment(co5Var);
                return;
            }
            if (view instanceof cb9) {
                TLRPC.Chat chat = ((cb9) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new zw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = lic.v1;
                        eVar.presentFragment(lic.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof jwa)) {
            m0bVar.R0(i, view, ((jwa) view).getMessage(), qxaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof mwa)) {
            m0bVar.R0(i, view, ((mwa) view).getMessage(), qxaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof fwa)) {
            m0bVar.R0(i, view, ((fwa) view).getMessage(), qxaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof r03)) {
            m0bVar.R0(i, view, (ug7) ((r03) view).getParentObject(), qxaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof p0b)) {
            final p0b p0bVar = (p0b) view;
            ug7 messageObject = p0bVar.getMessageObject();
            if (messageObject != null && messageObject.t4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final ep7 s1 = ep7.s1(currentAccount);
                    final ee eeVar = new ee(3, null, context);
                    eeVar.r(200L);
                    s1.R0(new yvc() { // from class: dxa
                        @Override // yvc
                        public final void a(Object obj) {
                            m0b m0bVar2 = m0b.this;
                            ee eeVar2 = eeVar;
                            final ep7 ep7Var = s1;
                            final Context context2 = context;
                            final p0b p0bVar2 = p0bVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            eeVar2.b(200L);
                            final boolean z2 = ep7Var.q4.l.f && !TextUtils.isEmpty(ep7Var.q4.Z2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = m0bVar2.i1;
                                gk2 gk2Var = new gk2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                gk2Var.setBackground(j6c.K0(false));
                                gk2Var.e(on6.M0(2131748164, null), "", zArr[0], false, false);
                                gk2Var.setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                                frameLayout.addView(gk2Var, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                gk2Var.setOnClickListener(new ye(zArr, (byte) 14));
                            }
                            e eVar3 = m0bVar2.i1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = on6.M0(2131748155, null);
                            alertDialog$Builder.a.X = on6.M0(z3 ? 2131748157 : 2131748158, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(on6.M0(z3 ? 2131748156 : 2131752564, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(on6.M0(2131748163, null), new wd() { // from class: ixa
                                    @Override // wd
                                    public final void p(ee eeVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        t56 t56Var = new t56(p0b.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            t56Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            t56Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.Q0(i3, S == null ? null : S.getResourceProvider(), new tv9(ep7Var, t56Var, (byte) 10), context2);
                                    }
                                });
                            }
                            e eVar4 = m0bVar2.i1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                m0bVar2.i1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            ug7 ug7Var = p0bVar.n;
            if (ug7Var != null && ug7Var.x2() && p0bVar.m0 == 0.0f && !p0bVar.n.P0) {
                p0bVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    m0bVar.R0(i, view, messageObject, qxaVar.y);
                    return;
                }
                return;
            }
        }
        if (m0b.l0(i2) && (view instanceof p0b)) {
            ug7 messageObject2 = ((p0b) view).getMessageObject();
            if (messageObject2 != null) {
                m0bVar.R0(i, view, messageObject2, qxaVar.y);
                return;
            }
            return;
        }
        int i3 = qxaVar.y;
        if (i3 == 10) {
            if (((view instanceof cb9) || f2 < cm.M(60.0f)) && i >= 0 && i < xyaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) xyaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new zw1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (qxaVar.h.getAdapter() != yzaVar) {
                if (m0bVar.p1) {
                    if (xzaVar.w.H == 0) {
                        xzaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= xzaVar.f.size()) {
                    return;
                }
                baa baaVar = (baa) xzaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                zw1 zw1Var = new zw1(bundle4);
                zw1Var.v4 = baaVar.a;
                eVar.presentFragment(zw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = yzaVar.e;
                ArrayList arrayList2 = yzaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = yzaVar.e;
                if (i < size) {
                    baa baaVar2 = (baa) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    zw1 zw1Var2 = new zw1(bundle5);
                    zw1Var2.v4 = baaVar2.a;
                    eVar.presentFragment(zw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    ug7 ug7Var2 = (ug7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", ug7Var2.f1());
                    xxa xxaVar = new xxa(m0bVar, bundle6, size2);
                    xxaVar.h8 = ug7Var2.f1();
                    eVar.presentFragment(xxaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof bf2)) {
            bf2 bf2Var = (bf2) view;
            ug7 messageObject3 = bf2Var.getMessageObject();
            qxaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            ep7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            y56 I = y56.I(qxaVar, f6cVar, bf2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                zm0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.T3() ? 5 : 3);
            I.b(R.drawable.msg_message, on6.M0(2131754873, null), new exa(m0bVar, j2, messageObject3, (byte) 0), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = ug7.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, on6.M0(2131743346, null), new fxa(m0bVar, f6cVar, currentAccount2, messageObject3), false);
                        }
                        if (!ug7.q3(messageObject3.k) && ((messageObject3.S3() && (!dg2.T(M0) || M0.megagroup)) || (dg2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, on6.M0(messageObject3.g4() ? 2131744350 : 2131744355, null), new fxa(m0bVar, f6cVar, messageObject3, currentAccount2), false);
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

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ((zw1) r18Var).J9((TLRPC.TL_game) obj3, (ug7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((pcb) r18Var).g1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], eeVar.h(i, true, true), (y65) obj);
                break;
            default:
                ekc ekcVar = (ekc) r18Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        ekcVar.o0.addAll(hashSet);
                        ekcVar.n();
                        d51.b0(ekcVar.s).U(on6.J0(hashSet.size(), "TopicsDeleted"), false, new zg9((Object) ekcVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new nic(ekcVar, arrayList, vcVar)).j();
                        eeVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            ekcVar.k(0L, false);
                        }
                    }
                }
        }
    }

    public /* synthetic */ tq1(r18 r18Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = r18Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ tq1(pcb pcbVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, y65 y65Var) {
        this.a = (byte) 3;
        this.c = pcbVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = y65Var;
    }

    public /* synthetic */ tq1(ekc ekcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = ekcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
