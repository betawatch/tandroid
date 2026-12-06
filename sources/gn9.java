// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class gn9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;

    public /* synthetic */ gn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ws9 U2;
        zs9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.o0();
                break;
            case 1:
                yn9Var.v0();
                break;
            case 2:
                if (!yn9Var.Q.I2()) {
                    yn9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                co9 co9Var = yn9Var.Q.S3;
                if (co9Var != null) {
                    co9Var.k();
                    break;
                }
                break;
            case 4:
                co9 co9Var2 = yn9Var.Q.S3;
                if (co9Var2 != null) {
                    co9Var2.i();
                    break;
                }
                break;
            case 5:
                yn9Var.l0();
                break;
            case 6:
                yn9 yn9Var2 = this.b;
                if (!yn9Var2.C0) {
                    if (yn9Var2.B0 == null) {
                        w44 w44Var = new w44(yn9Var2, true, false, false, yn9Var2.getParentActivity(), true, null, yn9Var2.P, true, yn9Var2.getResourceProvider(), false, false);
                        yn9Var2.B0 = w44Var;
                        w44Var.setVisibility(8);
                        w44 w44Var2 = yn9Var2.B0;
                        w44Var2.x2 = false;
                        w44Var2.setDelegate(new rn9(yn9Var2));
                        int indexOfChild = yn9Var2.P.indexOfChild(yn9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = yn9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = n0f.e(-1, yn9Var2.g0(), 87);
                        e.bottomMargin = yn9Var2.U0;
                        yn9Var2.P.addView(yn9Var2.B0, indexOfChild, e);
                    }
                    int g0 = yn9Var2.g0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yn9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = n0f.e(-1, g0, 87);
                    } else {
                        layoutParams.height = g0;
                    }
                    layoutParams.bottomMargin = yn9Var2.U0;
                    yn9Var2.B0.setLayoutParams(layoutParams);
                    yn9Var2.B0.setVisibility(0);
                    yn9Var2.C0 = true;
                    yn9Var2.E0 = g0 + yn9Var2.U0;
                    en9 S2 = yn9Var2.Q.S2();
                    if (S2 != null) {
                        ul.v1(S2);
                    }
                    yn9Var2.e0();
                    yn9Var2.c0.j(m02.d, true);
                    break;
                } else {
                    yn9Var2.h0(true);
                    en9 S22 = yn9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        ul.G3(S22);
                        break;
                    }
                }
                break;
            case 7:
                sy5 sy5Var = yn9Var.y0;
                if (sy5Var != null) {
                    sy5Var.v();
                    yn9Var.y0 = null;
                }
                final sy5 K = sy5.K(yn9Var, view);
                K.h0 = true;
                ql0 T2 = yn9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, fg6.M0(2131753984, null), new fn9(yn9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, fg6.M0(2131753990, null), new fn9(yn9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, fg6.M0(2131753987, null), new fn9(yn9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, fg6.M0(2131753989, null), new fn9(yn9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = fg6.M0(2131753972, null);
                op9 op9Var = yn9Var.Q;
                Objects.requireNonNull(op9Var);
                K.i(z, R.drawable.iv_details, null, M0, new g92(op9Var, (byte) 1));
                boolean o2 = yn9Var.Q.o2();
                boolean r2 = yn9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, fg6.M0(2131753998, null), new Runnable() { // from class: nn9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                sy5 sy5Var2 = K;
                                yn9 yn9Var3 = yn9Var;
                                switch (b4) {
                                    case 0:
                                        yn9Var3.Q.u3(false);
                                        sy5Var2.v();
                                        break;
                                    default:
                                        yn9Var3.Q.u3(true);
                                        sy5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, fg6.M0(2131753983, null), new Runnable() { // from class: nn9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                sy5 sy5Var2 = K;
                                yn9 yn9Var3 = yn9Var;
                                switch (b4) {
                                    case 0:
                                        yn9Var3.Q.u3(false);
                                        sy5Var2.v();
                                        break;
                                    default:
                                        yn9Var3.Q.u3(true);
                                        sy5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                yn9Var.y0 = K;
                break;
            case 8:
                sy5 sy5Var2 = yn9Var.y0;
                if (sy5Var2 != null) {
                    sy5Var2.v();
                    yn9Var.y0 = null;
                }
                op9 op9Var2 = yn9Var.Q;
                ws9 ws9Var = op9Var2.r4;
                if (ws9Var == null && (U2 = op9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = yn9Var.Q.findFocus();
                    if ((findFocus instanceof en9) && (q = U2.q((en9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        yn9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        ws9Var = U2;
                    }
                }
                if (ws9Var != null && ws9Var.getModel() != null && !ws9Var.I.isEmpty()) {
                    yn9Var.Q.O4(ws9Var);
                    break;
                } else {
                    yn9Var.Q.U1(kt9.t(2, 2));
                    break;
                }
                break;
            case 9:
                sy5 sy5Var3 = yn9Var.y0;
                if (sy5Var3 != null) {
                    sy5Var3.v();
                    yn9Var.y0 = null;
                }
                ql0 T22 = yn9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                o92.o0(yn9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new j75(yn9Var, pageblockmath, (byte) 28), yn9Var.getResourceProvider());
                break;
            case 10:
                yn9Var.v0();
                kb7 kb7Var = yn9Var.P0;
                if (kb7Var != null) {
                    kb7Var.f(true);
                    yn9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                yn9Var.Q.k4 = null;
                yn9Var.q0(90, 0);
                break;
            case 12:
                yn9Var.Q.a5();
                yn9Var.D0();
                break;
            case 13:
                yn9Var.Q.g4(view);
                break;
            case 14:
                yn9Var.Q.h4();
                break;
            case 15:
                yn9Var.Q.e4();
                break;
            default:
                yn9Var.Q.i4();
                break;
        }
    }
}
