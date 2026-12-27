// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lw9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx9 b;

    public /* synthetic */ lw9(fx9 fx9Var, byte b) {
        this.a = b;
        this.b = fx9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d2a W2;
        g2a q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final fx9 fx9Var = this.b;
        switch (b) {
            case 0:
                fx9Var.w0();
                break;
            case 1:
                fx9Var.D0();
                break;
            case 2:
                if (!fx9Var.T.K2()) {
                    fx9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                jx9 jx9Var = fx9Var.T.U3;
                if (jx9Var != null) {
                    jx9Var.k();
                    break;
                }
                break;
            case 4:
                jx9 jx9Var2 = fx9Var.T.U3;
                if (jx9Var2 != null) {
                    jx9Var2.i();
                    break;
                }
                break;
            case 5:
                fx9Var.t0();
                break;
            case 6:
                fx9 fx9Var2 = this.b;
                if (!fx9Var2.F0) {
                    if (fx9Var2.E0 == null) {
                        i94 i94Var = new i94(fx9Var2, true, false, false, fx9Var2.getParentActivity(), true, null, fx9Var2.S, true, fx9Var2.getResourceProvider(), false, false);
                        fx9Var2.E0 = i94Var;
                        i94Var.setVisibility(8);
                        i94 i94Var2 = fx9Var2.E0;
                        i94Var2.z2 = false;
                        i94Var2.setDelegate(new xw9(fx9Var2));
                        int indexOfChild = fx9Var2.S.indexOfChild(fx9Var2.e0);
                        if (indexOfChild < 0) {
                            indexOfChild = fx9Var2.S.getChildCount();
                        }
                        FrameLayout.LayoutParams e = hyg.e(-1, fx9Var2.o0(), 87);
                        e.bottomMargin = fx9Var2.X0;
                        fx9Var2.S.addView(fx9Var2.E0, indexOfChild, e);
                    }
                    int o0 = fx9Var2.o0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fx9Var2.E0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = hyg.e(-1, o0, 87);
                    } else {
                        layoutParams.height = o0;
                    }
                    layoutParams.bottomMargin = fx9Var2.X0;
                    fx9Var2.E0.setLayoutParams(layoutParams);
                    fx9Var2.E0.setVisibility(0);
                    fx9Var2.F0 = true;
                    fx9Var2.H0 = o0 + fx9Var2.X0;
                    jw9 U2 = fx9Var2.T.U2();
                    if (U2 != null) {
                        an.x1(U2);
                    }
                    fx9Var2.m0();
                    fx9Var2.f0.j(e22.d, true);
                    break;
                } else {
                    fx9Var2.p0(true);
                    jw9 U22 = fx9Var2.T.U2();
                    if (U22 != null) {
                        U22.P();
                        an.J3(U22);
                        break;
                    }
                }
                break;
            case 7:
                w66 w66Var = fx9Var.B0;
                if (w66Var != null) {
                    w66Var.v();
                    fx9Var.B0 = null;
                }
                final w66 K = w66.K(fx9Var, view);
                K.h0 = true;
                jn0 V2 = fx9Var.T.V2();
                K.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, oo6.M0(2131753952, null), new kw9(fx9Var, V2, (byte) 6));
                K.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, oo6.M0(2131753958, null), new kw9(fx9Var, V2, (byte) 7));
                K.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, oo6.M0(2131753955, null), new kw9(fx9Var, V2, (byte) 8));
                K.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, oo6.M0(2131753957, null), new kw9(fx9Var, V2, (byte) 9));
                boolean z = V2 != null && (V2.b instanceof TL_iv.pageBlockDetails);
                String M0 = oo6.M0(2131753940, null);
                uy9 uy9Var = fx9Var.T;
                Objects.requireNonNull(uy9Var);
                K.i(z, R.drawable.iv_details, null, M0, new ab2(uy9Var, (byte) 1));
                boolean q2 = fx9Var.T.q2();
                boolean t2 = fx9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(R.drawable.iv_list_tab, oo6.M0(2131753966, null), new Runnable() { // from class: tw9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                w66 w66Var2 = K;
                                fx9 fx9Var3 = fx9Var;
                                switch (b4) {
                                    case 0:
                                        fx9Var3.T.w3(false);
                                        w66Var2.v();
                                        break;
                                    default:
                                        fx9Var3.T.w3(true);
                                        w66Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(R.drawable.iv_list_untab, oo6.M0(2131753951, null), new Runnable() { // from class: tw9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                w66 w66Var2 = K;
                                fx9 fx9Var3 = fx9Var;
                                switch (b4) {
                                    case 0:
                                        fx9Var3.T.w3(false);
                                        w66Var2.v();
                                        break;
                                    default:
                                        fx9Var3.T.w3(true);
                                        w66Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                fx9Var.B0 = K;
                break;
            case 8:
                w66 w66Var2 = fx9Var.B0;
                if (w66Var2 != null) {
                    w66Var2.v();
                    fx9Var.B0 = null;
                }
                uy9 uy9Var2 = fx9Var.T;
                d2a d2aVar = uy9Var2.t4;
                if (d2aVar == null && (W2 = uy9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = fx9Var.T.findFocus();
                    if ((findFocus instanceof jw9) && (q = W2.q((jw9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        fx9Var.T.k2(W2);
                        if (W2.L.add(pagetablecell)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        d2aVar = W2;
                    }
                }
                if (d2aVar != null && d2aVar.getModel() != null && !d2aVar.L.isEmpty()) {
                    fx9Var.T.Q4(d2aVar);
                    break;
                } else {
                    fx9Var.T.W1(q2a.t(2, 2));
                    break;
                }
                break;
            case 9:
                w66 w66Var3 = fx9Var.B0;
                if (w66Var3 != null) {
                    w66Var3.v();
                    fx9Var.B0 = null;
                }
                jn0 V22 = fx9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                hb2.p0(fx9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new qt9(fx9Var, pageblockmath, (byte) 3), fx9Var.getResourceProvider());
                break;
            case 10:
                fx9Var.D0();
                hj7 hj7Var = fx9Var.S0;
                if (hj7Var != null) {
                    hj7Var.f(true);
                    fx9Var.S0 = null;
                    break;
                }
                break;
            case 11:
                fx9Var.T.m4 = null;
                fx9Var.y0(90, 0);
                break;
            case 12:
                fx9Var.T.c5();
                fx9Var.L0();
                break;
            case 13:
                fx9Var.T.i4(view);
                break;
            case 14:
                fx9Var.T.j4();
                break;
            case 15:
                fx9Var.T.g4();
                break;
            default:
                fx9Var.T.k4();
                break;
        }
    }
}
