// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ao9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so9 b;

    public /* synthetic */ ao9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rt9 U2;
        ut9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final so9 so9Var = this.b;
        switch (b) {
            case 0:
                so9Var.o0();
                break;
            case 1:
                so9Var.v0();
                break;
            case 2:
                if (!so9Var.Q.I2()) {
                    so9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                wo9 wo9Var = so9Var.Q.S3;
                if (wo9Var != null) {
                    wo9Var.k();
                    break;
                }
                break;
            case 4:
                wo9 wo9Var2 = so9Var.Q.S3;
                if (wo9Var2 != null) {
                    wo9Var2.i();
                    break;
                }
                break;
            case 5:
                so9Var.l0();
                break;
            case 6:
                so9 so9Var2 = this.b;
                if (!so9Var2.C0) {
                    if (so9Var2.B0 == null) {
                        a54 a54Var = new a54(so9Var2, true, false, false, so9Var2.getParentActivity(), true, null, so9Var2.P, true, so9Var2.getResourceProvider(), false, false);
                        so9Var2.B0 = a54Var;
                        a54Var.setVisibility(8);
                        a54 a54Var2 = so9Var2.B0;
                        a54Var2.x2 = false;
                        a54Var2.setDelegate(new lo9(so9Var2));
                        int indexOfChild = so9Var2.P.indexOfChild(so9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = so9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = k1f.e(-1, so9Var2.g0(), 87);
                        e.bottomMargin = so9Var2.U0;
                        so9Var2.P.addView(so9Var2.B0, indexOfChild, e);
                    }
                    int g0 = so9Var2.g0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) so9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = k1f.e(-1, g0, 87);
                    } else {
                        layoutParams.height = g0;
                    }
                    layoutParams.bottomMargin = so9Var2.U0;
                    so9Var2.B0.setLayoutParams(layoutParams);
                    so9Var2.B0.setVisibility(0);
                    so9Var2.C0 = true;
                    so9Var2.E0 = g0 + so9Var2.U0;
                    yn9 S2 = so9Var2.Q.S2();
                    if (S2 != null) {
                        bm.w1(S2);
                    }
                    so9Var2.e0();
                    so9Var2.c0.j(q02.d, true);
                    break;
                } else {
                    so9Var2.h0(true);
                    yn9 S22 = so9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        bm.H3(S22);
                        break;
                    }
                }
                break;
            case 7:
                wz5 wz5Var = so9Var.y0;
                if (wz5Var != null) {
                    wz5Var.v();
                    so9Var.y0 = null;
                }
                final wz5 K = wz5.K(so9Var, view);
                K.h0 = true;
                vl0 T2 = so9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, kh6.M0(2131753984, null), new zn9(so9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, kh6.M0(2131753990, null), new zn9(so9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, kh6.M0(2131753987, null), new zn9(so9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, kh6.M0(2131753989, null), new zn9(so9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = kh6.M0(2131753972, null);
                jq9 jq9Var = so9Var.Q;
                Objects.requireNonNull(jq9Var);
                K.i(z, R.drawable.iv_details, null, M0, new k92(jq9Var, (byte) 1));
                boolean o2 = so9Var.Q.o2();
                boolean r2 = so9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, kh6.M0(2131753998, null), new Runnable() { // from class: ho9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                wz5 wz5Var2 = K;
                                so9 so9Var3 = so9Var;
                                switch (b4) {
                                    case 0:
                                        so9Var3.Q.u3(false);
                                        wz5Var2.v();
                                        break;
                                    default:
                                        so9Var3.Q.u3(true);
                                        wz5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, kh6.M0(2131753983, null), new Runnable() { // from class: ho9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                wz5 wz5Var2 = K;
                                so9 so9Var3 = so9Var;
                                switch (b4) {
                                    case 0:
                                        so9Var3.Q.u3(false);
                                        wz5Var2.v();
                                        break;
                                    default:
                                        so9Var3.Q.u3(true);
                                        wz5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                so9Var.y0 = K;
                break;
            case 8:
                wz5 wz5Var2 = so9Var.y0;
                if (wz5Var2 != null) {
                    wz5Var2.v();
                    so9Var.y0 = null;
                }
                jq9 jq9Var2 = so9Var.Q;
                rt9 rt9Var = jq9Var2.r4;
                if (rt9Var == null && (U2 = jq9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = so9Var.Q.findFocus();
                    if ((findFocus instanceof yn9) && (q = U2.q((yn9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        so9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        rt9Var = U2;
                    }
                }
                if (rt9Var != null && rt9Var.getModel() != null && !rt9Var.I.isEmpty()) {
                    so9Var.Q.O4(rt9Var);
                    break;
                } else {
                    so9Var.Q.U1(fu9.t(2, 2));
                    break;
                }
                break;
            case 9:
                wz5 wz5Var3 = so9Var.y0;
                if (wz5Var3 != null) {
                    wz5Var3.v();
                    so9Var.y0 = null;
                }
                vl0 T22 = so9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                s92.o0(so9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new u75(so9Var, pageblockmath, (byte) 29), so9Var.getResourceProvider());
                break;
            case 10:
                so9Var.v0();
                pc7 pc7Var = so9Var.P0;
                if (pc7Var != null) {
                    pc7Var.f(true);
                    so9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                so9Var.Q.k4 = null;
                so9Var.q0(90, 0);
                break;
            case 12:
                so9Var.Q.a5();
                so9Var.D0();
                break;
            case 13:
                so9Var.Q.g4(view);
                break;
            case 14:
                so9Var.Q.h4();
                break;
            case 15:
                so9Var.Q.e4();
                break;
            default:
                so9Var.Q.i4();
                break;
        }
    }
}
