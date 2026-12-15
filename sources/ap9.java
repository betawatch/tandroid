// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ap9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp9 b;

    public /* synthetic */ ap9(tp9 tp9Var, byte b) {
        this.a = b;
        this.b = tp9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        su9 U2;
        vu9 q;
        byte b = this.a;
        final byte b2 = 0;
        TL_iv.pageTableCell pagetablecell = null;
        r5 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final byte b3 = 1;
        final tp9 tp9Var = this.b;
        switch (b) {
            case 0:
                tp9Var.p0();
                break;
            case 1:
                tp9Var.w0();
                break;
            case 2:
                if (!tp9Var.Q.I2()) {
                    tp9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                xp9 xp9Var = tp9Var.Q.S3;
                if (xp9Var != null) {
                    xp9Var.k();
                    break;
                }
                break;
            case 4:
                xp9 xp9Var2 = tp9Var.Q.S3;
                if (xp9Var2 != null) {
                    xp9Var2.i();
                    break;
                }
                break;
            case 5:
                tp9Var.m0();
                break;
            case 6:
                tp9 tp9Var2 = this.b;
                if (!tp9Var2.C0) {
                    if (tp9Var2.B0 == null) {
                        o54 o54Var = new o54(tp9Var2, true, false, false, tp9Var2.getParentActivity(), true, null, tp9Var2.P, true, tp9Var2.getResourceProvider(), false, false);
                        tp9Var2.B0 = o54Var;
                        o54Var.setVisibility(8);
                        o54 o54Var2 = tp9Var2.B0;
                        o54Var2.x2 = false;
                        o54Var2.setDelegate(new mp9(tp9Var2));
                        int indexOfChild = tp9Var2.P.indexOfChild(tp9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = tp9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = h3f.e(-1, tp9Var2.h0(), 87);
                        e.bottomMargin = tp9Var2.U0;
                        tp9Var2.P.addView(tp9Var2.B0, indexOfChild, e);
                    }
                    int h0 = tp9Var2.h0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tp9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = h3f.e(-1, h0, 87);
                    } else {
                        layoutParams.height = h0;
                    }
                    layoutParams.bottomMargin = tp9Var2.U0;
                    tp9Var2.B0.setLayoutParams(layoutParams);
                    tp9Var2.B0.setVisibility(0);
                    tp9Var2.C0 = true;
                    tp9Var2.E0 = h0 + tp9Var2.U0;
                    yo9 S2 = tp9Var2.Q.S2();
                    if (S2 != null) {
                        bm.w1(S2);
                    }
                    tp9Var2.f0();
                    tp9Var2.c0.j(n02.d, true);
                    break;
                } else {
                    tp9Var2.i0(true);
                    yo9 S22 = tp9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        bm.H3(S22);
                        break;
                    }
                }
                break;
            case 7:
                s06 s06Var = tp9Var.y0;
                if (s06Var != null) {
                    s06Var.v();
                    tp9Var.y0 = null;
                }
                final s06 K = s06.K(tp9Var, view);
                K.h0 = true;
                wl0 T2 = tp9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, hi6.M0(2131753984, null), new zo9(tp9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, hi6.M0(2131753990, null), new zo9(tp9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, hi6.M0(2131753987, null), new zo9(tp9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, hi6.M0(2131753989, null), new zo9(tp9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = hi6.M0(2131753972, null);
                jr9 jr9Var = tp9Var.Q;
                Objects.requireNonNull(jr9Var);
                K.i(z, R.drawable.iv_details, null, M0, new i92(jr9Var, (byte) 1));
                boolean o2 = tp9Var.Q.o2();
                boolean r2 = tp9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, hi6.M0(2131753998, null), new Runnable() { // from class: ip9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                s06 s06Var2 = K;
                                tp9 tp9Var3 = tp9Var;
                                switch (b4) {
                                    case 0:
                                        tp9Var3.Q.u3(false);
                                        s06Var2.v();
                                        break;
                                    default:
                                        tp9Var3.Q.u3(true);
                                        s06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, hi6.M0(2131753983, null), new Runnable() { // from class: ip9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                s06 s06Var2 = K;
                                tp9 tp9Var3 = tp9Var;
                                switch (b4) {
                                    case 0:
                                        tp9Var3.Q.u3(false);
                                        s06Var2.v();
                                        break;
                                    default:
                                        tp9Var3.Q.u3(true);
                                        s06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                tp9Var.y0 = K;
                break;
            case 8:
                s06 s06Var2 = tp9Var.y0;
                if (s06Var2 != null) {
                    s06Var2.v();
                    tp9Var.y0 = null;
                }
                jr9 jr9Var2 = tp9Var.Q;
                su9 su9Var = jr9Var2.r4;
                if (su9Var == null && (U2 = jr9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = tp9Var.Q.findFocus();
                    if ((findFocus instanceof yo9) && (q = U2.q((yo9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        tp9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        su9Var = U2;
                    }
                }
                if (su9Var != null && su9Var.getModel() != null && !su9Var.I.isEmpty()) {
                    tp9Var.Q.O4(su9Var);
                    break;
                } else {
                    tp9Var.Q.U1(fv9.t(2, 2));
                    break;
                }
                break;
            case 9:
                s06 s06Var3 = tp9Var.y0;
                if (s06Var3 != null) {
                    s06Var3.v();
                    tp9Var.y0 = null;
                }
                wl0 T22 = tp9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                q92.p0(tp9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new to9(tp9Var, pageblockmath, (byte) 1), tp9Var.getResourceProvider());
                break;
            case 10:
                tp9Var.w0();
                bd7 bd7Var = tp9Var.P0;
                if (bd7Var != null) {
                    bd7Var.f(true);
                    tp9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                tp9Var.Q.k4 = null;
                tp9Var.r0(90, 0);
                break;
            case 12:
                tp9Var.Q.a5();
                tp9Var.E0();
                break;
            case 13:
                tp9Var.Q.g4(view);
                break;
            case 14:
                tp9Var.Q.h4();
                break;
            case 15:
                tp9Var.Q.e4();
                break;
            default:
                tp9Var.Q.i4();
                break;
        }
    }
}
