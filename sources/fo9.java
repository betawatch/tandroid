// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fo9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo9 b;

    public /* synthetic */ fo9(xo9 xo9Var, byte b) {
        this.a = b;
        this.b = xo9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ut9 W2;
        xt9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        qhc qhcVar = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        qhcVar = null;
        final xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                xo9Var.w0();
                break;
            case 1:
                xo9Var.D0();
                break;
            case 2:
                if (!xo9Var.T.K2()) {
                    xo9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                bp9 bp9Var = xo9Var.T.U3;
                if (bp9Var != null) {
                    bp9Var.k();
                    break;
                }
                break;
            case 4:
                bp9 bp9Var2 = xo9Var.T.U3;
                if (bp9Var2 != null) {
                    bp9Var2.i();
                    break;
                }
                break;
            case 5:
                xo9Var.t0();
                break;
            case 6:
                xo9 xo9Var2 = this.b;
                if (!xo9Var2.F0) {
                    if (xo9Var2.E0 == null) {
                        t54 t54Var = new t54(xo9Var2, true, false, false, xo9Var2.getParentActivity(), true, null, xo9Var2.S, true, xo9Var2.getResourceProvider(), false, false);
                        xo9Var2.E0 = t54Var;
                        t54Var.setVisibility(8);
                        t54 t54Var2 = xo9Var2.E0;
                        t54Var2.z2 = false;
                        t54Var2.setDelegate(new qo9(xo9Var2));
                        int indexOfChild = xo9Var2.S.indexOfChild(xo9Var2.e0);
                        if (indexOfChild < 0) {
                            indexOfChild = xo9Var2.S.getChildCount();
                        }
                        FrameLayout.LayoutParams e = nqh.e(-1, xo9Var2.o0(), 87);
                        e.bottomMargin = xo9Var2.X0;
                        xo9Var2.S.addView(xo9Var2.E0, indexOfChild, e);
                    }
                    int o0 = xo9Var2.o0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xo9Var2.E0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = nqh.e(-1, o0, 87);
                    } else {
                        layoutParams.height = o0;
                    }
                    layoutParams.bottomMargin = xo9Var2.X0;
                    xo9Var2.E0.setLayoutParams(layoutParams);
                    xo9Var2.E0.setVisibility(0);
                    xo9Var2.F0 = true;
                    xo9Var2.H0 = o0 + xo9Var2.X0;
                    do9 U2 = xo9Var2.T.U2();
                    if (U2 != null) {
                        nm.x1(U2);
                    }
                    xo9Var2.m0();
                    xo9Var2.f0.j(k02.d, true);
                    break;
                } else {
                    xo9Var2.p0(true);
                    do9 U22 = xo9Var2.T.U2();
                    if (U22 != null) {
                        U22.P();
                        nm.J3(U22);
                        break;
                    }
                }
                break;
            case 7:
                g16 g16Var = xo9Var.B0;
                if (g16Var != null) {
                    g16Var.v();
                    xo9Var.B0 = null;
                }
                final g16 K = g16.K(xo9Var, view);
                K.h0 = true;
                nm0 V2 = xo9Var.T.V2();
                K.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, ki6.M0(2131753952, null), new eo9(xo9Var, V2, (byte) 6));
                K.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, ki6.M0(2131753958, null), new eo9(xo9Var, V2, (byte) 7));
                K.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, ki6.M0(2131753955, null), new eo9(xo9Var, V2, (byte) 8));
                K.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, ki6.M0(2131753957, null), new eo9(xo9Var, V2, (byte) 9));
                boolean z = V2 != null && (V2.b instanceof TL_iv.pageBlockDetails);
                String M0 = ki6.M0(2131753940, null);
                mq9 mq9Var = xo9Var.T;
                Objects.requireNonNull(mq9Var);
                K.i(z, R.drawable.iv_details, null, M0, new b92(mq9Var, (byte) 1));
                boolean q2 = xo9Var.T.q2();
                boolean t2 = xo9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(R.drawable.iv_list_tab, ki6.M0(2131753966, null), new Runnable() { // from class: no9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                g16 g16Var2 = K;
                                xo9 xo9Var3 = xo9Var;
                                switch (b4) {
                                    case 0:
                                        xo9Var3.T.w3(false);
                                        g16Var2.v();
                                        break;
                                    default:
                                        xo9Var3.T.w3(true);
                                        g16Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(R.drawable.iv_list_untab, ki6.M0(2131753951, null), new Runnable() { // from class: no9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                g16 g16Var2 = K;
                                xo9 xo9Var3 = xo9Var;
                                switch (b4) {
                                    case 0:
                                        xo9Var3.T.w3(false);
                                        g16Var2.v();
                                        break;
                                    default:
                                        xo9Var3.T.w3(true);
                                        g16Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                xo9Var.B0 = K;
                break;
            case 8:
                g16 g16Var2 = xo9Var.B0;
                if (g16Var2 != null) {
                    g16Var2.v();
                    xo9Var.B0 = null;
                }
                mq9 mq9Var2 = xo9Var.T;
                ut9 ut9Var = mq9Var2.t4;
                if (ut9Var == null && (W2 = mq9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = xo9Var.T.findFocus();
                    if ((findFocus instanceof do9) && (q = W2.q((do9) findFocus)) != null) {
                        qhcVar = q.b;
                    }
                    if (qhcVar != null) {
                        xo9Var.T.k2(W2);
                        if (W2.L.add(qhcVar)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        ut9Var = W2;
                    }
                }
                if (ut9Var != null && ut9Var.getModel() != null && !ut9Var.L.isEmpty()) {
                    xo9Var.T.Q4(ut9Var);
                    break;
                } else {
                    xo9Var.T.W1(hu9.t(2, 2));
                    break;
                }
                break;
            case 9:
                g16 g16Var3 = xo9Var.B0;
                if (g16Var3 != null) {
                    g16Var3.v();
                    xo9Var.B0 = null;
                }
                nm0 V22 = xo9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                h92.p0(xo9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new jl9(xo9Var, pageblockmath, (byte) 3), xo9Var.getResourceProvider());
                break;
            case 10:
                xo9Var.D0();
                vc7 vc7Var = xo9Var.S0;
                if (vc7Var != null) {
                    vc7Var.f(true);
                    xo9Var.S0 = null;
                    break;
                }
                break;
            case 11:
                xo9Var.T.m4 = null;
                xo9Var.y0(90, 0);
                break;
            case 12:
                xo9Var.T.c5();
                xo9Var.L0();
                break;
            case 13:
                xo9Var.T.i4(view);
                break;
            case 14:
                xo9Var.T.j4();
                break;
            case 15:
                xo9Var.T.g4();
                break;
            default:
                xo9Var.T.k4();
                break;
        }
    }
}
