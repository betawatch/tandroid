// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ok3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jn3 jn3Var;
        czc czcVar;
        fp3 fp3Var;
        byte b = this.a;
        UndoView undoView = null;
        byte b2 = 2;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((sk3) obj).Z0(true);
                break;
            case 1:
                final jl3 jl3Var = (jl3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jl3Var.getContext());
                String M0 = oo6.M0(2131752021, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131752019, null);
                final byte b4 = 0;
                alertDialog$Builder.g(oo6.M0(2131752532, null), new ve() { // from class: hl3
                    @Override // ve
                    public final void o(df dfVar2, int i) {
                        byte b5 = b4;
                        jl3 jl3Var2 = jl3Var;
                        switch (b5) {
                            case 0:
                                jl3Var2.dismiss();
                                break;
                            default:
                                jl3Var2.dismiss();
                                ea7 ea7Var = jl3Var2.T1;
                                ((w91) ea7Var.c).n0(jl3Var2.S1, jl3Var2.V1, jl3Var2.a2);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(oo6.M0(2131752024, null), new ve() { // from class: hl3
                    @Override // ve
                    public final void o(df dfVar2, int i) {
                        byte b5 = b3;
                        jl3 jl3Var2 = jl3Var;
                        switch (b5) {
                            case 0:
                                jl3Var2.dismiss();
                                break;
                            default:
                                jl3Var2.dismiss();
                                ea7 ea7Var = jl3Var2.T1;
                                ((w91) ea7Var.c).n0(jl3Var2.S1, jl3Var2.V1, jl3Var2.a2);
                                break;
                        }
                    }
                });
                dfVar.show();
                dfVar.i();
                break;
            case 2:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 3:
                jq3 jq3Var = (jq3) obj;
                wp7.w1(jq3Var.J).s.clear();
                wp7.g1().edit().remove("installReferer").commit();
                jq3Var.f();
                break;
            case 4:
                ti9 ti9Var = ((wq3) obj).f;
                if (!ti9Var.b()) {
                    ti9Var.setProgress(0.0f);
                    ti9Var.d();
                    break;
                }
                break;
            case 5:
                ((nr3) obj).run();
                break;
            case 6:
                ((vw3) obj).a();
                break;
            case 7:
                ((h54) obj).D0();
                break;
            case 8:
                Runnable runnable = ((t54) obj).U;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 9:
                t74 t74Var = (t74) obj;
                i94 i94Var = t74Var.J;
                ArrayList arrayList = i94Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    wp7.w1(i94Var.g1).e4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    t74 t74Var2 = i94Var.V;
                    if (t74Var2 != null) {
                        t74Var2.q(1, 3);
                    }
                    o74 o74Var = i94Var.M;
                    if (o74Var != null) {
                        o74Var.p(i94Var.getEmojipacks());
                    }
                    t74Var.H();
                    break;
                }
                break;
            case 10:
                og4 og4Var = (og4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = og4Var.getStickerSet();
                i94 i94Var2 = ((d94) obj).U;
                LongSparseArray longSparseArray = i94Var2.C1;
                LongSparseArray longSparseArray2 = i94Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (og4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        i94Var2.x1.i(og4Var.getStickerSet());
                        break;
                    } else {
                        og4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        i94Var2.x1.q(og4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 11:
                ((xp5) obj).dismiss();
                break;
            case 12:
                ((td0) obj).z0();
                break;
            case 13:
                ((mn4) obj).U0();
                break;
            case 14:
                ((mn4) ((me) obj).b).dismiss();
                break;
            case 15:
                ti9 ti9Var2 = (ti9) ((me) obj).b;
                if (!ti9Var2.b()) {
                    ti9Var2.setProgress(0.0f);
                    ti9Var2.d();
                    break;
                }
                break;
            case 16:
                ((sn4) obj).c();
                break;
            case 17:
                ro4 ro4Var = (ro4) ((dr0) obj).e;
                if (ro4Var.E0 && (jn3Var = ro4Var.H0) != null) {
                    jn3Var.run();
                    break;
                }
                break;
            case 18:
                sp4 sp4Var = (sp4) obj;
                un6 un6Var = sp4Var.s;
                if ((!sp4Var.r || un6Var.c()) && sp4Var.y != null) {
                    sp4Var.r = true;
                    un6Var.b = -1L;
                    un6Var.c = -1L;
                    sp4Var.n.invalidate();
                    mn4.W0(sp4Var.L, sp4Var.y, new ap4(sp4Var, b2));
                    break;
                }
                break;
            case 19:
                ti9 ti9Var3 = ((tp4) obj).a;
                if (!ti9Var3.b()) {
                    ti9Var3.setProgress(0.0f);
                    ti9Var3.d();
                    break;
                }
                break;
            case 20:
                final wp4 wp4Var = (wp4) obj;
                sp4 sp4Var2 = (sp4) view.getParent();
                final cp7 currentFilter = sp4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = wp4Var.e;
                w66 K = w66.K(filtersSetupActivity, sp4Var2);
                final byte b5 = 0;
                K.b(R.drawable.msg_edit, oo6.M0(2131750702, null), new Runnable() { // from class: vp4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b5;
                        cp7 cp7Var = currentFilter;
                        wp4 wp4Var2 = wp4Var;
                        switch (b6) {
                            case 0:
                                boolean z = cp7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = wp4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new yn4(cp7Var, null));
                                    break;
                                } else {
                                    Context context = wp4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ih6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = cp7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = wp4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = oo6.M0(2131750713, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M02;
                                    dfVar2.X = oo6.M0(2131750712, null);
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(oo6.M0(2131751521, null), new i04(wp4Var2, cp7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(dfVar2);
                                    TextView textView = (TextView) dfVar2.d(-1);
                                    if (textView != null) {
                                        hrd.X(textView, fqd.k7, null);
                                        break;
                                    }
                                } else {
                                    gw4.X0(filtersSetupActivity3, cp7Var.a, new dq3(wp4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, oo6.M0(2131750710, null), new Runnable() { // from class: vp4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b3;
                        cp7 cp7Var = currentFilter;
                        wp4 wp4Var2 = wp4Var;
                        switch (b6) {
                            case 0:
                                boolean z = cp7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = wp4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new yn4(cp7Var, null));
                                    break;
                                } else {
                                    Context context = wp4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ih6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = cp7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = wp4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = oo6.M0(2131750713, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M02;
                                    dfVar2.X = oo6.M0(2131750712, null);
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(oo6.M0(2131751521, null), new i04(wp4Var2, cp7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(dfVar2);
                                    TextView textView = (TextView) dfVar2.d(-1);
                                    if (textView != null) {
                                        hrd.X(textView, fqd.k7, null);
                                        break;
                                    }
                                } else {
                                    gw4.X0(filtersSetupActivity3, cp7Var.a, new dq3(wp4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (oo6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(sp4Var2, false));
                K.c0();
                break;
            case 21:
                gw4 gw4Var = (gw4) obj;
                nhc nhcVar = gw4Var.U1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = gw4Var.T1;
                ArrayList arrayList2 = gw4Var.c2;
                boolean z = gw4Var.V1;
                ArrayList arrayList3 = gw4Var.a2;
                int i = gw4Var.S1;
                e eVar = gw4Var.q1;
                cw4 cw4Var = gw4Var.f2;
                if (cw4Var == null || !cw4Var.r) {
                    if (arrayList3 == null) {
                        gw4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = cm3.n((TLRPC.Peer) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar.getMessagesController().n1(n));
                                }
                            }
                            if (z) {
                                ezc ezcVar = new ezc();
                                ezcVar.peers = new ArrayList<>();
                                t2c t2cVar = new t2c();
                                ezcVar.chatlist = t2cVar;
                                t2cVar.filter_id = i;
                                ezcVar.peers.addAll(arrayList4);
                                czcVar = ezcVar;
                            } else if (nhcVar == null) {
                                if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                                    gw4Var.dismiss();
                                    break;
                                } else {
                                    czc czcVar2 = new czc();
                                    czcVar2.peers = new ArrayList<>();
                                    czcVar2.slug = gw4Var.R1;
                                    czcVar2.peers.addAll(arrayList4);
                                    czcVar = czcVar2;
                                }
                            } else if (arrayList4.isEmpty()) {
                                bzc bzcVar = new bzc();
                                t2c t2cVar2 = new t2c();
                                bzcVar.chatlist = t2cVar2;
                                t2cVar2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(bzcVar, null);
                                eVar.getMessagesController().m2(i);
                                gw4Var.dismiss();
                                break;
                            } else {
                                dzc dzcVar = new dzc();
                                dzcVar.peers = new ArrayList<>();
                                t2c t2cVar3 = new t2c();
                                dzcVar.chatlist = t2cVar3;
                                t2cVar3.filter_id = i;
                                dzcVar.peers.addAll(arrayList4);
                                czcVar = dzcVar;
                            }
                            ww5 parentLayout = eVar.getParentLayout();
                            if (z) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    if (lastFragment instanceof qx1) {
                                        qx1 qx1Var = (qx1) lastFragment;
                                        qx1Var.o6();
                                        undoView = qx1Var.R3;
                                    } else if (lastFragment instanceof yp3) {
                                        undoView = ((yp3) lastFragment).D3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).l0();
                                    } else if (lastFragment instanceof yn4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (wr1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) wr1.n(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.l0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        gw4Var.f2.a(true);
                                        gw4Var.t2 = eVar.getConnectionsManager().sendRequest(czcVar, new aq0((Object) gw4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(cm3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        wp7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.N0;
                                        messagesController.M0 = new ArrayList(messagesController.L0);
                                        int i4 = 0;
                                        while (i4 < messagesController.M0.size()) {
                                            if (((cp7) messagesController.M0.get(i4)).a == i) {
                                                messagesController.M0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z2 = !isEmpty;
                                        messagesController.getNotificationCenter().k(q28.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new td4(messagesController, i, z2, b2), new zde((byte) 28, messagesController, z2));
                                        undoView2.k(0L, 88, gw4Var.W1, Integer.valueOf(arrayList4.size()), new in4((Object) gw4Var, (Object) czcVar, (Object) pair, (byte) 5), (Runnable) pair.second);
                                        gw4Var.u2 = true;
                                        gw4Var.dismiss();
                                        eVar.getMessagesController().m2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                ow1 ow1Var = new ow1(gw4Var, arrayList4, (byte) 25);
                                yv4 yv4Var = nhcVar != null ? new yv4(ow1Var, parentLayout) : new yv4(parentLayout, ow1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (gw4Var.b2.contains(Long.valueOf(cm3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
                                            i5++;
                                        } else {
                                            boolean[] zArr = new boolean[1];
                                            eVar.getMessagesController().r0(1, zArr);
                                            if (zArr[0]) {
                                                eVar.getNotificationCenter().k(3, new Object[0]);
                                            }
                                        }
                                    }
                                }
                                gw4Var.f2.a(true);
                                gw4Var.t2 = eVar.getConnectionsManager().sendRequest(czcVar, new k34(gw4Var, yv4Var, (byte) 6));
                                break;
                            }
                        } else {
                            cw4 cw4Var2 = gw4Var.f2;
                            int i6 = -gw4Var.w2;
                            gw4Var.w2 = i6;
                            an.F3(i6, cw4Var2, null);
                            oz0.H.a();
                            break;
                        }
                    } else {
                        gw4Var.dismiss();
                        break;
                    }
                }
                break;
            case 22:
                hz4 hz4Var = (hz4) obj;
                ArrayList arrayList7 = hz4Var.K;
                if (hz4Var.e()) {
                    gz4 gz4Var = hz4Var.M;
                    if (gz4Var != null && (fp3Var = ((cp3) gz4Var).a.G0) != null) {
                        fp3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (hz4Var.M != null && ((dq4) arrayList7.get(i7)).h) {
                            ((cp3) hz4Var.M).a((dq4) arrayList7.get(i7));
                        }
                    }
                    hz4Var.d();
                    break;
                } else {
                    Runnable runnable2 = hz4Var.H;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        hz4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 23:
                ((hv) obj).run();
                break;
            case 24:
                ((c82) obj).run();
                break;
            case 25:
                ((c82) obj).run();
                break;
            case 26:
                ((o55) ((n55) obj)).r.dismiss();
                break;
            case 27:
                c65 c65Var = (c65) obj;
                ap5 ap5Var = (ap5) view;
                if (ap5Var.H) {
                    c65Var.n1.remove(Long.valueOf(ap5Var.getUid()));
                    c65Var.C0();
                    break;
                } else {
                    ap5 ap5Var2 = c65Var.G1;
                    if (ap5Var2 != null) {
                        ap5Var2.a();
                    }
                    c65Var.G1 = ap5Var;
                    ap5Var.b();
                    break;
                }
            case 28:
                a65 a65Var = (a65) obj;
                c65 c65Var2 = a65Var.c;
                int i8 = (c65Var2.w1 + 1) % 3;
                c65Var2.w1 = i8;
                w55 w55Var = a65Var.b;
                if (w55Var != null) {
                    w55Var.b(i8, true);
                }
                c65Var2.A0();
                break;
            default:
                n75 n75Var = (n75) obj;
                TextView textView = n75Var.s1;
                w66 I = w66.I(n75Var.c, n75Var.K0, textView);
                int[] iArr = n75.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    I.h(new e53((Object) n75Var, i10, (byte) 11), oo6.G(i10 / 3600, "GiftOfferHours", new Object[0]), i10 == n75Var.A1);
                }
                I.Y(5);
                n75Var.x0(textView, I, true);
                break;
        }
    }
}
