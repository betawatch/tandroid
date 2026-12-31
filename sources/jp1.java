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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements te, gb9, p05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ss7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ss7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // p05
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        zxa zxaVar = (zxa) this.c;
        q05 q05Var = (q05) this.d;
        nxc nxcVar = (nxc) this.e;
        xk xkVar = (xk) this.f;
        if (q05Var.F1) {
            return;
        }
        zxaVar.e2.setLoading(true);
        q05Var.z0(true);
        l0b u = l0b.u(zxaVar.a, xkVar);
        long j = this.b;
        u.E(nxcVar, j, tL_textWithEntities, z, new bva(zxaVar, q05Var, xkVar, nxcVar, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // gb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final float f, final float f2, int i, View view) {
        boolean z;
        jqb jqbVar;
        long j;
        final tla tlaVar = (tla) this.c;
        vja vjaVar = (vja) this.d;
        final Context context = (Context) this.e;
        wue wueVar = (wue) this.f;
        mka mkaVar = tlaVar.J;
        gla glaVar = tlaVar.K;
        hla hlaVar = tlaVar.L;
        nka nkaVar = tlaVar.Q;
        e eVar = tlaVar.k1;
        int i2 = vjaVar.y;
        if (i2 == 7) {
            if (view instanceof whf) {
                int intValue = !nkaVar.e.isEmpty() ? ((Integer) nkaVar.e.get(i)).intValue() : i;
                ksb ksbVar = nkaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= nkaVar.d.participants.participants.size()) {
                    return;
                }
                tlaVar.V0(ksbVar, false, view);
                return;
            }
            vb9 adapter = vjaVar.h.getAdapter();
            uka ukaVar = tlaVar.a0;
            if (adapter == ukaVar) {
                TLObject E = ukaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = z77.G1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof ksb)) {
                    return;
                } else {
                    j = ((ksb) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(dd8.i(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof kn6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{tlaVar.I.F()});
                qg5 qg5Var = new qg5(bundle);
                qg5Var.a0 = new zja(tlaVar);
                eVar.presentFragment(qg5Var);
                return;
            }
            if (view instanceof f09) {
                iqb chat = ((f09) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new wu1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = l6f.v1;
                        eVar.presentFragment(l6f.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof qia)) {
            tlaVar.T0(i, view, ((qia) view).getMessage(), vjaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof tia)) {
            tlaVar.T0(i, view, ((tia) view).getMessage(), vjaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof mia)) {
            tlaVar.T0(i, view, ((mia) view).getMessage(), vjaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof dx2)) {
            tlaVar.T0(i, view, (z77) ((dx2) view).getParentObject(), vjaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof wla)) {
            final wla wlaVar = (wla) view;
            z77 messageObject = wlaVar.getMessageObject();
            if (messageObject != null && messageObject.C4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final gg7 w1 = gg7.w1(currentAccount);
                    final bf bfVar = new bf(3, null, context);
                    bfVar.r(200L);
                    w1.T0(new yjf() { // from class: lja
                        @Override // yjf
                        public final void a(Object obj) {
                            tla tlaVar2 = tla.this;
                            bf bfVar2 = bfVar;
                            final gg7 gg7Var = w1;
                            final Context context2 = context;
                            final wla wlaVar2 = wlaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final bed bedVar = (bed) obj;
                            bfVar2.b(200L);
                            final boolean z2 = gg7Var.r4.l.f && !TextUtils.isEmpty((String) gg7Var.r4.h3.g);
                            boolean z3 = (bedVar == null || !bedVar.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (bedVar != null && bedVar.sensitive_can_change) {
                                e eVar2 = tlaVar2.k1;
                                bh2 bh2Var = new bh2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                bh2Var.setBackground(ave.L0(false));
                                bh2Var.e(rf6.M0(2131748088, null), "", zArr[0], false, false);
                                bh2Var.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                frameLayout.addView(bh2Var, g2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                bh2Var.setOnClickListener(new nf(zArr, (byte) 14));
                            }
                            e eVar3 = tlaVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = rf6.M0(2131748079, null);
                            alertDialog$Builder.a.X = rf6.M0(z3 ? 2131748081 : 2131748082, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(rf6.M0(z3 ? 2131748080 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(rf6.M0(2131748087, null), new te() { // from class: pja
                                    @Override // te
                                    public final void q(bf bfVar3, int i4) {
                                        bed bedVar2;
                                        rx5 rx5Var = new rx5(wla.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            rx5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((bedVar2 = bedVar) == null || !bedVar2.sensitive_can_change)) {
                                            rx5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new li9(gg7Var, rx5Var, (byte) 11), context2);
                                    }
                                });
                            }
                            e eVar4 = tlaVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                tlaVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            z77 z77Var = wlaVar.n;
            if (z77Var != null && z77Var.E2() && wlaVar.m0 == 0.0f && !wlaVar.n.P0) {
                wlaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    tlaVar.T0(i, view, messageObject, vjaVar.y);
                    return;
                }
                return;
            }
        }
        if (tla.n0(i2) && (view instanceof wla)) {
            z77 messageObject2 = ((wla) view).getMessageObject();
            if (messageObject2 != null) {
                tlaVar.T0(i, view, messageObject2, vjaVar.y);
                return;
            }
            return;
        }
        int i3 = vjaVar.y;
        if (i3 == 10) {
            if (((view instanceof f09) || f2 < pm.M(60.0f)) && i >= 0 && i < mkaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) mkaVar.d.get(i);
                if (tLObject instanceof iqb) {
                    bundle3.putLong("chat_id", ((iqb) tLObject).id);
                } else if (!(tLObject instanceof s8d)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((s8d) tLObject).id);
                }
                eVar.presentFragment(new wu1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (vjaVar.h.getAdapter() != hlaVar) {
                if (tlaVar.r1) {
                    if (glaVar.w.H == 0) {
                        glaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= glaVar.f.size()) {
                    return;
                }
                ox9 ox9Var = (ox9) glaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                wu1 wu1Var = new wu1(bundle4);
                wu1Var.w4 = ox9Var.a;
                eVar.presentFragment(wu1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = hlaVar.e;
                ArrayList arrayList2 = hlaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = hlaVar.e;
                if (i < size) {
                    ox9 ox9Var2 = (ox9) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    wu1 wu1Var2 = new wu1(bundle5);
                    wu1Var2.w4 = ox9Var2.a;
                    eVar.presentFragment(wu1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    z77 z77Var2 = (z77) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", z77Var2.j1());
                    bka bkaVar = new bka(tlaVar, bundle6, size2);
                    bkaVar.k8 = z77Var2.j1();
                    eVar.presentFragment(bkaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof hc2)) {
            hc2 hc2Var = (hc2) view;
            z77 messageObject3 = hc2Var.getMessageObject();
            vjaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            gg7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            iqb O0 = messagesController.O0(Long.valueOf(j2));
            wx5 I = wx5.I(vjaVar, wueVar, hc2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                um0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.c4() ? 5 : 3);
            I.b(R.drawable.msg_message, rf6.M0(2131754873, null), new nx9((Object) tlaVar, j2, (Object) messageObject3, (byte) 1), false);
            if (messageObject3.D == 17) {
                mfc s1 = z77.s1(messageObject3.k);
                if (s1 instanceof hgc) {
                    z = ((hgc) s1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, rf6.M0(2131743237, null), new mja(tlaVar, wueVar, currentAccount2, messageObject3), false);
                        }
                        if (!z77.z3(messageObject3.k) && ((messageObject3.b4() && (!gd2.T(O0) || O0.megagroup)) || (gd2.T(O0) && !O0.megagroup && (O0.creator || ((jqbVar = O0.admin_rights) != null && jqbVar.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, rf6.M0(messageObject3.p4() ? 2131744244 : 2131744249, null), new mja(tlaVar, wueVar, messageObject3, currentAccount2), false);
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

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                ((wu1) ss7Var).Q9((kyb) obj3, (z77) obj2, (String) obj, this.b);
                break;
            case 3:
                ((zxa) ss7Var).i1(this.b, ((drd[]) obj3)[0], ((long[]) obj2)[0], bfVar.h(i, true, true), (i15) obj);
                break;
            default:
                z7f z7fVar = (z7f) ss7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                ud udVar = (ud) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        z7fVar.o0.addAll(hashSet);
                        z7fVar.n();
                        j41.b0(z7fVar.s).U(rf6.J0(hashSet.size(), "TopicsDeleted"), false, new a69((Object) z7fVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new mwe(z7fVar, arrayList, udVar)).j();
                        bfVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            z7fVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ jp1(zxa zxaVar, long j, drd[] drdVarArr, long[] jArr, i15 i15Var) {
        this.a = (byte) 3;
        this.c = zxaVar;
        this.b = j;
        this.d = drdVarArr;
        this.e = jArr;
        this.f = i15Var;
    }

    public /* synthetic */ jp1(z7f z7fVar, ArrayList arrayList, long j, HashSet hashSet, ud udVar) {
        this.a = (byte) 4;
        this.c = z7fVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = udVar;
    }

    public /* synthetic */ jp1(wu1 wu1Var, kyb kybVar, z77 z77Var, String str, long j) {
        this.a = (byte) 0;
        this.c = wu1Var;
        this.d = kybVar;
        this.e = z77Var;
        this.f = str;
        this.b = j;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
