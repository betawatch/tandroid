// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ik9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk9 b;

    public /* synthetic */ ik9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tp9 W2;
        wp9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        kmc kmcVar = null;
        r7 = null;
        flc flcVar = null;
        kmcVar = null;
        final zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                zk9Var.v0();
                break;
            case 1:
                zk9Var.C0();
                break;
            case 2:
                if (!zk9Var.T.K2()) {
                    zk9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                dl9 dl9Var = zk9Var.T.U3;
                if (dl9Var != null) {
                    dl9Var.k();
                    break;
                }
                break;
            case 4:
                dl9 dl9Var2 = zk9Var.T.U3;
                if (dl9Var2 != null) {
                    dl9Var2.i();
                    break;
                }
                break;
            case 5:
                zk9Var.s0();
                break;
            case 6:
                zk9 zk9Var2 = this.b;
                if (!zk9Var2.F0) {
                    if (zk9Var2.E0 == null) {
                        w34 w34Var = new w34(zk9Var2, true, false, false, zk9Var2.getParentActivity(), true, null, zk9Var2.S, true, zk9Var2.getResourceProvider(), false, false);
                        zk9Var2.E0 = w34Var;
                        w34Var.setVisibility(8);
                        w34 w34Var2 = zk9Var2.E0;
                        w34Var2.z2 = false;
                        w34Var2.setDelegate(new sk9(zk9Var2));
                        int indexOfChild = zk9Var2.S.indexOfChild(zk9Var2.e0);
                        if (indexOfChild < 0) {
                            indexOfChild = zk9Var2.S.getChildCount();
                        }
                        FrameLayout.LayoutParams e = g2i.e(-1, zk9Var2.n0(), 87);
                        e.bottomMargin = zk9Var2.X0;
                        zk9Var2.S.addView(zk9Var2.E0, indexOfChild, e);
                    }
                    int n0 = zk9Var2.n0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zk9Var2.E0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = g2i.e(-1, n0, 87);
                    } else {
                        layoutParams.height = n0;
                    }
                    layoutParams.bottomMargin = zk9Var2.X0;
                    zk9Var2.E0.setLayoutParams(layoutParams);
                    zk9Var2.E0.setVisibility(0);
                    zk9Var2.F0 = true;
                    zk9Var2.H0 = n0 + zk9Var2.X0;
                    gk9 U2 = zk9Var2.T.U2();
                    if (U2 != null) {
                        pm.x1(U2);
                    }
                    zk9Var2.l0();
                    zk9Var2.f0.j(hz1.d, true);
                    break;
                } else {
                    zk9Var2.o0(true);
                    gk9 U22 = zk9Var2.T.U2();
                    if (U22 != null) {
                        U22.P();
                        pm.J3(U22);
                        break;
                    }
                }
                break;
            case 7:
                wx5 wx5Var = zk9Var.B0;
                if (wx5Var != null) {
                    wx5Var.v();
                    zk9Var.B0 = null;
                }
                final wx5 K = wx5.K(zk9Var, view);
                K.h0 = true;
                hm0 V2 = zk9Var.T.V2();
                K.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, rf6.M0(2131753952, null), new hk9(zk9Var, V2, (byte) 6));
                K.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, rf6.M0(2131753958, null), new hk9(zk9Var, V2, (byte) 7));
                K.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, rf6.M0(2131753955, null), new hk9(zk9Var, V2, (byte) 8));
                K.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, rf6.M0(2131753957, null), new hk9(zk9Var, V2, (byte) 9));
                boolean z = V2 != null && (V2.b instanceof mkc);
                String M0 = rf6.M0(2131753940, null);
                om9 om9Var = zk9Var.T;
                Objects.requireNonNull(om9Var);
                K.i(z, R.drawable.iv_details, null, M0, new v72(om9Var, (byte) 1));
                boolean q2 = zk9Var.T.q2();
                boolean t2 = zk9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(R.drawable.iv_list_tab, rf6.M0(2131753966, null), new Runnable() { // from class: qk9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                wx5 wx5Var2 = K;
                                zk9 zk9Var3 = zk9Var;
                                switch (b4) {
                                    case 0:
                                        zk9Var3.T.w3(false);
                                        wx5Var2.v();
                                        break;
                                    default:
                                        zk9Var3.T.w3(true);
                                        wx5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(R.drawable.iv_list_untab, rf6.M0(2131753951, null), new Runnable() { // from class: qk9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                wx5 wx5Var2 = K;
                                zk9 zk9Var3 = zk9Var;
                                switch (b4) {
                                    case 0:
                                        zk9Var3.T.w3(false);
                                        wx5Var2.v();
                                        break;
                                    default:
                                        zk9Var3.T.w3(true);
                                        wx5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                zk9Var.B0 = K;
                break;
            case 8:
                wx5 wx5Var2 = zk9Var.B0;
                if (wx5Var2 != null) {
                    wx5Var2.v();
                    zk9Var.B0 = null;
                }
                om9 om9Var2 = zk9Var.T;
                tp9 tp9Var = om9Var2.t4;
                if (tp9Var == null && (W2 = om9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = zk9Var.T.findFocus();
                    if ((findFocus instanceof gk9) && (q = W2.q((gk9) findFocus)) != null) {
                        kmcVar = q.b;
                    }
                    if (kmcVar != null) {
                        zk9Var.T.k2(W2);
                        if (W2.L.add(kmcVar)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        tp9Var = W2;
                    }
                }
                if (tp9Var != null && tp9Var.getModel() != null && !tp9Var.L.isEmpty()) {
                    zk9Var.T.Q4(tp9Var);
                    break;
                } else {
                    zk9Var.T.W1(cq9.t(2, 2));
                    break;
                }
                break;
            case 9:
                wx5 wx5Var3 = zk9Var.B0;
                if (wx5Var3 != null) {
                    wx5Var3.v();
                    zk9Var.B0 = null;
                }
                hm0 V22 = zk9Var.T.V2();
                if (V22 != null) {
                    wjc wjcVar = V22.b;
                    if (wjcVar instanceof flc) {
                        flcVar = (flc) wjcVar;
                    }
                }
                b82.o0(zk9Var.getParentActivity(), (flcVar == null || TextUtils.isEmpty(flcVar.source)) ? "" : flcVar.source, new li9(zk9Var, flcVar, (byte) 2), zk9Var.getResourceProvider());
                break;
            case 10:
                zk9Var.C0();
                w97 w97Var = zk9Var.S0;
                if (w97Var != null) {
                    w97Var.f(true);
                    zk9Var.S0 = null;
                    break;
                }
                break;
            case 11:
                zk9Var.T.m4 = null;
                zk9Var.x0(90, 0);
                break;
            case 12:
                zk9Var.T.c5();
                zk9Var.L0();
                break;
            case 13:
                zk9Var.T.i4(view);
                break;
            case 14:
                zk9Var.T.j4();
                break;
            case 15:
                zk9Var.T.g4();
                break;
            default:
                zk9Var.T.k4();
                break;
        }
    }
}
