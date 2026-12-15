// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp9 b;

    public /* synthetic */ dp9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        wu9 U2;
        zu9 q;
        byte b = this.a;
        final byte b2 = 0;
        TL_iv.pageTableCell pagetablecell = null;
        r5 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final byte b3 = 1;
        final wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                wp9Var.p0();
                break;
            case 1:
                wp9Var.w0();
                break;
            case 2:
                if (!wp9Var.Q.I2()) {
                    wp9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                aq9 aq9Var = wp9Var.Q.S3;
                if (aq9Var != null) {
                    aq9Var.k();
                    break;
                }
                break;
            case 4:
                aq9 aq9Var2 = wp9Var.Q.S3;
                if (aq9Var2 != null) {
                    aq9Var2.i();
                    break;
                }
                break;
            case 5:
                wp9Var.m0();
                break;
            case 6:
                wp9 wp9Var2 = this.b;
                if (!wp9Var2.C0) {
                    if (wp9Var2.B0 == null) {
                        p54 p54Var = new p54(wp9Var2, true, false, false, wp9Var2.getParentActivity(), true, null, wp9Var2.P, true, wp9Var2.getResourceProvider(), false, false);
                        wp9Var2.B0 = p54Var;
                        p54Var.setVisibility(8);
                        p54 p54Var2 = wp9Var2.B0;
                        p54Var2.x2 = false;
                        p54Var2.setDelegate(new pp9(wp9Var2));
                        int indexOfChild = wp9Var2.P.indexOfChild(wp9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = wp9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = l3f.e(-1, wp9Var2.h0(), 87);
                        e.bottomMargin = wp9Var2.U0;
                        wp9Var2.P.addView(wp9Var2.B0, indexOfChild, e);
                    }
                    int h0 = wp9Var2.h0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wp9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = l3f.e(-1, h0, 87);
                    } else {
                        layoutParams.height = h0;
                    }
                    layoutParams.bottomMargin = wp9Var2.U0;
                    wp9Var2.B0.setLayoutParams(layoutParams);
                    wp9Var2.B0.setVisibility(0);
                    wp9Var2.C0 = true;
                    wp9Var2.E0 = h0 + wp9Var2.U0;
                    bp9 S2 = wp9Var2.Q.S2();
                    if (S2 != null) {
                        bm.w1(S2);
                    }
                    wp9Var2.f0();
                    wp9Var2.c0.j(n02.d, true);
                    break;
                } else {
                    wp9Var2.i0(true);
                    bp9 S22 = wp9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        bm.H3(S22);
                        break;
                    }
                }
                break;
            case 7:
                v06 v06Var = wp9Var.y0;
                if (v06Var != null) {
                    v06Var.v();
                    wp9Var.y0 = null;
                }
                final v06 K = v06.K(wp9Var, view);
                K.h0 = true;
                wl0 T2 = wp9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, ki6.M0(2131753984, null), new cp9(wp9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, ki6.M0(2131753990, null), new cp9(wp9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, ki6.M0(2131753987, null), new cp9(wp9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, ki6.M0(2131753989, null), new cp9(wp9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = ki6.M0(2131753972, null);
                mr9 mr9Var = wp9Var.Q;
                Objects.requireNonNull(mr9Var);
                K.i(z, R.drawable.iv_details, null, M0, new i92(mr9Var, (byte) 1));
                boolean o2 = wp9Var.Q.o2();
                boolean r2 = wp9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, ki6.M0(2131753998, null), new Runnable() { // from class: lp9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                v06 v06Var2 = K;
                                wp9 wp9Var3 = wp9Var;
                                switch (b4) {
                                    case 0:
                                        wp9Var3.Q.u3(false);
                                        v06Var2.v();
                                        break;
                                    default:
                                        wp9Var3.Q.u3(true);
                                        v06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, ki6.M0(2131753983, null), new Runnable() { // from class: lp9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                v06 v06Var2 = K;
                                wp9 wp9Var3 = wp9Var;
                                switch (b4) {
                                    case 0:
                                        wp9Var3.Q.u3(false);
                                        v06Var2.v();
                                        break;
                                    default:
                                        wp9Var3.Q.u3(true);
                                        v06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                wp9Var.y0 = K;
                break;
            case 8:
                v06 v06Var2 = wp9Var.y0;
                if (v06Var2 != null) {
                    v06Var2.v();
                    wp9Var.y0 = null;
                }
                mr9 mr9Var2 = wp9Var.Q;
                wu9 wu9Var = mr9Var2.r4;
                if (wu9Var == null && (U2 = mr9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = wp9Var.Q.findFocus();
                    if ((findFocus instanceof bp9) && (q = U2.q((bp9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        wp9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        wu9Var = U2;
                    }
                }
                if (wu9Var != null && wu9Var.getModel() != null && !wu9Var.I.isEmpty()) {
                    wp9Var.Q.O4(wu9Var);
                    break;
                } else {
                    wp9Var.Q.U1(jv9.t(2, 2));
                    break;
                }
                break;
            case 9:
                v06 v06Var3 = wp9Var.y0;
                if (v06Var3 != null) {
                    v06Var3.v();
                    wp9Var.y0 = null;
                }
                wl0 T22 = wp9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                q92.p0(wp9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new wo9(wp9Var, pageblockmath, (byte) 1), wp9Var.getResourceProvider());
                break;
            case 10:
                wp9Var.w0();
                ed7 ed7Var = wp9Var.P0;
                if (ed7Var != null) {
                    ed7Var.f(true);
                    wp9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                wp9Var.Q.k4 = null;
                wp9Var.r0(90, 0);
                break;
            case 12:
                wp9Var.Q.a5();
                wp9Var.E0();
                break;
            case 13:
                wp9Var.Q.g4(view);
                break;
            case 14:
                wp9Var.Q.h4();
                break;
            case 15:
                wp9Var.Q.e4();
                break;
            default:
                wp9Var.Q.i4();
                break;
        }
    }
}
