// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ol9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm9 b;

    public /* synthetic */ ol9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gr9 U2;
        jr9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.o0();
                break;
            case 1:
                gm9Var.v0();
                break;
            case 2:
                if (!gm9Var.Q.I2()) {
                    gm9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                km9 km9Var = gm9Var.Q.R3;
                if (km9Var != null) {
                    km9Var.k();
                    break;
                }
                break;
            case 4:
                km9 km9Var2 = gm9Var.Q.R3;
                if (km9Var2 != null) {
                    km9Var2.i();
                    break;
                }
                break;
            case 5:
                gm9Var.l0();
                break;
            case 6:
                gm9 gm9Var2 = this.b;
                if (!gm9Var2.C0) {
                    if (gm9Var2.B0 == null) {
                        r44 r44Var = new r44(gm9Var2, true, false, false, gm9Var2.getParentActivity(), true, null, gm9Var2.P, true, gm9Var2.getResourceProvider(), false, false);
                        gm9Var2.B0 = r44Var;
                        r44Var.setVisibility(8);
                        r44 r44Var2 = gm9Var2.B0;
                        r44Var2.x2 = false;
                        r44Var2.setDelegate(new zl9(gm9Var2));
                        int indexOfChild = gm9Var2.P.indexOfChild(gm9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = gm9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = sye.e(-1, gm9Var2.g0(), 87);
                        e.bottomMargin = gm9Var2.U0;
                        gm9Var2.P.addView(gm9Var2.B0, indexOfChild, e);
                    }
                    int g0 = gm9Var2.g0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gm9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = sye.e(-1, g0, 87);
                    } else {
                        layoutParams.height = g0;
                    }
                    layoutParams.bottomMargin = gm9Var2.U0;
                    gm9Var2.B0.setLayoutParams(layoutParams);
                    gm9Var2.B0.setVisibility(0);
                    gm9Var2.C0 = true;
                    gm9Var2.E0 = g0 + gm9Var2.U0;
                    ml9 S2 = gm9Var2.Q.S2();
                    if (S2 != null) {
                        ol.u1(S2);
                    }
                    gm9Var2.e0();
                    gm9Var2.c0.j(h02.d, true);
                    break;
                } else {
                    gm9Var2.h0(true);
                    ml9 S22 = gm9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        ol.F3(S22);
                        break;
                    }
                }
                break;
            case 7:
                by5 by5Var = gm9Var.y0;
                if (by5Var != null) {
                    by5Var.v();
                    gm9Var.y0 = null;
                }
                final by5 K = by5.K(gm9Var, view);
                K.b0 = true;
                jl0 T2 = gm9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, of6.M0(2131753984, null), new nl9(gm9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, of6.M0(2131753990, null), new nl9(gm9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, of6.M0(2131753987, null), new nl9(gm9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, of6.M0(2131753989, null), new nl9(gm9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = of6.M0(2131753972, null);
                xn9 xn9Var = gm9Var.Q;
                Objects.requireNonNull(xn9Var);
                K.i(z, R.drawable.iv_details, null, M0, new b92(xn9Var, (byte) 1));
                boolean o2 = gm9Var.Q.o2();
                boolean r2 = gm9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, of6.M0(2131753998, null), new Runnable() { // from class: vl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                by5 by5Var2 = K;
                                gm9 gm9Var3 = gm9Var;
                                switch (b4) {
                                    case 0:
                                        gm9Var3.Q.u3(false);
                                        by5Var2.v();
                                        break;
                                    default:
                                        gm9Var3.Q.u3(true);
                                        by5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, of6.M0(2131753983, null), new Runnable() { // from class: vl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                by5 by5Var2 = K;
                                gm9 gm9Var3 = gm9Var;
                                switch (b4) {
                                    case 0:
                                        gm9Var3.Q.u3(false);
                                        by5Var2.v();
                                        break;
                                    default:
                                        gm9Var3.Q.u3(true);
                                        by5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                gm9Var.y0 = K;
                break;
            case 8:
                by5 by5Var2 = gm9Var.y0;
                if (by5Var2 != null) {
                    by5Var2.v();
                    gm9Var.y0 = null;
                }
                xn9 xn9Var2 = gm9Var.Q;
                gr9 gr9Var = xn9Var2.q4;
                if (gr9Var == null && (U2 = xn9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = gm9Var.Q.findFocus();
                    if ((findFocus instanceof ml9) && (q = U2.q((ml9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        gm9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        gr9Var = U2;
                    }
                }
                if (gr9Var != null && gr9Var.getModel() != null && !gr9Var.I.isEmpty()) {
                    gm9Var.Q.O4(gr9Var);
                    break;
                } else {
                    gm9Var.Q.U1(tr9.t(2, 2));
                    break;
                }
                break;
            case 9:
                by5 by5Var3 = gm9Var.y0;
                if (by5Var3 != null) {
                    by5Var3.v();
                    gm9Var.y0 = null;
                }
                jl0 T22 = gm9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                j92.o0(gm9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new t65(gm9Var, pageblockmath, (byte) 28), gm9Var.getResourceProvider());
                break;
            case 10:
                gm9Var.v0();
                sa7 sa7Var = gm9Var.P0;
                if (sa7Var != null) {
                    sa7Var.f(true);
                    gm9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                gm9Var.Q.j4 = null;
                gm9Var.q0(90, 0);
                break;
            case 12:
                gm9Var.Q.a5();
                gm9Var.D0();
                break;
            case 13:
                gm9Var.Q.g4(view);
                break;
            case 14:
                gm9Var.Q.h4();
                break;
            case 15:
                gm9Var.Q.e4();
                break;
            default:
                gm9Var.Q.i4();
                break;
        }
    }
}
