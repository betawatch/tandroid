// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rn9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko9 b;

    public /* synthetic */ rn9(ko9 ko9Var, byte b) {
        this.a = b;
        this.b = ko9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kt9 U2;
        nt9 q;
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final ko9 ko9Var = this.b;
        switch (b) {
            case 0:
                ko9Var.p0();
                break;
            case 1:
                ko9Var.w0();
                break;
            case 2:
                if (!ko9Var.Q.I2()) {
                    ko9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                oo9 oo9Var = ko9Var.Q.S3;
                if (oo9Var != null) {
                    oo9Var.k();
                    break;
                }
                break;
            case 4:
                oo9 oo9Var2 = ko9Var.Q.S3;
                if (oo9Var2 != null) {
                    oo9Var2.i();
                    break;
                }
                break;
            case 5:
                ko9Var.m0();
                break;
            case 6:
                ko9 ko9Var2 = this.b;
                if (!ko9Var2.C0) {
                    if (ko9Var2.B0 == null) {
                        y44 y44Var = new y44(ko9Var2, true, false, false, ko9Var2.getParentActivity(), true, null, ko9Var2.P, true, ko9Var2.getResourceProvider(), false, false);
                        ko9Var2.B0 = y44Var;
                        y44Var.setVisibility(8);
                        y44 y44Var2 = ko9Var2.B0;
                        y44Var2.x2 = false;
                        y44Var2.setDelegate(new do9(ko9Var2));
                        int indexOfChild = ko9Var2.P.indexOfChild(ko9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = ko9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = b1f.e(-1, ko9Var2.h0(), 87);
                        e.bottomMargin = ko9Var2.U0;
                        ko9Var2.P.addView(ko9Var2.B0, indexOfChild, e);
                    }
                    int h0 = ko9Var2.h0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ko9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = b1f.e(-1, h0, 87);
                    } else {
                        layoutParams.height = h0;
                    }
                    layoutParams.bottomMargin = ko9Var2.U0;
                    ko9Var2.B0.setLayoutParams(layoutParams);
                    ko9Var2.B0.setVisibility(0);
                    ko9Var2.C0 = true;
                    ko9Var2.E0 = h0 + ko9Var2.U0;
                    pn9 S2 = ko9Var2.Q.S2();
                    if (S2 != null) {
                        am.w1(S2);
                    }
                    ko9Var2.f0();
                    ko9Var2.c0.j(n02.d, true);
                    break;
                } else {
                    ko9Var2.i0(true);
                    pn9 S22 = ko9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        am.H3(S22);
                        break;
                    }
                }
                break;
            case 7:
                uz5 uz5Var = ko9Var.y0;
                if (uz5Var != null) {
                    uz5Var.v();
                    ko9Var.y0 = null;
                }
                final uz5 K = uz5.K(ko9Var, view);
                K.h0 = true;
                wl0 T2 = ko9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, jh6.M0(2131753984, null), new qn9(ko9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, jh6.M0(2131753990, null), new qn9(ko9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, jh6.M0(2131753987, null), new qn9(ko9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, jh6.M0(2131753989, null), new qn9(ko9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = jh6.M0(2131753972, null);
                cq9 cq9Var = ko9Var.Q;
                Objects.requireNonNull(cq9Var);
                K.i(z, R.drawable.iv_details, null, M0, new i92(cq9Var, (byte) 1));
                boolean o2 = ko9Var.Q.o2();
                boolean r2 = ko9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, jh6.M0(2131753998, null), new Runnable() { // from class: zn9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                uz5 uz5Var2 = K;
                                ko9 ko9Var3 = ko9Var;
                                switch (b4) {
                                    case 0:
                                        ko9Var3.Q.u3(false);
                                        uz5Var2.v();
                                        break;
                                    default:
                                        ko9Var3.Q.u3(true);
                                        uz5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, jh6.M0(2131753983, null), new Runnable() { // from class: zn9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                uz5 uz5Var2 = K;
                                ko9 ko9Var3 = ko9Var;
                                switch (b4) {
                                    case 0:
                                        ko9Var3.Q.u3(false);
                                        uz5Var2.v();
                                        break;
                                    default:
                                        ko9Var3.Q.u3(true);
                                        uz5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                ko9Var.y0 = K;
                break;
            case 8:
                uz5 uz5Var2 = ko9Var.y0;
                if (uz5Var2 != null) {
                    uz5Var2.v();
                    ko9Var.y0 = null;
                }
                cq9 cq9Var2 = ko9Var.Q;
                kt9 kt9Var = cq9Var2.r4;
                if (kt9Var == null && (U2 = cq9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = ko9Var.Q.findFocus();
                    if ((findFocus instanceof pn9) && (q = U2.q((pn9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        ko9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        kt9Var = U2;
                    }
                }
                if (kt9Var != null && kt9Var.getModel() != null && !kt9Var.I.isEmpty()) {
                    ko9Var.Q.O4(kt9Var);
                    break;
                } else {
                    ko9Var.Q.U1(xt9.t(2, 2));
                    break;
                }
                break;
            case 9:
                uz5 uz5Var3 = ko9Var.y0;
                if (uz5Var3 != null) {
                    uz5Var3.v();
                    ko9Var.y0 = null;
                }
                wl0 T22 = ko9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                q92.o0(ko9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new yn9(ko9Var, pageblockmath, (byte) 0), ko9Var.getResourceProvider());
                break;
            case 10:
                ko9Var.w0();
                dc7 dc7Var = ko9Var.P0;
                if (dc7Var != null) {
                    dc7Var.f(true);
                    ko9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                ko9Var.Q.k4 = null;
                ko9Var.r0(90, 0);
                break;
            case 12:
                ko9Var.Q.a5();
                ko9Var.E0();
                break;
            case 13:
                ko9Var.Q.g4(view);
                break;
            case 14:
                ko9Var.Q.h4();
                break;
            case 15:
                ko9Var.Q.e4();
                break;
            default:
                ko9Var.Q.i4();
                break;
        }
    }
}
