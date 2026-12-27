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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kn3 kn3Var;
        k0d k0dVar;
        gp3 gp3Var;
        byte b = this.a;
        UndoView undoView = null;
        byte b2 = 2;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tk3) obj).Z0(true);
                break;
            case 1:
                final kl3 kl3Var = (kl3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kl3Var.getContext());
                String M0 = qo6.M0(2131752021, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131752019, null);
                final byte b4 = 0;
                alertDialog$Builder.g(qo6.M0(2131752532, null), new ve() { // from class: il3
                    @Override // ve
                    public final void o(df dfVar2, int i) {
                        byte b5 = b4;
                        kl3 kl3Var2 = kl3Var;
                        switch (b5) {
                            case 0:
                                kl3Var2.dismiss();
                                break;
                            default:
                                kl3Var2.dismiss();
                                sa7 sa7Var = kl3Var2.T1;
                                ((x91) sa7Var.c).n0(kl3Var2.S1, kl3Var2.V1, kl3Var2.a2);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(qo6.M0(2131752024, null), new ve() { // from class: il3
                    @Override // ve
                    public final void o(df dfVar2, int i) {
                        byte b5 = b3;
                        kl3 kl3Var2 = kl3Var;
                        switch (b5) {
                            case 0:
                                kl3Var2.dismiss();
                                break;
                            default:
                                kl3Var2.dismiss();
                                sa7 sa7Var = kl3Var2.T1;
                                ((x91) sa7Var.c).n0(kl3Var2.S1, kl3Var2.V1, kl3Var2.a2);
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
                kq3 kq3Var = (kq3) obj;
                kq7.w1(kq3Var.J).s.clear();
                kq7.g1().edit().remove("installReferer").commit();
                kq3Var.f();
                break;
            case 4:
                tj9 tj9Var = ((xq3) obj).f;
                if (!tj9Var.b()) {
                    tj9Var.setProgress(0.0f);
                    tj9Var.d();
                    break;
                }
                break;
            case 5:
                ((or3) obj).run();
                break;
            case 6:
                ((ww3) obj).a();
                break;
            case 7:
                ((i54) obj).D0();
                break;
            case 8:
                Runnable runnable = ((u54) obj).U;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 9:
                u74 u74Var = (u74) obj;
                j94 j94Var = u74Var.J;
                ArrayList arrayList = j94Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    kq7.w1(j94Var.g1).e4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    u74 u74Var2 = j94Var.V;
                    if (u74Var2 != null) {
                        u74Var2.q(1, 3);
                    }
                    p74 p74Var = j94Var.M;
                    if (p74Var != null) {
                        p74Var.p(j94Var.getEmojipacks());
                    }
                    u74Var.H();
                    break;
                }
                break;
            case 10:
                pg4 pg4Var = (pg4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = pg4Var.getStickerSet();
                j94 j94Var2 = ((e94) obj).U;
                LongSparseArray longSparseArray = j94Var2.C1;
                LongSparseArray longSparseArray2 = j94Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (pg4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        j94Var2.x1.i(pg4Var.getStickerSet());
                        break;
                    } else {
                        pg4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        j94Var2.x1.q(pg4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 11:
                ((zp5) obj).dismiss();
                break;
            case 12:
                ((td0) obj).z0();
                break;
            case 13:
                ((nn4) obj).U0();
                break;
            case 14:
                ((nn4) ((me) obj).b).dismiss();
                break;
            case 15:
                tj9 tj9Var2 = (tj9) ((me) obj).b;
                if (!tj9Var2.b()) {
                    tj9Var2.setProgress(0.0f);
                    tj9Var2.d();
                    break;
                }
                break;
            case 16:
                ((tn4) obj).c();
                break;
            case 17:
                so4 so4Var = (so4) ((dr0) obj).e;
                if (so4Var.E0 && (kn3Var = so4Var.H0) != null) {
                    kn3Var.run();
                    break;
                }
                break;
            case 18:
                tp4 tp4Var = (tp4) obj;
                wn6 wn6Var = tp4Var.s;
                if ((!tp4Var.r || wn6Var.c()) && tp4Var.y != null) {
                    tp4Var.r = true;
                    wn6Var.b = -1L;
                    wn6Var.c = -1L;
                    tp4Var.n.invalidate();
                    nn4.W0(tp4Var.L, tp4Var.y, new bp4(tp4Var, b2));
                    break;
                }
                break;
            case 19:
                tj9 tj9Var3 = ((up4) obj).a;
                if (!tj9Var3.b()) {
                    tj9Var3.setProgress(0.0f);
                    tj9Var3.d();
                    break;
                }
                break;
            case 20:
                final xp4 xp4Var = (xp4) obj;
                tp4 tp4Var2 = (tp4) view.getParent();
                final qp7 currentFilter = tp4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = xp4Var.e;
                y66 K = y66.K(filtersSetupActivity, tp4Var2);
                final byte b5 = 0;
                K.b(R.drawable.msg_edit, qo6.M0(2131750702, null), new Runnable() { // from class: wp4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b5;
                        qp7 qp7Var = currentFilter;
                        xp4 xp4Var2 = xp4Var;
                        switch (b6) {
                            case 0:
                                boolean z = qp7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = xp4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new zn4(qp7Var, null));
                                    break;
                                } else {
                                    Context context = xp4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new kh6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = qp7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = xp4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = qo6.M0(2131750713, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M02;
                                    dfVar2.X = qo6.M0(2131750712, null);
                                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(qo6.M0(2131751521, null), new j04(xp4Var2, qp7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(dfVar2);
                                    TextView textView = (TextView) dfVar2.d(-1);
                                    if (textView != null) {
                                        qsd.X(textView, ord.k7, null);
                                        break;
                                    }
                                } else {
                                    hw4.X0(filtersSetupActivity3, qp7Var.a, new eq3(xp4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, qo6.M0(2131750710, null), new Runnable() { // from class: wp4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b3;
                        qp7 qp7Var = currentFilter;
                        xp4 xp4Var2 = xp4Var;
                        switch (b6) {
                            case 0:
                                boolean z = qp7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = xp4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new zn4(qp7Var, null));
                                    break;
                                } else {
                                    Context context = xp4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new kh6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = qp7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = xp4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = qo6.M0(2131750713, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M02;
                                    dfVar2.X = qo6.M0(2131750712, null);
                                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(qo6.M0(2131751521, null), new j04(xp4Var2, qp7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(dfVar2);
                                    TextView textView = (TextView) dfVar2.d(-1);
                                    if (textView != null) {
                                        qsd.X(textView, ord.k7, null);
                                        break;
                                    }
                                } else {
                                    hw4.X0(filtersSetupActivity3, qp7Var.a, new eq3(xp4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (qo6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(tp4Var2, false));
                K.c0();
                break;
            case 21:
                hw4 hw4Var = (hw4) obj;
                vic vicVar = hw4Var.U1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = hw4Var.T1;
                ArrayList arrayList2 = hw4Var.c2;
                boolean z = hw4Var.V1;
                ArrayList arrayList3 = hw4Var.a2;
                int i = hw4Var.S1;
                e eVar = hw4Var.q1;
                dw4 dw4Var = hw4Var.f2;
                if (dw4Var == null || !dw4Var.r) {
                    if (arrayList3 == null) {
                        hw4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = dm3.n((TLRPC.Peer) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar.getMessagesController().n1(n));
                                }
                            }
                            if (z) {
                                m0d m0dVar = new m0d();
                                m0dVar.peers = new ArrayList<>();
                                a4c a4cVar = new a4c();
                                m0dVar.chatlist = a4cVar;
                                a4cVar.filter_id = i;
                                m0dVar.peers.addAll(arrayList4);
                                k0dVar = m0dVar;
                            } else if (vicVar == null) {
                                if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                                    hw4Var.dismiss();
                                    break;
                                } else {
                                    k0d k0dVar2 = new k0d();
                                    k0dVar2.peers = new ArrayList<>();
                                    k0dVar2.slug = hw4Var.R1;
                                    k0dVar2.peers.addAll(arrayList4);
                                    k0dVar = k0dVar2;
                                }
                            } else if (arrayList4.isEmpty()) {
                                j0d j0dVar = new j0d();
                                a4c a4cVar2 = new a4c();
                                j0dVar.chatlist = a4cVar2;
                                a4cVar2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(j0dVar, null);
                                eVar.getMessagesController().m2(i);
                                hw4Var.dismiss();
                                break;
                            } else {
                                l0d l0dVar = new l0d();
                                l0dVar.peers = new ArrayList<>();
                                a4c a4cVar3 = new a4c();
                                l0dVar.chatlist = a4cVar3;
                                a4cVar3.filter_id = i;
                                l0dVar.peers.addAll(arrayList4);
                                k0dVar = l0dVar;
                            }
                            yw5 parentLayout = eVar.getParentLayout();
                            if (z) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    if (lastFragment instanceof rx1) {
                                        rx1 rx1Var = (rx1) lastFragment;
                                        rx1Var.o6();
                                        undoView = rx1Var.R3;
                                    } else if (lastFragment instanceof zp3) {
                                        undoView = ((zp3) lastFragment).D3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).l0();
                                    } else if (lastFragment instanceof zn4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (xr1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) xr1.n(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.l0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        hw4Var.f2.a(true);
                                        hw4Var.t2 = eVar.getConnectionsManager().sendRequest(k0dVar, new aq0((Object) hw4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(dm3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        kq7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.N0;
                                        messagesController.M0 = new ArrayList(messagesController.L0);
                                        int i4 = 0;
                                        while (i4 < messagesController.M0.size()) {
                                            if (((qp7) messagesController.M0.get(i4)).a == i) {
                                                messagesController.M0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z2 = !isEmpty;
                                        messagesController.getNotificationCenter().k(e38.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new ud4(messagesController, i, z2, b2), new lfe((byte) 28, messagesController, z2));
                                        undoView2.k(0L, 88, hw4Var.W1, Integer.valueOf(arrayList4.size()), new jn4((Object) hw4Var, (Object) k0dVar, (Object) pair, (byte) 5), (Runnable) pair.second);
                                        hw4Var.u2 = true;
                                        hw4Var.dismiss();
                                        eVar.getMessagesController().m2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                pw1 pw1Var = new pw1(hw4Var, arrayList4, (byte) 25);
                                zv4 zv4Var = vicVar != null ? new zv4(pw1Var, parentLayout) : new zv4(parentLayout, pw1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (hw4Var.b2.contains(Long.valueOf(dm3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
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
                                hw4Var.f2.a(true);
                                hw4Var.t2 = eVar.getConnectionsManager().sendRequest(k0dVar, new l34(hw4Var, zv4Var, (byte) 6));
                                break;
                            }
                        } else {
                            dw4 dw4Var2 = hw4Var.f2;
                            int i6 = -hw4Var.w2;
                            hw4Var.w2 = i6;
                            an.F3(i6, dw4Var2, null);
                            oz0.H.a();
                            break;
                        }
                    } else {
                        hw4Var.dismiss();
                        break;
                    }
                }
                break;
            case 22:
                iz4 iz4Var = (iz4) obj;
                ArrayList arrayList7 = iz4Var.K;
                if (iz4Var.e()) {
                    hz4 hz4Var = iz4Var.M;
                    if (hz4Var != null && (gp3Var = ((dp3) hz4Var).a.G0) != null) {
                        gp3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (iz4Var.M != null && ((eq4) arrayList7.get(i7)).h) {
                            ((dp3) iz4Var.M).a((eq4) arrayList7.get(i7));
                        }
                    }
                    iz4Var.d();
                    break;
                } else {
                    Runnable runnable2 = iz4Var.H;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        iz4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 23:
                ((hv) obj).run();
                break;
            case 24:
                ((d82) obj).run();
                break;
            case 25:
                ((d82) obj).run();
                break;
            case 26:
                ((p55) ((o55) obj)).r.dismiss();
                break;
            case 27:
                d65 d65Var = (d65) obj;
                cp5 cp5Var = (cp5) view;
                if (cp5Var.H) {
                    d65Var.n1.remove(Long.valueOf(cp5Var.getUid()));
                    d65Var.C0();
                    break;
                } else {
                    cp5 cp5Var2 = d65Var.G1;
                    if (cp5Var2 != null) {
                        cp5Var2.a();
                    }
                    d65Var.G1 = cp5Var;
                    cp5Var.b();
                    break;
                }
            case 28:
                b65 b65Var = (b65) obj;
                d65 d65Var2 = b65Var.c;
                int i8 = (d65Var2.w1 + 1) % 3;
                d65Var2.w1 = i8;
                x55 x55Var = b65Var.b;
                if (x55Var != null) {
                    x55Var.b(i8, true);
                }
                d65Var2.A0();
                break;
            default:
                o75 o75Var = (o75) obj;
                TextView textView = o75Var.s1;
                y66 I = y66.I(o75Var.c, o75Var.K0, textView);
                int[] iArr = o75.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    I.h(new f53((Object) o75Var, i10, (byte) 11), qo6.G(i10 / 3600, "GiftOfferHours", new Object[0]), i10 == o75Var.A1);
                }
                I.Y(5);
                o75Var.x0(textView, I, true);
                break;
        }
    }
}
