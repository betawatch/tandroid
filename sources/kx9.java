// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kx9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey9 b;

    public /* synthetic */ kx9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c3a W2;
        f3a q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                ey9Var.w0();
                break;
            case 1:
                ey9Var.D0();
                break;
            case 2:
                if (!ey9Var.T.K2()) {
                    ey9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                iy9 iy9Var = ey9Var.T.U3;
                if (iy9Var != null) {
                    iy9Var.k();
                    break;
                }
                break;
            case 4:
                iy9 iy9Var2 = ey9Var.T.U3;
                if (iy9Var2 != null) {
                    iy9Var2.i();
                    break;
                }
                break;
            case 5:
                ey9Var.t0();
                break;
            case 6:
                ey9 ey9Var2 = this.b;
                if (!ey9Var2.F0) {
                    if (ey9Var2.E0 == null) {
                        j94 j94Var = new j94(ey9Var2, true, false, false, ey9Var2.getParentActivity(), true, null, ey9Var2.S, true, ey9Var2.getResourceProvider(), false, false);
                        ey9Var2.E0 = j94Var;
                        j94Var.setVisibility(8);
                        j94 j94Var2 = ey9Var2.E0;
                        j94Var2.z2 = false;
                        j94Var2.setDelegate(new wx9(ey9Var2));
                        int indexOfChild = ey9Var2.S.indexOfChild(ey9Var2.e0);
                        if (indexOfChild < 0) {
                            indexOfChild = ey9Var2.S.getChildCount();
                        }
                        FrameLayout.LayoutParams e = tzg.e(-1, ey9Var2.o0(), 87);
                        e.bottomMargin = ey9Var2.X0;
                        ey9Var2.S.addView(ey9Var2.E0, indexOfChild, e);
                    }
                    int o0 = ey9Var2.o0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ey9Var2.E0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = tzg.e(-1, o0, 87);
                    } else {
                        layoutParams.height = o0;
                    }
                    layoutParams.bottomMargin = ey9Var2.X0;
                    ey9Var2.E0.setLayoutParams(layoutParams);
                    ey9Var2.E0.setVisibility(0);
                    ey9Var2.F0 = true;
                    ey9Var2.H0 = o0 + ey9Var2.X0;
                    ix9 U2 = ey9Var2.T.U2();
                    if (U2 != null) {
                        an.x1(U2);
                    }
                    ey9Var2.m0();
                    ey9Var2.f0.j(f22.d, true);
                    break;
                } else {
                    ey9Var2.p0(true);
                    ix9 U22 = ey9Var2.T.U2();
                    if (U22 != null) {
                        U22.P();
                        an.J3(U22);
                        break;
                    }
                }
                break;
            case 7:
                y66 y66Var = ey9Var.B0;
                if (y66Var != null) {
                    y66Var.v();
                    ey9Var.B0 = null;
                }
                final y66 K = y66.K(ey9Var, view);
                K.h0 = true;
                jn0 V2 = ey9Var.T.V2();
                K.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, qo6.M0(2131753952, null), new jx9(ey9Var, V2, (byte) 6));
                K.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, qo6.M0(2131753958, null), new jx9(ey9Var, V2, (byte) 7));
                K.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, qo6.M0(2131753955, null), new jx9(ey9Var, V2, (byte) 8));
                K.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, qo6.M0(2131753957, null), new jx9(ey9Var, V2, (byte) 9));
                boolean z = V2 != null && (V2.b instanceof TL_iv.pageBlockDetails);
                String M0 = qo6.M0(2131753940, null);
                uz9 uz9Var = ey9Var.T;
                Objects.requireNonNull(uz9Var);
                K.i(z, R.drawable.iv_details, null, M0, new bb2(uz9Var, (byte) 1));
                boolean q2 = ey9Var.T.q2();
                boolean t2 = ey9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(R.drawable.iv_list_tab, qo6.M0(2131753966, null), new Runnable() { // from class: sx9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                y66 y66Var2 = K;
                                ey9 ey9Var3 = ey9Var;
                                switch (b4) {
                                    case 0:
                                        ey9Var3.T.w3(false);
                                        y66Var2.v();
                                        break;
                                    default:
                                        ey9Var3.T.w3(true);
                                        y66Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(R.drawable.iv_list_untab, qo6.M0(2131753951, null), new Runnable() { // from class: sx9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                y66 y66Var2 = K;
                                ey9 ey9Var3 = ey9Var;
                                switch (b4) {
                                    case 0:
                                        ey9Var3.T.w3(false);
                                        y66Var2.v();
                                        break;
                                    default:
                                        ey9Var3.T.w3(true);
                                        y66Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                ey9Var.B0 = K;
                break;
            case 8:
                y66 y66Var2 = ey9Var.B0;
                if (y66Var2 != null) {
                    y66Var2.v();
                    ey9Var.B0 = null;
                }
                uz9 uz9Var2 = ey9Var.T;
                c3a c3aVar = uz9Var2.t4;
                if (c3aVar == null && (W2 = uz9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = ey9Var.T.findFocus();
                    if ((findFocus instanceof ix9) && (q = W2.q((ix9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        ey9Var.T.k2(W2);
                        if (W2.L.add(pagetablecell)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        c3aVar = W2;
                    }
                }
                if (c3aVar != null && c3aVar.getModel() != null && !c3aVar.L.isEmpty()) {
                    ey9Var.T.Q4(c3aVar);
                    break;
                } else {
                    ey9Var.T.W1(p3a.t(2, 2));
                    break;
                }
                break;
            case 9:
                y66 y66Var3 = ey9Var.B0;
                if (y66Var3 != null) {
                    y66Var3.v();
                    ey9Var.B0 = null;
                }
                jn0 V22 = ey9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                ib2.p0(ey9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new pu9(ey9Var, pageblockmath, (byte) 3), ey9Var.getResourceProvider());
                break;
            case 10:
                ey9Var.D0();
                vj7 vj7Var = ey9Var.S0;
                if (vj7Var != null) {
                    vj7Var.f(true);
                    ey9Var.S0 = null;
                    break;
                }
                break;
            case 11:
                ey9Var.T.m4 = null;
                ey9Var.y0(90, 0);
                break;
            case 12:
                ey9Var.T.c5();
                ey9Var.L0();
                break;
            case 13:
                ey9Var.T.i4(view);
                break;
            case 14:
                ey9Var.T.j4();
                break;
            case 15:
                ey9Var.T.g4();
                break;
            default:
                ey9Var.T.k4();
                break;
        }
    }
}
