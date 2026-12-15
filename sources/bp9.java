// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bp9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up9 b;

    public /* synthetic */ bp9(up9 up9Var, byte b) {
        this.a = b;
        this.b = up9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tu9 U2;
        wu9 q;
        byte b = this.a;
        final byte b2 = 0;
        TL_iv.pageTableCell pagetablecell = null;
        r5 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final byte b3 = 1;
        final up9 up9Var = this.b;
        switch (b) {
            case 0:
                up9Var.p0();
                break;
            case 1:
                up9Var.w0();
                break;
            case 2:
                if (!up9Var.Q.I2()) {
                    up9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                yp9 yp9Var = up9Var.Q.S3;
                if (yp9Var != null) {
                    yp9Var.k();
                    break;
                }
                break;
            case 4:
                yp9 yp9Var2 = up9Var.Q.S3;
                if (yp9Var2 != null) {
                    yp9Var2.i();
                    break;
                }
                break;
            case 5:
                up9Var.m0();
                break;
            case 6:
                up9 up9Var2 = this.b;
                if (!up9Var2.C0) {
                    if (up9Var2.B0 == null) {
                        p54 p54Var = new p54(up9Var2, true, false, false, up9Var2.getParentActivity(), true, null, up9Var2.P, true, up9Var2.getResourceProvider(), false, false);
                        up9Var2.B0 = p54Var;
                        p54Var.setVisibility(8);
                        p54 p54Var2 = up9Var2.B0;
                        p54Var2.x2 = false;
                        p54Var2.setDelegate(new np9(up9Var2));
                        int indexOfChild = up9Var2.P.indexOfChild(up9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = up9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = j3f.e(-1, up9Var2.h0(), 87);
                        e.bottomMargin = up9Var2.U0;
                        up9Var2.P.addView(up9Var2.B0, indexOfChild, e);
                    }
                    int h0 = up9Var2.h0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) up9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = j3f.e(-1, h0, 87);
                    } else {
                        layoutParams.height = h0;
                    }
                    layoutParams.bottomMargin = up9Var2.U0;
                    up9Var2.B0.setLayoutParams(layoutParams);
                    up9Var2.B0.setVisibility(0);
                    up9Var2.C0 = true;
                    up9Var2.E0 = h0 + up9Var2.U0;
                    zo9 S2 = up9Var2.Q.S2();
                    if (S2 != null) {
                        bm.w1(S2);
                    }
                    up9Var2.f0();
                    up9Var2.c0.j(n02.d, true);
                    break;
                } else {
                    up9Var2.i0(true);
                    zo9 S22 = up9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        bm.H3(S22);
                        break;
                    }
                }
                break;
            case 7:
                t06 t06Var = up9Var.y0;
                if (t06Var != null) {
                    t06Var.v();
                    up9Var.y0 = null;
                }
                final t06 K = t06.K(up9Var, view);
                K.h0 = true;
                wl0 T2 = up9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, ii6.M0(2131753984, null), new ap9(up9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, ii6.M0(2131753990, null), new ap9(up9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, ii6.M0(2131753987, null), new ap9(up9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, ii6.M0(2131753989, null), new ap9(up9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = ii6.M0(2131753972, null);
                kr9 kr9Var = up9Var.Q;
                Objects.requireNonNull(kr9Var);
                K.i(z, R.drawable.iv_details, null, M0, new i92(kr9Var, (byte) 1));
                boolean o2 = up9Var.Q.o2();
                boolean r2 = up9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, ii6.M0(2131753998, null), new Runnable() { // from class: jp9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                t06 t06Var2 = K;
                                up9 up9Var3 = up9Var;
                                switch (b4) {
                                    case 0:
                                        up9Var3.Q.u3(false);
                                        t06Var2.v();
                                        break;
                                    default:
                                        up9Var3.Q.u3(true);
                                        t06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, ii6.M0(2131753983, null), new Runnable() { // from class: jp9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                t06 t06Var2 = K;
                                up9 up9Var3 = up9Var;
                                switch (b4) {
                                    case 0:
                                        up9Var3.Q.u3(false);
                                        t06Var2.v();
                                        break;
                                    default:
                                        up9Var3.Q.u3(true);
                                        t06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                up9Var.y0 = K;
                break;
            case 8:
                t06 t06Var2 = up9Var.y0;
                if (t06Var2 != null) {
                    t06Var2.v();
                    up9Var.y0 = null;
                }
                kr9 kr9Var2 = up9Var.Q;
                tu9 tu9Var = kr9Var2.r4;
                if (tu9Var == null && (U2 = kr9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = up9Var.Q.findFocus();
                    if ((findFocus instanceof zo9) && (q = U2.q((zo9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        up9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        tu9Var = U2;
                    }
                }
                if (tu9Var != null && tu9Var.getModel() != null && !tu9Var.I.isEmpty()) {
                    up9Var.Q.O4(tu9Var);
                    break;
                } else {
                    up9Var.Q.U1(gv9.t(2, 2));
                    break;
                }
                break;
            case 9:
                t06 t06Var3 = up9Var.y0;
                if (t06Var3 != null) {
                    t06Var3.v();
                    up9Var.y0 = null;
                }
                wl0 T22 = up9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                q92.p0(up9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new uo9(up9Var, pageblockmath, (byte) 1), up9Var.getResourceProvider());
                break;
            case 10:
                up9Var.w0();
                cd7 cd7Var = up9Var.P0;
                if (cd7Var != null) {
                    cd7Var.f(true);
                    up9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                up9Var.Q.k4 = null;
                up9Var.r0(90, 0);
                break;
            case 12:
                up9Var.Q.a5();
                up9Var.E0();
                break;
            case 13:
                up9Var.Q.g4(view);
                break;
            case 14:
                up9Var.Q.h4();
                break;
            case 15:
                up9Var.Q.e4();
                break;
            default:
                up9Var.Q.i4();
                break;
        }
    }
}
