// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class rw9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx9 b;

    public /* synthetic */ rw9(kx9 kx9Var, byte b) {
        this.a = b;
        this.b = kx9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i2a W2;
        l2a q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                kx9Var.w0();
                break;
            case 1:
                kx9Var.D0();
                break;
            case 2:
                if (!kx9Var.T.K2()) {
                    kx9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                ox9 ox9Var = kx9Var.T.U3;
                if (ox9Var != null) {
                    ox9Var.k();
                    break;
                }
                break;
            case 4:
                ox9 ox9Var2 = kx9Var.T.U3;
                if (ox9Var2 != null) {
                    ox9Var2.i();
                    break;
                }
                break;
            case 5:
                kx9Var.s0();
                break;
            case 6:
                kx9 kx9Var2 = this.b;
                if (!kx9Var2.F0) {
                    if (kx9Var2.E0 == null) {
                        n94 n94Var = new n94(kx9Var2, true, false, false, kx9Var2.getParentActivity(), true, null, kx9Var2.S, true, kx9Var2.getResourceProvider(), false, false);
                        kx9Var2.E0 = n94Var;
                        n94Var.setVisibility(8);
                        n94 n94Var2 = kx9Var2.E0;
                        n94Var2.z2 = false;
                        n94Var2.setDelegate(new dx9(kx9Var2));
                        int indexOfChild = kx9Var2.S.indexOfChild(kx9Var2.e0);
                        if (indexOfChild < 0) {
                            indexOfChild = kx9Var2.S.getChildCount();
                        }
                        FrameLayout.LayoutParams e = eff.e(-1, kx9Var2.n0(), 87);
                        e.bottomMargin = kx9Var2.X0;
                        kx9Var2.S.addView(kx9Var2.E0, indexOfChild, e);
                    }
                    int n0 = kx9Var2.n0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kx9Var2.E0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = eff.e(-1, n0, 87);
                    } else {
                        layoutParams.height = n0;
                    }
                    layoutParams.bottomMargin = kx9Var2.X0;
                    kx9Var2.E0.setLayoutParams(layoutParams);
                    kx9Var2.E0.setVisibility(0);
                    kx9Var2.F0 = true;
                    kx9Var2.H0 = n0 + kx9Var2.X0;
                    pw9 U2 = kx9Var2.T.U2();
                    if (U2 != null) {
                        cn.x1(U2);
                    }
                    kx9Var2.l0();
                    kx9Var2.f0.j(k22.d, true);
                    break;
                } else {
                    kx9Var2.o0(true);
                    pw9 U22 = kx9Var2.T.U2();
                    if (U22 != null) {
                        U22.P();
                        cn.I3(U22);
                        break;
                    }
                }
                break;
            case 7:
                d76 d76Var = kx9Var.B0;
                if (d76Var != null) {
                    d76Var.v();
                    kx9Var.B0 = null;
                }
                final d76 K = d76.K(kx9Var, view);
                K.h0 = true;
                mn0 V2 = kx9Var.T.V2();
                K.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, uo6.M0(2131753952, null), new qw9(kx9Var, V2, (byte) 6));
                K.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, uo6.M0(2131753958, null), new qw9(kx9Var, V2, (byte) 7));
                K.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, uo6.M0(2131753955, null), new qw9(kx9Var, V2, (byte) 8));
                K.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, uo6.M0(2131753957, null), new qw9(kx9Var, V2, (byte) 9));
                boolean z = V2 != null && (V2.b instanceof TL_iv.pageBlockDetails);
                String M0 = uo6.M0(2131753940, null);
                az9 az9Var = kx9Var.T;
                Objects.requireNonNull(az9Var);
                K.i(z, R.drawable.iv_details, null, M0, new gb2(az9Var, (byte) 1));
                boolean q2 = kx9Var.T.q2();
                boolean t2 = kx9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(R.drawable.iv_list_tab, uo6.M0(2131753966, null), new Runnable() { // from class: zw9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                d76 d76Var2 = K;
                                kx9 kx9Var3 = kx9Var;
                                switch (b4) {
                                    case 0:
                                        kx9Var3.T.w3(false);
                                        d76Var2.v();
                                        break;
                                    default:
                                        kx9Var3.T.w3(true);
                                        d76Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(R.drawable.iv_list_untab, uo6.M0(2131753951, null), new Runnable() { // from class: zw9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                d76 d76Var2 = K;
                                kx9 kx9Var3 = kx9Var;
                                switch (b4) {
                                    case 0:
                                        kx9Var3.T.w3(false);
                                        d76Var2.v();
                                        break;
                                    default:
                                        kx9Var3.T.w3(true);
                                        d76Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                kx9Var.B0 = K;
                break;
            case 8:
                d76 d76Var2 = kx9Var.B0;
                if (d76Var2 != null) {
                    d76Var2.v();
                    kx9Var.B0 = null;
                }
                az9 az9Var2 = kx9Var.T;
                i2a i2aVar = az9Var2.t4;
                if (i2aVar == null && (W2 = az9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = kx9Var.T.findFocus();
                    if ((findFocus instanceof pw9) && (q = W2.q((pw9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        kx9Var.T.k2(W2);
                        if (W2.L.add(pagetablecell)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        i2aVar = W2;
                    }
                }
                if (i2aVar != null && i2aVar.getModel() != null && !i2aVar.L.isEmpty()) {
                    kx9Var.T.Q4(i2aVar);
                    break;
                } else {
                    kx9Var.T.W1(v2a.t(2, 2));
                    break;
                }
                break;
            case 9:
                d76 d76Var3 = kx9Var.B0;
                if (d76Var3 != null) {
                    d76Var3.v();
                    kx9Var.B0 = null;
                }
                mn0 V22 = kx9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                ob2.o0(kx9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new ut9(kx9Var, pageblockmath, (byte) 3), kx9Var.getResourceProvider());
                break;
            case 10:
                kx9Var.D0();
                qj7 qj7Var = kx9Var.S0;
                if (qj7Var != null) {
                    qj7Var.f(true);
                    kx9Var.S0 = null;
                    break;
                }
                break;
            case 11:
                kx9Var.T.m4 = null;
                kx9Var.y0(90, 0);
                break;
            case 12:
                kx9Var.T.c5();
                kx9Var.L0();
                break;
            case 13:
                kx9Var.T.i4(view);
                break;
            case 14:
                kx9Var.T.j4();
                break;
            case 15:
                kx9Var.T.g4();
                break;
            default:
                kx9Var.T.k4();
                break;
        }
    }
}
