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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ok3 ok3Var;
        ivd ivdVar;
        im3 im3Var;
        byte b = this.a;
        UndoView undoView = null;
        boolean z = false;
        boolean z2 = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yh3) obj).Z0(true);
                break;
            case 1:
                final oi3 oi3Var = (oi3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oi3Var.getContext());
                String M0 = fj6.M0(2131752021, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131752019, null);
                String M02 = fj6.M0(2131752532, null);
                final boolean z3 = z ? 1 : 0;
                alertDialog$Builder.g(M02, new re() { // from class: mi3
                    @Override // re
                    public final void u(ze zeVar2, int i) {
                        byte b3 = z3;
                        oi3 oi3Var2 = oi3Var;
                        switch (b3) {
                            case 0:
                                oi3Var2.dismiss();
                                break;
                            default:
                                oi3Var2.dismiss();
                                c57 c57Var = oi3Var2.T1;
                                ((t81) c57Var.c).n0(oi3Var2.S1, oi3Var2.V1, oi3Var2.a2);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(fj6.M0(2131752024, null), new re() { // from class: mi3
                    @Override // re
                    public final void u(ze zeVar2, int i) {
                        byte b3 = b2;
                        oi3 oi3Var2 = oi3Var;
                        switch (b3) {
                            case 0:
                                oi3Var2.dismiss();
                                break;
                            default:
                                oi3Var2.dismiss();
                                c57 c57Var = oi3Var2.T1;
                                ((t81) c57Var.c).n0(oi3Var2.S1, oi3Var2.V1, oi3Var2.a2);
                                break;
                        }
                    }
                });
                zeVar.show();
                zeVar.i();
                break;
            case 2:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 3:
                ln3 ln3Var = (ln3) obj;
                mk7.w1(ln3Var.J).s.clear();
                mk7.g1().edit().remove("installReferer").commit();
                ln3Var.f();
                break;
            case 4:
                lc9 lc9Var = ((yn3) obj).f;
                if (!lc9Var.b()) {
                    lc9Var.setProgress(0.0f);
                    lc9Var.d();
                    break;
                }
                break;
            case 5:
                ((fd3) obj).run();
                break;
            case 6:
                ((vt3) obj).a();
                break;
            case 7:
                ((f24) obj).D0();
                break;
            case 8:
                Runnable runnable = ((r24) obj).U;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 9:
                g44 g44Var = (g44) obj;
                u54 u54Var = g44Var.J;
                ArrayList arrayList = u54Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((juc) arrayList.get(0)).set != null) {
                    mk7.w1(u54Var.g1).e4.edit().putLong("emoji_featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                    g44 g44Var2 = u54Var.V;
                    if (g44Var2 != null) {
                        g44Var2.q(1, 3);
                    }
                    b44 b44Var = u54Var.M;
                    if (b44Var != null) {
                        b44Var.p(u54Var.getEmojipacks());
                    }
                    g44Var.H();
                    break;
                }
                break;
            case 10:
                yc4 yc4Var = (yc4) view.getParent();
                juc stickerSet = yc4Var.getStickerSet();
                u54 u54Var2 = ((p54) obj).U;
                LongSparseArray longSparseArray = u54Var2.C1;
                LongSparseArray longSparseArray2 = u54Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (yc4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        u54Var2.x1.z(yc4Var.getStickerSet());
                        break;
                    } else {
                        yc4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        u54Var2.x1.m(yc4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 11:
                ((vp2) obj).dismiss();
                break;
            case 12:
                ((dd0) obj).z0();
                break;
            case 13:
                ((wj4) obj).U0();
                break;
            case 14:
                ((wj4) ((ie) obj).b).dismiss();
                break;
            case 15:
                lc9 lc9Var2 = (lc9) ((ie) obj).b;
                if (!lc9Var2.b()) {
                    lc9Var2.setProgress(0.0f);
                    lc9Var2.d();
                    break;
                }
                break;
            case 16:
                ((ck4) obj).c();
                break;
            case 17:
                cl4 cl4Var = (cl4) ((fq0) obj).e;
                if (cl4Var.E0 && (ok3Var = cl4Var.H0) != null) {
                    ok3Var.run();
                    break;
                }
                break;
            case 18:
                am4 am4Var = (am4) obj;
                uh6 uh6Var = am4Var.s;
                if ((!am4Var.r || uh6Var.c()) && am4Var.y != null) {
                    am4Var.r = true;
                    uh6Var.b = -1L;
                    uh6Var.c = -1L;
                    am4Var.n.invalidate();
                    wj4.W0(am4Var.L, am4Var.y, new al4(am4Var, (byte) 4));
                    break;
                }
                break;
            case 19:
                lc9 lc9Var3 = ((bm4) obj).a;
                if (!lc9Var3.b()) {
                    lc9Var3.setProgress(0.0f);
                    lc9Var3.d();
                    break;
                }
                break;
            case 20:
                final em4 em4Var = (em4) obj;
                am4 am4Var2 = (am4) view.getParent();
                final sj7 currentFilter = am4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = em4Var.e;
                h16 K = h16.K(filtersSetupActivity, am4Var2);
                String M03 = fj6.M0(2131750702, null);
                final boolean z4 = z2 ? 1 : 0;
                K.b(R.drawable.msg_edit, M03, new Runnable() { // from class: dm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = z4;
                        sj7 sj7Var = currentFilter;
                        em4 em4Var2 = em4Var;
                        switch (b3) {
                            case 0:
                                boolean z5 = sj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = em4Var2.e;
                                if (!z5) {
                                    filtersSetupActivity2.presentFragment(new ik4(sj7Var, null));
                                    break;
                                } else {
                                    Context context = em4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new kb6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = sj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = em4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M04 = fj6.M0(2131750713, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131750712, null);
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(fj6.M0(2131751521, null), new jx3(em4Var2, sj7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(zeVar2);
                                    TextView textView = (TextView) zeVar2.d(-1);
                                    if (textView != null) {
                                        ane.X(textView, yle.k7, null);
                                        break;
                                    }
                                } else {
                                    js4.X0(filtersSetupActivity3, sj7Var.a, new fn3(em4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, fj6.M0(2131750710, null), new Runnable() { // from class: dm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        sj7 sj7Var = currentFilter;
                        em4 em4Var2 = em4Var;
                        switch (b3) {
                            case 0:
                                boolean z5 = sj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = em4Var2.e;
                                if (!z5) {
                                    filtersSetupActivity2.presentFragment(new ik4(sj7Var, null));
                                    break;
                                } else {
                                    Context context = em4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new kb6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = sj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = em4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M04 = fj6.M0(2131750713, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131750712, null);
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    alertDialog$Builder2.j(fj6.M0(2131751521, null), new jx3(em4Var2, sj7Var, (byte) 5));
                                    filtersSetupActivity3.showDialog(zeVar2);
                                    TextView textView = (TextView) zeVar2.d(-1);
                                    if (textView != null) {
                                        ane.X(textView, yle.k7, null);
                                        break;
                                    }
                                } else {
                                    js4.X0(filtersSetupActivity3, sj7Var.a, new fn3(em4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (fj6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(am4Var2, false));
                K.c0();
                break;
            case 21:
                js4 js4Var = (js4) obj;
                q9d q9dVar = js4Var.U1;
                n9d n9dVar = js4Var.T1;
                ArrayList arrayList2 = js4Var.c2;
                boolean z5 = js4Var.V1;
                ArrayList arrayList3 = js4Var.a2;
                int i = js4Var.S1;
                e eVar = js4Var.q1;
                fs4 fs4Var = js4Var.f2;
                if (fs4Var == null || !fs4Var.r) {
                    if (arrayList3 == null) {
                        js4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z5) {
                        if (!arrayList2.isEmpty() || !(n9dVar instanceof o9d)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = gj3.n((ukc) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar.getMessagesController().n1(n));
                                }
                            }
                            if (z5) {
                                kvd kvdVar = new kvd();
                                kvdVar.peers = new ArrayList<>();
                                m5c m5cVar = new m5c();
                                kvdVar.chatlist = m5cVar;
                                m5cVar.filter_id = i;
                                kvdVar.peers.addAll(arrayList4);
                                ivdVar = kvdVar;
                            } else if (q9dVar == null) {
                                if ((n9dVar instanceof p9d) && arrayList4.isEmpty()) {
                                    js4Var.dismiss();
                                    break;
                                } else {
                                    ivd ivdVar2 = new ivd();
                                    ivdVar2.peers = new ArrayList<>();
                                    ivdVar2.slug = js4Var.R1;
                                    ivdVar2.peers.addAll(arrayList4);
                                    ivdVar = ivdVar2;
                                }
                            } else if (arrayList4.isEmpty()) {
                                hvd hvdVar = new hvd();
                                m5c m5cVar2 = new m5c();
                                hvdVar.chatlist = m5cVar2;
                                m5cVar2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(hvdVar, null);
                                eVar.getMessagesController().m2(i);
                                js4Var.dismiss();
                                break;
                            } else {
                                jvd jvdVar = new jvd();
                                jvdVar.peers = new ArrayList<>();
                                m5c m5cVar3 = new m5c();
                                jvdVar.chatlist = m5cVar3;
                                m5cVar3.filter_id = i;
                                jvdVar.peers.addAll(arrayList4);
                                ivdVar = jvdVar;
                            }
                            lr5 parentLayout = eVar.getParentLayout();
                            if (z5) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    byte b3 = 2;
                                    if (lastFragment instanceof yv1) {
                                        yv1 yv1Var = (yv1) lastFragment;
                                        yv1Var.o6();
                                        undoView = yv1Var.R3;
                                    } else if (lastFragment instanceof an3) {
                                        undoView = ((an3) lastFragment).D3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).l0();
                                    } else if (lastFragment instanceof ik4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (oq1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) oq1.n(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.l0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        js4Var.f2.a(true);
                                        js4Var.t2 = eVar.getConnectionsManager().sendRequest(ivdVar, new dp0((Object) js4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(gj3.m((g8c) arrayList4.get(i3))));
                                        }
                                        mk7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.N0;
                                        messagesController.M0 = new ArrayList(messagesController.L0);
                                        int i4 = 0;
                                        while (i4 < messagesController.M0.size()) {
                                            if (((sj7) messagesController.M0.get(i4)).a == i) {
                                                messagesController.M0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z6 = !isEmpty;
                                        messagesController.getNotificationCenter().k(ex7.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new ga4(messagesController, i, z6, b3), new s9f(messagesController, z6, (byte) 29));
                                        undoView2.k(0L, 88, js4Var.W1, Integer.valueOf(arrayList4.size()), new oj4((Object) js4Var, (Object) ivdVar, (Object) pair, (byte) 6), (Runnable) pair.second);
                                        js4Var.u2 = true;
                                        js4Var.dismiss();
                                        eVar.getMessagesController().m2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                ox1 ox1Var = new ox1(js4Var, arrayList4, (byte) 24);
                                cs4 cs4Var = q9dVar != null ? new cs4(ox1Var, parentLayout) : new cs4(parentLayout, ox1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (js4Var.b2.contains(Long.valueOf(gj3.m((g8c) arrayList4.get(i5))))) {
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
                                js4Var.f2.a(true);
                                js4Var.t2 = eVar.getConnectionsManager().sendRequest(ivdVar, new j04(js4Var, cs4Var, (byte) 6));
                                break;
                            }
                        } else {
                            fs4 fs4Var2 = js4Var.f2;
                            int i6 = -js4Var.w2;
                            js4Var.w2 = i6;
                            nm.F3(i6, fs4Var2, null);
                            oy0.H.a();
                            break;
                        }
                    } else {
                        js4Var.dismiss();
                        break;
                    }
                }
                break;
            case 22:
                jv4 jv4Var = (jv4) obj;
                ArrayList arrayList7 = jv4Var.K;
                if (jv4Var.e()) {
                    iv4 iv4Var = jv4Var.M;
                    if (iv4Var != null && (im3Var = ((hm3) iv4Var).a.G0) != null) {
                        im3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (jv4Var.M != null && ((lm4) arrayList7.get(i7)).h) {
                            ((hm3) jv4Var.M).a((lm4) arrayList7.get(i7));
                        }
                    }
                    jv4Var.d();
                    break;
                } else {
                    Runnable runnable2 = jv4Var.H;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        jv4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 23:
                ((tu) obj).run();
                break;
            case 24:
                ((e62) obj).run();
                break;
            case 25:
                ((e62) obj).run();
                break;
            case 26:
                ((p15) ((o15) obj)).r.dismiss();
                break;
            case 27:
                c25 c25Var = (c25) obj;
                rj5 rj5Var = (rj5) view;
                if (rj5Var.H) {
                    c25Var.n1.remove(Long.valueOf(rj5Var.getUid()));
                    c25Var.C0();
                    break;
                } else {
                    rj5 rj5Var2 = c25Var.G1;
                    if (rj5Var2 != null) {
                        rj5Var2.a();
                    }
                    c25Var.G1 = rj5Var;
                    rj5Var.b();
                    break;
                }
            case 28:
                b25 b25Var = (b25) obj;
                c25 c25Var2 = b25Var.c;
                int i8 = (c25Var2.w1 + 1) % 3;
                c25Var2.w1 = i8;
                x15 x15Var = b25Var.b;
                if (x15Var != null) {
                    x15Var.b(i8, true);
                }
                c25Var2.A0();
                break;
            default:
                o35 o35Var = (o35) obj;
                TextView textView = o35Var.s1;
                h16 I = h16.I(o35Var.c, o35Var.K0, textView);
                int[] iArr = o35.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    I.h(new l23((Object) o35Var, i10, (byte) 11), fj6.G(i10 / 3600, "GiftOfferHours", new Object[0]), i10 == o35Var.A1);
                }
                I.Y(5);
                o35Var.x0(textView, I, true);
                break;
        }
    }
}
