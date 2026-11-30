// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oi9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj9 b;

    public /* synthetic */ oi9(gj9 gj9Var, byte b) {
        this.a = b;
        this.b = gj9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fo9 Q2;
        io9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final gj9 gj9Var = this.b;
        switch (b) {
            case 0:
                gj9Var.m0();
                break;
            case 1:
                gj9Var.t0();
                break;
            case 2:
                if (!gj9Var.Q.E2()) {
                    gj9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                kj9 kj9Var = gj9Var.Q.R3;
                if (kj9Var != null) {
                    kj9Var.k();
                    break;
                }
                break;
            case 4:
                kj9 kj9Var2 = gj9Var.Q.R3;
                if (kj9Var2 != null) {
                    kj9Var2.i();
                    break;
                }
                break;
            case 5:
                gj9Var.j0();
                break;
            case 6:
                gj9 gj9Var2 = this.b;
                if (!gj9Var2.C0) {
                    if (gj9Var2.B0 == null) {
                        x24 x24Var = new x24(gj9Var2, true, false, false, gj9Var2.getParentActivity(), true, null, gj9Var2.P, true, gj9Var2.getResourceProvider(), false, false);
                        gj9Var2.B0 = x24Var;
                        x24Var.setVisibility(8);
                        x24 x24Var2 = gj9Var2.B0;
                        x24Var2.x2 = false;
                        x24Var2.setDelegate(new zi9(gj9Var2));
                        int indexOfChild = gj9Var2.P.indexOfChild(gj9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = gj9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = que.e(-1, gj9Var2.e0(), 87);
                        e.bottomMargin = gj9Var2.U0;
                        gj9Var2.P.addView(gj9Var2.B0, indexOfChild, e);
                    }
                    int e0 = gj9Var2.e0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gj9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = que.e(-1, e0, 87);
                    } else {
                        layoutParams.height = e0;
                    }
                    layoutParams.bottomMargin = gj9Var2.U0;
                    gj9Var2.B0.setLayoutParams(layoutParams);
                    gj9Var2.B0.setVisibility(0);
                    gj9Var2.C0 = true;
                    gj9Var2.E0 = e0 + gj9Var2.U0;
                    mi9 O2 = gj9Var2.Q.O2();
                    if (O2 != null) {
                        gl.u1(O2);
                    }
                    gj9Var2.c0();
                    gj9Var2.c0.j(jz1.d, true);
                    break;
                } else {
                    gj9Var2.f0(true);
                    mi9 O22 = gj9Var2.Q.O2();
                    if (O22 != null) {
                        O22.O();
                        gl.F3(O22);
                        break;
                    }
                }
                break;
            case 7:
                gv5 gv5Var = gj9Var.y0;
                if (gv5Var != null) {
                    gv5Var.v();
                    gj9Var.y0 = null;
                }
                final gv5 K = gv5.K(gj9Var, view);
                K.b0 = true;
                mk0 P2 = gj9Var.Q.P2();
                K.i(P2 == null || !P2.b(), R.drawable.field_carret_empty, null, sc6.M0(2131753984, null), new ni9(gj9Var, P2, (byte) 6));
                K.i((P2 == null || !P2.b() || P2.a() || P2.c()) ? false : true, R.drawable.iv_list, null, sc6.M0(2131753990, null), new ni9(gj9Var, P2, (byte) 7));
                K.i(P2 != null && P2.b() && !P2.a() && P2.c(), R.drawable.iv_ordered_list, null, sc6.M0(2131753987, null), new ni9(gj9Var, P2, (byte) 8));
                K.i(P2 != null && P2.b() && P2.a() && !P2.c(), R.drawable.iv_todo, null, sc6.M0(2131753989, null), new ni9(gj9Var, P2, (byte) 9));
                boolean z = P2 != null && (P2.b instanceof TL_iv.pageBlockDetails);
                String M0 = sc6.M0(2131753972, null);
                xk9 xk9Var = gj9Var.Q;
                Objects.requireNonNull(xk9Var);
                K.i(z, R.drawable.iv_details, null, M0, new s72(xk9Var, (byte) 1));
                boolean k2 = gj9Var.Q.k2();
                boolean n2 = gj9Var.Q.n2();
                if (k2 || n2) {
                    K.k();
                    if (k2) {
                        K.b(R.drawable.iv_list_tab, sc6.M0(2131753998, null), new Runnable() { // from class: vi9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                gv5 gv5Var2 = K;
                                gj9 gj9Var3 = gj9Var;
                                switch (b4) {
                                    case 0:
                                        gj9Var3.Q.q3(false);
                                        gv5Var2.v();
                                        break;
                                    default:
                                        gj9Var3.Q.q3(true);
                                        gv5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (n2) {
                        K.b(R.drawable.iv_list_untab, sc6.M0(2131753983, null), new Runnable() { // from class: vi9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                gv5 gv5Var2 = K;
                                gj9 gj9Var3 = gj9Var;
                                switch (b4) {
                                    case 0:
                                        gj9Var3.Q.q3(false);
                                        gv5Var2.v();
                                        break;
                                    default:
                                        gj9Var3.Q.q3(true);
                                        gv5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                gj9Var.y0 = K;
                break;
            case 8:
                gv5 gv5Var2 = gj9Var.y0;
                if (gv5Var2 != null) {
                    gv5Var2.v();
                    gj9Var.y0 = null;
                }
                xk9 xk9Var2 = gj9Var.Q;
                fo9 fo9Var = xk9Var2.q4;
                if (fo9Var == null && (Q2 = xk9Var2.Q2()) != null && Q2.getModel() != null) {
                    View findFocus = gj9Var.Q.findFocus();
                    if ((findFocus instanceof mi9) && (q = Q2.q((mi9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        gj9Var.Q.e2(Q2);
                        if (Q2.I.add(pagetablecell)) {
                            Q2.w.invalidate();
                            Q2.v();
                        }
                        fo9Var = Q2;
                    }
                }
                if (fo9Var != null && fo9Var.getModel() != null && !fo9Var.I.isEmpty()) {
                    gj9Var.Q.K4(fo9Var);
                    break;
                } else {
                    gj9Var.Q.Q1(so9.t(2, 2));
                    break;
                }
                break;
            case 9:
                gv5 gv5Var3 = gj9Var.y0;
                if (gv5Var3 != null) {
                    gv5Var3.v();
                    gj9Var.y0 = null;
                }
                mk0 P22 = gj9Var.Q.P2();
                if (P22 != null) {
                    TL_iv.PageBlock pageBlock = P22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                b82.W(gj9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new s45(gj9Var, pageblockmath, (byte) 27), gj9Var.getResourceProvider());
                break;
            case 10:
                gj9Var.t0();
                x77 x77Var = gj9Var.P0;
                if (x77Var != null) {
                    x77Var.f(true);
                    gj9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                gj9Var.Q.j4 = null;
                gj9Var.o0(90, 0);
                break;
            case 12:
                gj9Var.Q.W4();
                gj9Var.C0();
                break;
            case 13:
                gj9Var.Q.c4(view);
                break;
            case 14:
                gj9Var.Q.d4();
                break;
            case 15:
                gj9Var.Q.a4();
                break;
            default:
                gj9Var.Q.e4();
                break;
        }
    }
}
