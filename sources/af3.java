// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class af3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ af3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uh3 uh3Var;
        p4e p4eVar;
        mj3 mj3Var;
        byte b = this.a;
        final byte b2 = 2;
        UndoView undoView = null;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((df3) obj).Z0(true);
                break;
            case 1:
                final vf3 vf3Var = (vf3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vf3Var.getContext());
                String M0 = md6.M0(2131752021, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131752019, null);
                final byte b4 = 0;
                alertDialog$Builder.g(md6.M0(2131752532, null), new te() { // from class: tf3
                    @Override // te
                    public final void r(bf bfVar2, int i) {
                        byte b5 = b4;
                        vf3 vf3Var2 = vf3Var;
                        switch (b5) {
                            case 0:
                                vf3Var2.dismiss();
                                break;
                            default:
                                vf3Var2.dismiss();
                                xy6 xy6Var = vf3Var2.T1;
                                ((b81) xy6Var.c).l0(vf3Var2.S1, vf3Var2.V1, vf3Var2.a2);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(md6.M0(2131752024, null), new te() { // from class: tf3
                    @Override // te
                    public final void r(bf bfVar2, int i) {
                        byte b5 = b3;
                        vf3 vf3Var2 = vf3Var;
                        switch (b5) {
                            case 0:
                                vf3Var2.dismiss();
                                break;
                            default:
                                vf3Var2.dismiss();
                                xy6 xy6Var = vf3Var2.T1;
                                ((b81) xy6Var.c).l0(vf3Var2.S1, vf3Var2.V1, vf3Var2.a2);
                                break;
                        }
                    }
                });
                bfVar.show();
                bfVar.i();
                break;
            case 2:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 3:
                ok3 ok3Var = (ok3) obj;
                rd7.w1(ok3Var.J).s.clear();
                rd7.g1().edit().remove("installReferer").commit();
                ok3Var.f();
                break;
            case 4:
                p39 p39Var = ((al3) obj).f;
                if (!p39Var.b()) {
                    p39Var.setProgress(0.0f);
                    p39Var.d();
                    break;
                }
                break;
            case 5:
                ((rl3) obj).run();
                break;
            case 6:
                ((vq3) obj).a();
                break;
            case 7:
                ((wy3) obj).D0();
                break;
            case 8:
                Runnable runnable = ((hz3) obj).U;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 9:
                u04 u04Var = (u04) obj;
                d24 d24Var = u04Var.J;
                ArrayList arrayList = d24Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((vzc) arrayList.get(0)).set != null) {
                    rd7.w1(d24Var.g1).e4.edit().putLong("emoji_featured_hidden", ((vzc) arrayList.get(0)).set.id).commit();
                    u04 u04Var2 = d24Var.V;
                    if (u04Var2 != null) {
                        u04Var2.q(1, 3);
                    }
                    ex3 ex3Var = d24Var.M;
                    if (ex3Var != null) {
                        ex3Var.p(d24Var.getEmojipacks());
                    }
                    u04Var.H();
                    break;
                }
                break;
            case 10:
                f94 f94Var = (f94) view.getParent();
                vzc stickerSet = f94Var.getStickerSet();
                d24 d24Var2 = ((z14) obj).U;
                LongSparseArray longSparseArray = d24Var2.C1;
                LongSparseArray longSparseArray2 = d24Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (f94Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        d24Var2.x1.M2(f94Var.getStickerSet());
                        break;
                    } else {
                        f94Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        d24Var2.x1.e1(f94Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 11:
                ((ln2) obj).dismiss();
                break;
            case 12:
                ((xc0) obj).z0();
                break;
            case 13:
                ((wf4) obj).U0();
                break;
            case 14:
                ((wf4) ((ke) obj).b).dismiss();
                break;
            case 15:
                p39 p39Var2 = (p39) ((ke) obj).b;
                if (!p39Var2.b()) {
                    p39Var2.setProgress(0.0f);
                    p39Var2.d();
                    break;
                }
                break;
            case 16:
                final vf4 vf4Var = (vf4) obj;
                switch (vf4Var.I) {
                    case 0:
                        uv5 I = uv5.I(((wf4) ((d83) vf4Var.J).e).c, null, vf4Var);
                        final byte b5 = 0;
                        I.b(R.drawable.msg_copy, md6.M0(2131751685, null), new Runnable() { // from class: uf4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                vf4 vf4Var2 = vf4Var;
                                switch (b6) {
                                    case 0:
                                        String str = vf4Var2.y;
                                        if (str != null && pm.g(str)) {
                                            new d41(((wf4) ((d83) vf4Var2.J).e).U1, null).k(false).j();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        vf4Var2.b();
                                        break;
                                    default:
                                        vf4Var2.a();
                                        break;
                                }
                            }
                        }, false);
                        I.b(R.drawable.msg_qrcode, md6.M0(2131750352, null), new Runnable() { // from class: uf4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b3;
                                vf4 vf4Var2 = vf4Var;
                                switch (b6) {
                                    case 0:
                                        String str = vf4Var2.y;
                                        if (str != null && pm.g(str)) {
                                            new d41(((wf4) ((d83) vf4Var2.J).e).U1, null).k(false).j();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        vf4Var2.b();
                                        break;
                                    default:
                                        vf4Var2.a();
                                        break;
                                }
                            }
                        }, false);
                        I.b(R.drawable.msg_delete, md6.M0(2131751457, null), new Runnable() { // from class: uf4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b2;
                                vf4 vf4Var2 = vf4Var;
                                switch (b6) {
                                    case 0:
                                        String str = vf4Var2.y;
                                        if (str != null && pm.g(str)) {
                                            new d41(((wf4) ((d83) vf4Var2.J).e).U1, null).k(false).j();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        vf4Var2.b();
                                        break;
                                    default:
                                        vf4Var2.a();
                                        break;
                                }
                            }
                        }, true);
                        if (md6.a0) {
                            I.i = (byte) 3;
                        }
                        I.c0();
                        break;
                    default:
                        e eVar = vf4Var.a;
                        if (eVar instanceof fg4) {
                            pv pvVar = ((fg4) eVar).a;
                            uv5 K = uv5.K(eVar, vf4Var);
                            K.Z(pvVar.c1(vf4Var, false));
                            K.b(R.drawable.msg_qrcode, md6.M0(2131750352, null), new bg4(vf4Var, (byte) 0), false);
                            K.b(R.drawable.msg_delete, md6.M0(2131751457, null), new bg4(vf4Var, b3), true);
                            if (md6.a0) {
                                K.i = (byte) 3;
                            }
                            K.c0();
                            break;
                        }
                        break;
                }
            case 17:
                yg4 yg4Var = (yg4) ((up0) obj).e;
                if (yg4Var.E0 && (uh3Var = yg4Var.H0) != null) {
                    uh3Var.run();
                    break;
                }
                break;
            case 18:
                uh4 uh4Var = (uh4) obj;
                ec6 ec6Var = uh4Var.s;
                if ((!uh4Var.r || ec6Var.c()) && uh4Var.y != null) {
                    uh4Var.r = true;
                    ec6Var.b = -1L;
                    ec6Var.c = -1L;
                    uh4Var.n.invalidate();
                    wf4.W0(uh4Var.L, uh4Var.y, new sh4(uh4Var, b3));
                    break;
                }
                break;
            case 19:
                p39 p39Var3 = ((vh4) obj).a;
                if (!p39Var3.b()) {
                    p39Var3.setProgress(0.0f);
                    p39Var3.d();
                    break;
                }
                break;
            case 20:
                final z71 z71Var = (z71) obj;
                uh4 uh4Var2 = (uh4) view.getParent();
                final xc7 currentFilter = uh4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) z71Var.f;
                uv5 K2 = uv5.K(filtersSetupActivity, uh4Var2);
                final byte b6 = 0;
                K2.b(R.drawable.msg_edit, md6.M0(2131750702, null), new Runnable() { // from class: xh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b7 = b6;
                        xc7 xc7Var = currentFilter;
                        z71 z71Var2 = z71Var;
                        switch (b7) {
                            case 0:
                                boolean z = xc7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) z71Var2.f;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new fg4(xc7Var, null));
                                    break;
                                } else {
                                    Context context = z71Var2.e;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new u56(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = xc7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = (FiltersSetupActivity) z71Var2.f;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = md6.M0(2131750713, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M02;
                                    bfVar2.X = md6.M0(2131750712, null);
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(md6.M0(2131751521, null), new ju3(z71Var2, xc7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(bfVar2);
                                    TextView textView = (TextView) bfVar2.d(-1);
                                    if (textView != null) {
                                        fwe.X(textView, eve.k7, null);
                                        break;
                                    }
                                } else {
                                    bo4.X0(filtersSetupActivity3, xc7Var.a, new ik3(z71Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K2.b(R.drawable.msg_delete, md6.M0(2131750710, null), new Runnable() { // from class: xh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b7 = b3;
                        xc7 xc7Var = currentFilter;
                        z71 z71Var2 = z71Var;
                        switch (b7) {
                            case 0:
                                boolean z = xc7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) z71Var2.f;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new fg4(xc7Var, null));
                                    break;
                                } else {
                                    Context context = z71Var2.e;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new u56(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = xc7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = (FiltersSetupActivity) z71Var2.f;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = md6.M0(2131750713, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M02;
                                    bfVar2.X = md6.M0(2131750712, null);
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(md6.M0(2131751521, null), new ju3(z71Var2, xc7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(bfVar2);
                                    TextView textView = (TextView) bfVar2.d(-1);
                                    if (textView != null) {
                                        fwe.X(textView, eve.k7, null);
                                        break;
                                    }
                                } else {
                                    bo4.X0(filtersSetupActivity3, xc7Var.a, new ik3(z71Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (md6.a0) {
                    K2.i = (byte) 3;
                }
                K2.Z(filtersSetupActivity.a.c1(uh4Var2, false));
                K2.c0();
                break;
            case 21:
                bo4 bo4Var = (bo4) obj;
                xhd xhdVar = bo4Var.U1;
                thd thdVar = bo4Var.T1;
                ArrayList arrayList2 = bo4Var.c2;
                boolean z = bo4Var.V1;
                ArrayList arrayList3 = bo4Var.a2;
                int i = bo4Var.S1;
                e eVar2 = bo4Var.q1;
                xn4 xn4Var = bo4Var.f2;
                if (xn4Var == null || !xn4Var.r) {
                    if (arrayList3 == null) {
                        bo4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z) {
                        if (!arrayList2.isEmpty() || !(thdVar instanceof uhd)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = pth.n((ylc) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar2.getMessagesController().n1(n));
                                }
                            }
                            if (z) {
                                r4e r4eVar = new r4e();
                                r4eVar.peers = new ArrayList<>();
                                vyb vybVar = new vyb();
                                r4eVar.chatlist = vybVar;
                                vybVar.filter_id = i;
                                r4eVar.peers.addAll(arrayList4);
                                p4eVar = r4eVar;
                            } else if (xhdVar == null) {
                                if ((thdVar instanceof vhd) && arrayList4.isEmpty()) {
                                    bo4Var.dismiss();
                                    break;
                                } else {
                                    p4e p4eVar2 = new p4e();
                                    p4eVar2.peers = new ArrayList<>();
                                    p4eVar2.slug = bo4Var.R1;
                                    p4eVar2.peers.addAll(arrayList4);
                                    p4eVar = p4eVar2;
                                }
                            } else if (arrayList4.isEmpty()) {
                                o4e o4eVar = new o4e();
                                vyb vybVar2 = new vyb();
                                o4eVar.chatlist = vybVar2;
                                vybVar2.filter_id = i;
                                eVar2.getConnectionsManager().sendRequest(o4eVar, null);
                                eVar2.getMessagesController().m2(i);
                                bo4Var.dismiss();
                                break;
                            } else {
                                q4e q4eVar = new q4e();
                                q4eVar.peers = new ArrayList<>();
                                vyb vybVar3 = new vyb();
                                q4eVar.chatlist = vybVar3;
                                vybVar3.filter_id = i;
                                q4eVar.peers.addAll(arrayList4);
                                p4eVar = q4eVar;
                            }
                            hm5 parentLayout = eVar2.getParentLayout();
                            if (z) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    if (lastFragment instanceof ku1) {
                                        ku1 ku1Var = (ku1) lastFragment;
                                        ku1Var.o6();
                                        undoView = ku1Var.R3;
                                    } else if (lastFragment instanceof dk3) {
                                        undoView = ((dk3) lastFragment).D3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).j0();
                                    } else if (lastFragment instanceof fg4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (op1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) op1.n(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.j0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        bo4Var.f2.a(true);
                                        bo4Var.t2 = eVar2.getConnectionsManager().sendRequest(p4eVar, new to0((Object) bo4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(pth.m((r2c) arrayList4.get(i3))));
                                        }
                                        rd7 messagesController = eVar2.getMessagesController();
                                        ArrayList arrayList6 = messagesController.N0;
                                        messagesController.M0 = new ArrayList(messagesController.L0);
                                        int i4 = 0;
                                        while (i4 < messagesController.M0.size()) {
                                            if (((xc7) messagesController.M0.get(i4)).a == i) {
                                                messagesController.M0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z2 = !isEmpty;
                                        messagesController.getNotificationCenter().k(jq7.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new n64(messagesController, i, z2, b2), new xhf(messagesController, z2, (byte) 29));
                                        undoView2.k(0L, 88, bo4Var.W1, Integer.valueOf(arrayList4.size()), new pf4((Object) bo4Var, (Object) p4eVar, (Object) pair, (byte) 6), (Runnable) pair.second);
                                        bo4Var.u2 = true;
                                        bo4Var.dismiss();
                                        eVar2.getMessagesController().m2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                aw1 aw1Var = new aw1(bo4Var, arrayList4, (byte) 24);
                                un4 un4Var = xhdVar != null ? new un4(aw1Var, parentLayout) : new un4(parentLayout, aw1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (bo4Var.b2.contains(Long.valueOf(pth.m((r2c) arrayList4.get(i5))))) {
                                            i5++;
                                        } else {
                                            boolean[] zArr = new boolean[1];
                                            eVar2.getMessagesController().r0(1, zArr);
                                            if (zArr[0]) {
                                                eVar2.getNotificationCenter().k(3, new Object[0]);
                                            }
                                        }
                                    }
                                }
                                bo4Var.f2.a(true);
                                bo4Var.t2 = eVar2.getConnectionsManager().sendRequest(p4eVar, new fx3(bo4Var, un4Var, (byte) 6));
                                break;
                            }
                        } else {
                            xn4 xn4Var2 = bo4Var.f2;
                            int i6 = -bo4Var.w2;
                            bo4Var.w2 = i6;
                            pm.F3(i6, xn4Var2, null);
                            yx0.H.a();
                            break;
                        }
                    } else {
                        bo4Var.dismiss();
                        break;
                    }
                }
                break;
            case 22:
                br4 br4Var = (br4) obj;
                ArrayList arrayList7 = br4Var.K;
                if (br4Var.e()) {
                    ar4 ar4Var = br4Var.M;
                    if (ar4Var != null && (mj3Var = ((lj3) ar4Var).a.G0) != null) {
                        mj3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (br4Var.M != null && ((ei4) arrayList7.get(i7)).h) {
                            ((lj3) br4Var.M).a((ei4) arrayList7.get(i7));
                        }
                    }
                    br4Var.d();
                    break;
                } else {
                    Runnable runnable2 = br4Var.H;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        br4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 23:
                ((uu) obj).run();
                break;
            case 24:
                ((n42) obj).run();
                break;
            case 25:
                ((n42) obj).run();
                break;
            case 26:
                ((ex4) obj).r.dismiss();
                break;
            case 27:
                sx4 sx4Var = (sx4) obj;
                we5 we5Var = (we5) view;
                if (we5Var.H) {
                    sx4Var.n1.remove(Long.valueOf(we5Var.getUid()));
                    sx4Var.C0();
                    break;
                } else {
                    we5 we5Var2 = sx4Var.G1;
                    if (we5Var2 != null) {
                        we5Var2.a();
                    }
                    sx4Var.G1 = we5Var;
                    we5Var.b();
                    break;
                }
            case 28:
                rx4 rx4Var = (rx4) obj;
                sx4 sx4Var2 = rx4Var.c;
                int i8 = (sx4Var2.w1 + 1) % 3;
                sx4Var2.w1 = i8;
                nx4 nx4Var = rx4Var.b;
                if (nx4Var != null) {
                    nx4Var.b(i8, true);
                }
                sx4Var2.A0();
                break;
            default:
                bz4 bz4Var = (bz4) obj;
                TextView textView = bz4Var.s1;
                uv5 I2 = uv5.I(bz4Var.c, bz4Var.K0, textView);
                int[] iArr = bz4.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    I2.h(new wz2((Object) bz4Var, i10, (byte) 11), md6.G(i10 / 3600, "GiftOfferHours", new Object[0]), i10 == bz4Var.A1);
                }
                I2.Y(5);
                bz4Var.x0(textView, I2, true);
                break;
        }
    }
}
