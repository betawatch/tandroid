// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ly9 extends e implements f38 {
    public yj9 A0;
    public g76 B0;
    public qo3 C0;
    public oic D0;
    public p94 E0;
    public boolean F0;
    public boolean G0;
    public RectF H;
    public int H0;
    public boolean I;
    public int I0;
    public final int[] J;
    public int J0;
    public int[] K;
    public boolean K0;
    public int[] L;
    public wx9 L0;
    public float M;
    public int M0;
    public yx1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public xx9 R0;
    public ey9 S;
    public fk7 S0;
    public b0a T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public px9 V0;
    public FrameLayout W;
    public int W0;
    public ImageView X;
    public int X0;
    public LinearLayout Y;
    public int Y0;
    public ImageView Z;
    public boolean Z0;
    public final Editable a;
    public ImageView a0;
    public int a1;
    public final TL_iv.RichMessage b;
    public FrameLayout b0;
    public int b1;
    public int c;
    public FrameLayout c0;
    public int c1;
    public int d;
    public FrameLayout d0;
    public boolean d1;
    public boolean e;
    public LinearLayout e0;
    public final String f;
    public o22 f0;
    public ImageView g0;
    public CharSequence h;
    public oh4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public z8c l0;
    public LinearLayout m0;
    public CharSequence n;
    public fy9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public fi7 r;
    public LinearLayout r0;
    public ee2 s;
    public LinearLayout s0;
    public gy9 t0;
    public gy9 u0;
    public gy9 v0;
    public lu1 w;
    public gy9 w0;
    public final Rect x;
    public gy9 x0;
    public io0 y;
    public gy9 y0;
    public FrameLayout z0;

    public ly9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new sx9(this, (byte) 0);
        this.a = editable;
    }

    public static String k0(int i) {
        if (i == 1) {
            return xo6.M0(2131754849, null);
        }
        if (i == 2) {
            return xo6.M0(2131754855, null);
        }
        if (i == 4) {
            return xo6.M0(2131754850, null);
        }
        if (i == 7) {
            return xo6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return xo6.M0(2131754864, null);
    }

    public static String m0(int i) {
        if (i == 1) {
            return xo6.M0(2131753626, null);
        }
        if (i == 2) {
            return xo6.M0(2131748726, null);
        }
        if (i == 16) {
            return xo6.M0(2131743335, null);
        }
        if (i == 8) {
            return xo6.M0(2131743883, null);
        }
        if (i == 256) {
            return xo6.M0(2131744712, null);
        }
        if (i == 4) {
            return xo6.M0(2131747981, null);
        }
        if (i == 65536) {
            return xo6.M0(2131748942, null);
        }
        if (i == 16384) {
            return xo6.M0(2131743871, null);
        }
        if (i == 32768) {
            return xo6.M0(2131743773, null);
        }
        return null;
    }

    public static void z0(h8c h8cVar, Context context, Runnable runnable, Runnable runnable2) {
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout j = dg9.j(context, 1);
        h.Q = j;
        ImageView l = rl4.l(context, R.drawable.large_article);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = cn.M(80.0f);
        int i = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        l.setBackground(I);
        n9c.j(l, I, M2, null, h8cVar);
        j.addView(l, mgf.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        TextView l2 = dg9.l(j, textView, mgf.t(-1, -2, 49, 25, 16, 25, 0), context);
        l2.setText(cn.W2(xo6.M0(2131753995, null)));
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        n9c.X(l2, i2, h8cVar);
        j.addView(l2, mgf.t(-1, -2, 49, 25, 11, 25, 0));
        f81 g = xyb.g(24, h8cVar, context, true);
        g.setText(xo6.M0(2131753996, null));
        j.addView(g, mgf.t(-1, 48, 49, 14, 31, 14, 0));
        f81 g2 = xyb.g(24, h8cVar, context, false);
        g2.setText(xo6.M0(2131753997, null));
        j.addView(g2, mgf.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        g.setOnClickListener(new tx9(h, runnable2, (byte) 0));
        g2.setOnClickListener(new tx9(h, runnable, (byte) 1));
    }

    public final boolean A0() {
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.u2()) {
            return false;
        }
        TL_iv.RichMessage m2 = this.Q ? null : this.T.m2();
        if (m2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        lu1 lu1Var = this.N.e0;
        if (m2 != null && !this.Q) {
            b0a b0aVar = this.T;
            if (b0aVar.o3() && !g1a.d(b0aVar.w3, b0aVar.x3) && lu1Var != null) {
                SpannableStringBuilder g = g1a.g(this.T.w3);
                yx1 yx1Var = lu1Var.H3;
                if (lu1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                u24.m(spannableStringBuilder, lu1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                co[] coVarArr = (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class);
                if (coVarArr != null) {
                    for (co coVar : coVarArr) {
                        coVar.applyFontMetrics(lu1Var.I0.getPaint().getFontMetricsInt(), rn.f());
                    }
                }
                lj9.c(spannableStringBuilder);
                if (yx1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    x57.e0(lu1Var.U).V1(yx1Var.a(), yx1Var.T5(yx1Var.J5), charSequenceArr[0], x57.e0(lu1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                lu1Var.setRichDraftPreview(null);
                if (lu1Var.I0.getText() != null) {
                    lu1Var.I0.getText().clear();
                }
                lu1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        x57 mediaDataController = getMediaDataController();
        long a = this.N.a();
        yx1 yx1Var2 = this.N;
        mediaDataController.V1(a, yx1Var2.T5(yx1Var2.J5), "", null, null, null, null, 0L, false, false, m2);
        TL_iv.RichMessage richMessage = m2;
        if (lu1Var == null) {
            return true;
        }
        lu1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final px9 B0() {
        px9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            px9 px9Var = this.V0;
            return px9Var != null ? px9Var : this.T.T2();
        }
        this.V0 = focusedEditTextOrNull;
        this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int C0(px9 px9Var) {
        return (px9Var != this.V0 || this.T.getFocusedEditTextOrNull() == px9Var) ? Math.max(0, px9Var.getSelectionEnd()) : Math.min(this.W0, px9Var.length());
    }

    public final void D0() {
        byte b = 0;
        if (!q0()) {
            if (p0()) {
                el.I(getParentActivity(), this.N.a(), new zp8(this, (byte) 12), getResourceProvider());
                return;
            } else {
                E0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        b0a b0aVar = this.T;
        Objects.requireNonNull(b0aVar);
        z0(getResourceProvider(), parentActivity, new ib2(b0aVar, b), new sx9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [xx9] */
    public final void E0(final int i, final int i2, final boolean z) {
        lu1 lu1Var;
        a22 a22Var;
        if (q0()) {
            Activity parentActivity = getParentActivity();
            b0a b0aVar = this.T;
            Objects.requireNonNull(b0aVar);
            z0(getResourceProvider(), parentActivity, new ib2(b0aVar, (byte) 0), new sx9(this, (byte) 4));
            return;
        }
        if (this.N == null || !this.T.o3() || this.T.q3()) {
            return;
        }
        if (!this.T.Q3()) {
            O0();
            return;
        }
        if (!pq7.v1(this.currentAccount).I4()) {
            lu1 lu1Var2 = this.N.e0;
            if (lu1Var2 != null) {
                this.Q = true;
                Runnable runnable = this.O;
                if (runnable != null) {
                    runnable.run();
                }
                lu1Var2.J1(g1a.g(this.T.w3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.Q = true;
        final ArrayList d3 = this.T.d3();
        if (d3.isEmpty()) {
            return;
        }
        final ArrayList F2 = this.T.F2();
        final ArrayList C2 = this.T.C2();
        final ArrayList a = f1a.a(this.currentAccount, d3);
        final long a2 = this.N.a();
        yx1 yx1Var = this.N;
        final fi7 fi7Var = yx1Var.J5;
        final fi7 fi7Var2 = yx1Var.q4;
        final nx1 nx1Var = yx1Var.H5;
        final long q7 = yx1Var.q7();
        final pna e7 = this.N.e7();
        final fi7 fi7Var3 = this.r;
        ?? r0 = new Runnable() { // from class: xx9
            @Override // java.lang.Runnable
            public final void run() {
                ly9.this.t0(fi7Var3, d3, F2, C2, a, a2, fi7Var, fi7Var2, nx1Var, z, i, i2, e7, q7);
            }
        };
        Runnable runnable2 = this.O;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (fi7Var3 == null && (lu1Var = this.N.e0) != null && (a22Var = lu1Var.R3) != null) {
            a22Var.p(null, z, i, i2, 0L);
        }
        if (i == 0 || fi7Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.R0 = r0;
            finishFragment();
        }
    }

    public final void F0(boolean z) {
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gy9 gy9Var = (gy9) obj;
            if (((Integer) gy9Var.getTag()).intValue() == 1) {
                gy9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        gy9 gy9Var = this.u0;
        if (gy9Var != null) {
            gy9Var.setEnabled(z);
        }
        gy9 gy9Var2 = this.v0;
        if (gy9Var2 != null) {
            gy9Var2.setEnabled(z2);
        }
        gy9 gy9Var3 = this.w0;
        if (gy9Var3 != null) {
            gy9Var3.setEnabled(z);
        }
        gy9 gy9Var4 = this.x0;
        if (gy9Var4 != null) {
            gy9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        if (this.N0 == z && z2) {
            return;
        }
        this.N0 = z;
        float f = z ? 1.15f : 1.0f;
        yj9 yj9Var = this.A0;
        if (z2) {
            yj9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(m93.h).start();
        } else {
            yj9Var.animate().cancel();
            this.A0.setScaleX(f);
            this.A0.setScaleY(f);
        }
        n9c.s(this.A0, z ? l8c.k7 : l8c.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        vj9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.e0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public final void I0() {
        this.s.getLocationInWindow(this.J);
        if (this.H == null) {
            this.H = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.H = rectF;
        rectF.offset(r1[0], r1[1]);
        int[] iArr = this.K;
        if (iArr == null) {
            iArr = new int[2];
            this.K = iArr;
        }
        this.w.getLocationInWindow(iArr);
        int[] iArr2 = this.L;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.L = iArr2;
        }
        iArr2[0] = this.T.getPaddingLeft();
        this.L[1] = this.T.getPaddingTop();
        this.L[0] = (int) (r0[0] - (this.w.I0.getX() - cn.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        nn0 U2;
        int i;
        int size;
        int i2;
        m6c textSelectionHelper = this.T.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            U2 = this.T.U2();
        } else {
            int i3 = textSelectionHelper.p0;
            U2 = i3 == textSelectionHelper.s0 ? this.T.I4(i3) : null;
        }
        if (this.T.V2() == null) {
            if (U2 != null) {
                if (!U2.a() && !U2.b() && !U2.c()) {
                    TL_iv.PageBlock pageBlock = U2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockDivider) {
                                i = 8;
                            } else if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
                                i = 1;
                            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow)) {
                                i = 3;
                            } else if ((pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                                i = 5;
                            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                                i = 6;
                            } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i = 7;
                            }
                            ArrayList arrayList = this.j0;
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                gy9 gy9Var = (gy9) obj;
                                int intValue = ((Integer) gy9Var.getTag()).intValue();
                                gy9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    gy9Var.setEnabled(true);
                                    if (U2 == null) {
                                        gy9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = U2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            gy9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            gy9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            gy9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            gy9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            gy9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            gy9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            gy9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            gy9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            gy9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            gy9Var.e(R.drawable.iv_footer);
                                        } else {
                                            gy9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (U2.a()) {
                                            gy9Var.e(R.drawable.iv_todo);
                                        } else if (U2.c()) {
                                            gy9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            gy9Var.a();
                                        }
                                    } else if (i == 8) {
                                        gy9Var.e(R.drawable.iv_details);
                                    } else {
                                        gy9Var.a();
                                    }
                                } else {
                                    gy9Var.setEnabled(i != 4);
                                    gy9Var.a();
                                }
                            }
                        }
                    }
                }
                i = 2;
                ArrayList arrayList2 = this.j0;
                size = arrayList2.size();
                i2 = 0;
                while (i2 < size) {
                }
            }
            i = 0;
            ArrayList arrayList22 = this.j0;
            size = arrayList22.size();
            i2 = 0;
            while (i2 < size) {
            }
        }
        i = 4;
        ArrayList arrayList222 = this.j0;
        size = arrayList222.size();
        i2 = 0;
        while (i2 < size) {
        }
    }

    public final void K0(int i, boolean z) {
        if (this.O0 == i) {
            return;
        }
        this.O0 = i;
        LinearLayout linearLayout = this.e0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.e0.animate().alpha(this.O0 == 0 ? 1.0f : 0.0f).scaleX(this.O0 == 0 ? 1.0f : 0.8f).scaleY(this.O0 == 0 ? 1.0f : 0.8f).translationY(this.O0 == 0 ? 0.0f : cn.M(30.0f)).setDuration(420L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).withEndAction(new sx9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            this.l0.animate().alpha(this.O0 == 1 ? 1.0f : 0.0f).scaleX(this.O0 == 1 ? 1.0f : 0.8f).scaleY(this.O0 == 1 ? 1.0f : 0.8f).translationY(this.O0 == 1 ? 0.0f : cn.M(30.0f)).setDuration(420L).setInterpolator(m93Var).withEndAction(new sx9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            this.z0.animate().alpha(this.O0 == 2 ? 1.0f : 0.0f).scaleX(this.O0 == 2 ? 1.0f : 0.8f).scaleY(this.O0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(m93Var).withEndAction(new sx9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.e0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.e0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.e0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.e0.setTranslationY(i == 0 ? 0.0f : cn.M(30.0f));
        this.l0.setVisibility(i == 1 ? 0 : 8);
        this.l0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.l0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.l0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.l0.setTranslationY(i == 1 ? 0.0f : cn.M(30.0f));
        this.z0.setVisibility(i != 2 ? 8 : 0);
        this.z0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.z0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.z0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void L0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        m6c textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        gy9 gy9Var = this.y0;
        boolean z3 = false;
        if (gy9Var != null) {
            b0a b0aVar = this.T;
            int[] L4 = b0aVar.L4();
            gy9Var.setSelected(L4 != null && b0aVar.L3(L4[0], L4[1]));
        }
        boolean P3 = this.T.P3();
        b0a b0aVar2 = this.T;
        if (P3) {
            m6c textSelectionHelper2 = b0aVar2.getTextSelectionHelper();
            int i = textSelectionHelper2.p0;
            int i2 = textSelectionHelper2.q0;
            int i3 = textSelectionHelper2.t0;
            int i4 = textSelectionHelper2.r0;
            int i5 = textSelectionHelper2.u0;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                gy9 gy9Var2 = (gy9) obj;
                gy9Var2.setSelected(this.T.O3(((Integer) gy9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            px9 Y4 = z4 ? this.T.Y4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = Y4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), Y4.length()));
            gy9 gy9Var3 = this.u0;
            if (gy9Var3 != null) {
                gy9Var3.setSelected(Y4 != null && max3 < max4 && y3a.h(Y4.getText(), max3, max4));
            }
            gy9 gy9Var4 = this.w0;
            if (gy9Var4 != null) {
                if (Y4 != null && max3 < max4 && y3a.g(Y4.getText(), max3, max4)) {
                    z3 = true;
                }
                gy9Var4.setSelected(z3);
            }
            F0(true);
            G0(z4, this.T.o2());
            return;
        }
        if (b0aVar2.A3()) {
            m6c textSelectionHelper3 = this.T.getTextSelectionHelper();
            px9 w2 = this.T.w2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (w2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), w2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), w2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                gy9 gy9Var5 = (gy9) obj2;
                gy9Var5.setSelected((w2 == null || max >= max2 || (w2.c(max, max2) & ((Integer) gy9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            gy9 gy9Var6 = this.u0;
            if (gy9Var6 != null) {
                gy9Var6.setSelected(w2 != null && max < max2 && y3a.h(w2.getText(), max, max2));
            }
            gy9 gy9Var7 = this.w0;
            if (gy9Var7 != null) {
                if (w2 != null && max < max2 && y3a.g(w2.getText(), max, max2)) {
                    z3 = true;
                }
                gy9Var7.setSelected(z3);
            }
            F0(true);
            G0(true, this.T.o2());
            return;
        }
        int i10 = textSelectionHelper.p0;
        int i11 = textSelectionHelper.s0;
        int i12 = textSelectionHelper.r0;
        int i13 = textSelectionHelper.u0;
        boolean z5 = i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.T.A4.size();
        int size3 = arrayList.size();
        int i14 = 0;
        while (i14 < size3) {
            int i15 = i14 + 1;
            gy9 gy9Var8 = (gy9) arrayList.get(i14);
            gy9Var8.setSelected(z5 && this.T.N3(((Integer) gy9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        F0(!this.T.M3());
        gy9 gy9Var9 = this.u0;
        if (gy9Var9 != null) {
            if (z5) {
                Editable R4 = this.T.R4(i10, i12, i11, i13);
                if (R4 == null ? false : y3a.h(R4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    gy9Var9.setSelected(z2);
                }
            }
            z2 = false;
            gy9Var9.setSelected(z2);
        }
        gy9 gy9Var10 = this.w0;
        if (gy9Var10 != null) {
            if (z5) {
                Editable R42 = this.T.R4(i10, i12, i11, i13);
                if (R42 == null ? false : y3a.g(R42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    gy9Var10.setSelected(z);
                }
            }
            z = false;
            gy9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        G0(z3, this.T.o2());
    }

    public final void M0() {
        boolean u2 = this.T.u2();
        py9 py9Var = this.T.U3;
        boolean z = (py9Var == null || py9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.Z;
        if (imageView != null) {
            imageView.setEnabled(u2);
            this.Z.setAlpha(u2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.a0.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void N0() {
        int i = 0;
        boolean z = (pq7.v1(this.currentAccount).I4() || hwc.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gy9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        if (this.C0 == null) {
            return;
        }
        boolean Q3 = this.T.Q3();
        this.C0.setEnabled(Q3);
        j19.t(this.C0.animate(), Q3 ? 1.0f : 0.5f, 150L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new ey9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
        this.J0 = pq7.e1().getInt("kbd_height_land3", cn.M(200.0f));
        wx9 wx9Var = new wx9();
        this.L0 = wx9Var;
        this.S.r.add(wx9Var);
        b0a b0aVar = new b0a(context, this.currentAccount, getResourceProvider(), new eg9(this, (byte) 6));
        this.T = b0aVar;
        b0aVar.setFileRefParentObject(this.r);
        this.S.addView(this.T, mgf.e(-1, -1, j38.D1));
        this.S.addView(this.T.getOverlayView(), mgf.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            b0a b0aVar2 = this.T;
            ArrayList arrayList2 = b0aVar2.w3;
            b0aVar2.v3 = richMessage;
            b0a.a3(arrayList2, richMessage.blocks, b0aVar2.x3);
            b0aVar2.a4();
            for (int i = 0; i < arrayList2.size(); i++) {
                b0aVar2.E4((nn0) arrayList2.get(i));
            }
            b0aVar2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                b0a b0aVar3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = b0aVar3.x3;
                ArrayList arrayList3 = b0aVar3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    b0a.a3(arrayList3, g1a.b(charSequence), hashMap);
                }
                arrayList3.addAll(b0aVar3.F4(i0a.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    b0a.a3(arrayList3, g1a.b(charSequence2), hashMap);
                }
                b0aVar3.a4();
                b0aVar3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        py9 py9Var = this.T.U3;
        if (py9Var != null) {
            py9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = l8c.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), l8c.q1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, mgf.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{l8c.q1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, mgf.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, mgf.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = l8c.c6;
        imageView3.setBackground(new ky9(l8c.X(themedColor, l8c.s(themedColor2, getThemedColor(i3)), cn.M(22.0f), cn.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = l8c.A6;
        h8c resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView4, i4, resourceProvider, mode);
        anf.a(this.X);
        this.X.setContentDescription(xo6.M0(2131754874, null));
        this.X.setOnClickListener(new rx9(this, (byte) 2));
        this.W.addView(this.X, mgf.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, mgf.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.Z.setScaleType(scaleType);
        n9c.R(this.Z, l8c.d0(getThemedColor(i3), 1, -1), null, n9c.M(i3), getResourceProvider());
        n9c.s(this.Z, i4, getResourceProvider(), mode);
        anf.a(this.Z);
        this.Z.setContentDescription(xo6.M0(2131743333, null));
        this.Z.setOnClickListener(new rx9(this, (byte) 3));
        this.Y.addView(this.Z, mgf.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.a0.setScaleType(scaleType);
        n9c.R(this.a0, l8c.d0(getThemedColor(i3), 1, -1), null, n9c.M(i3), getResourceProvider());
        n9c.s(this.a0, i4, getResourceProvider(), mode);
        anf.a(this.a0);
        this.a0.setContentDescription(xo6.M0(2131745903, null));
        this.a0.setOnClickListener(new rx9(this, (byte) 4));
        this.Y.addView(this.a0, mgf.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, mgf.e(-1, j38.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, mgf.e(-1, j38.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.d0.addView(this.e0, mgf.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new ud(context));
        this.g0.setScaleType(scaleType);
        n9c.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new ky9(l8c.X(getThemedColor(i2), l8c.s(getThemedColor(i2), getThemedColor(i3)), cn.M(22.0f), cn.M(22.0f))));
        this.e0.addView(this.g0, mgf.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        anf.a(this.g0);
        this.g0.setContentDescription(xo6.M0(2131755003, null));
        this.g0.setOnClickListener(new rx9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, mgf.e(-2, 44, 81));
        oh4 oh4Var = new oh4(context, (byte) 1);
        this.h0 = oh4Var;
        oh4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new tk((byte) 11));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, mgf.c(-1.0f, -1));
        o22 o22Var = new o22(context, 24);
        this.f0 = o22Var;
        o22Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        n9c.s(this.f0, i4, getResourceProvider(), mode);
        n9c.R(this.f0, l8c.X(getThemedColor(i2), getThemedColor(i3), cn.M(20.0f), cn.M(20.0f)), n9c.M(i2), n9c.M(i3), getResourceProvider());
        this.f0.j(m22.e, false);
        this.i0.addView(this.f0, mgf.r(38, 38, 16));
        anf.a(this.f0);
        this.f0.setContentDescription(xo6.M0(2131754880, null));
        this.f0.setOnClickListener(new rx9(this, (byte) 6));
        g0(R.drawable.iv_text, 1, false).setOnClickListener(new s69(this, context, (byte) 8));
        g0(R.drawable.iv_lists, 2, true).setOnClickListener(new rx9(this, (byte) 7));
        g0(R.drawable.iv_table, 4, true).setOnClickListener(new rx9(this, (byte) 8));
        g0(R.drawable.iv_math, 7, true).setOnClickListener(new rx9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.k0.setScaleType(scaleType);
        n9c.s(this.k0, i4, getResourceProvider(), mode);
        n9c.R(this.k0, l8c.X(getThemedColor(i2), getThemedColor(i3), cn.M(20.0f), cn.M(20.0f)), n9c.M(i2), n9c.M(i3), getResourceProvider());
        this.i0.addView(this.k0, mgf.t(38, 38, 16, 2, 0, 0, 0));
        anf.a(this.k0);
        this.k0.setContentDescription(xo6.M0(2131754917, null));
        this.k0.setOnClickListener(new rx9(this, (byte) 11));
        this.e0.addView(frameLayout5, mgf.l(1.0f, 0, 44));
        z8c z8cVar = new z8c((byte) 13, context, this);
        this.l0 = z8cVar;
        z8cVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.c0.addView(this.l0, mgf.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.c0.addView(this.z0, mgf.e(80, 60, 81));
        yj9 yj9Var = new yj9(context);
        this.A0 = yj9Var;
        yj9Var.f(R.raw.group_pip_delete_icon, cn.M(16.0f), cn.M(16.0f), null);
        vj9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        n9c.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, mgf.e(-1, -1, j38.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, mgf.c(44.0f, -2));
        fy9 fy9Var = new fy9(this, context);
        this.n0 = fy9Var;
        fy9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        byte b3 = 12;
        this.n0.setOutlineProvider(new tk(b3));
        frameLayout8.addView(this.n0, mgf.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        h0(context, R.drawable.formatting_bold, 1, false);
        h0(context, R.drawable.formatting_italic, 2, false);
        h0(context, R.drawable.formatting_underline, 16, false);
        h0(context, R.drawable.formatting_strikethrough, 8, false);
        h0(context, R.drawable.formatting_spoiler, 256, false);
        h0(context, R.drawable.iv_code, 4, false);
        h0(context, R.drawable.formatting_marked, 65536, true);
        h0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        h0(context, R.drawable.iv_super, 32768, true);
        gy9 gy9Var = new gy9(R.drawable.iv_quote, getResourceProvider(), context);
        this.y0 = gy9Var;
        gy9Var.setContentDescription(xo6.M0(2131746001, null));
        this.y0.setOnClickListener(new rx9(this, b3));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, mgf.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        gy9 gy9Var2 = new gy9(R.drawable.iv_button, getResourceProvider(), context);
        this.v0 = gy9Var2;
        gy9Var2.setContentDescription(xo6.M0(2131745569, null));
        this.v0.setOnClickListener(new rx9(this, (byte) 13));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, mgf.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.r0.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, mgf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gy9 gy9Var3 = new gy9(R.drawable.media_link_24, getResourceProvider(), context);
        this.u0 = gy9Var3;
        gy9Var3.setContentDescription(xo6.M0(2131751667, null));
        byte b4 = 14;
        this.u0.setOnClickListener(new rx9(this, b4));
        this.r0.addView(this.u0, mgf.r(38, 38, 16));
        gy9 gy9Var4 = new gy9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.w0 = gy9Var4;
        gy9Var4.setContentDescription(xo6.M0(2131754857, null));
        this.w0.setOnClickListener(new rx9(this, (byte) 15));
        this.r0.addView(this.w0, mgf.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.s0.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, mgf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gy9 gy9Var5 = new gy9(R.drawable.iv_math, getResourceProvider(), context);
        this.x0 = gy9Var5;
        gy9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(xo6.M0(2131754859, null));
        this.x0.setOnClickListener(new rx9(this, (byte) 16));
        this.s0.addView(this.x0, mgf.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.q0.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, mgf.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        gy9 gy9Var6 = new gy9(0, getResourceProvider(), context);
        this.t0 = gy9Var6;
        gy9Var6.setImageDrawable(new ud(context));
        this.t0.setContentDescription(xo6.M0(2131755003, null));
        this.t0.setOnClickListener(new rx9(this, b));
        this.q0.addView(this.t0, mgf.r(38, 38, 16));
        qo3 qo3Var = new qo3(this, context, this.r != null ? R.drawable.input_done : p0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.C0 = qo3Var;
        qo3Var.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(l8c.Je))));
        anf.a(this.C0);
        this.e0.addView(this.C0, mgf.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(xo6.M0(2131745193, null));
        this.C0.setOnClickListener(new rx9(this, b2));
        this.C0.setOnLongClickListener(new av(this, b4));
        qo3 qo3Var2 = this.C0;
        if (qo3Var2 != null) {
            qo3Var2.setLocked(q0());
        }
        this.S.setPadding(0, cn.m, 0, 0);
        l0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new kb2(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.G2();
            this.e = false;
        }
        ey9 ey9Var = this.S;
        this.fragmentView = ey9Var;
        return ey9Var;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.o5) {
            qo3 qo3Var = this.C0;
            if (qo3Var != null) {
                qo3Var.setLocked(q0());
            }
            N0();
        }
    }

    public final gy9 g0(int i, int i2, boolean z) {
        gy9 gy9Var = new gy9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            gy9Var.d();
            this.R.add(gy9Var);
        }
        gy9Var.setTag(Integer.valueOf(i2));
        gy9Var.setContentDescription(k0(i2));
        this.j0.add(gy9Var);
        LinearLayout linearLayout = this.i0;
        linearLayout.addView(gy9Var, mgf.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return gy9Var;
    }

    public final void h0(Context context, int i, int i2, boolean z) {
        gy9 gy9Var = new gy9(i, getResourceProvider(), context);
        if (z) {
            gy9Var.d();
            this.R.add(gy9Var);
        }
        gy9Var.setTag(Integer.valueOf(i2));
        gy9Var.setContentDescription(m0(i2));
        gy9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(gy9Var);
        LinearLayout linearLayout = this.m0;
        linearLayout.addView(gy9Var, mgf.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new ux9(this, (byte) 1));
        this.T0.setInterpolator(m93.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        b0a b0aVar = this.T;
        if (b0aVar == null || !b0aVar.y3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        FrameLayout.LayoutParams layoutParams;
        p94 p94Var = this.E0;
        if (p94Var == null || (layoutParams = (FrameLayout.LayoutParams) p94Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.S == null ? n0() : Math.max(n0(), ((r2.getMeasuredHeight() - this.S.getPaddingTop()) - cn.M(240.0f)) - this.X0)) - r1) * this.U0) + n0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.E0.setLayoutParams(layoutParams);
        }
    }

    public final void l0() {
        FrameLayout.LayoutParams layoutParams;
        p94 p94Var = this.E0;
        if (p94Var != null && (layoutParams = (FrameLayout.LayoutParams) p94Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        j0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, cn.M(60.0f), 0, cn.M(110.0f) + max);
        b0a b0aVar = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        b0aVar.Z3 = i3;
        b0aVar.a4 = i4;
        b0aVar.b4 = i5;
        this.c0.setTranslationY(-max);
        this.V.setTranslationY(r0 + this.X0);
    }

    public final int n0() {
        Point point = cn.q;
        int i = point.x > point.y ? this.J0 : this.I0;
        return i <= 0 ? cn.M(200.0f) : i;
    }

    public final void o0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            p94 p94Var = this.E0;
            if (p94Var != null) {
                p94Var.r(false);
                this.E0.z();
            }
        }
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        this.U0 = 0.0f;
        this.V0 = null;
        p94 p94Var2 = this.E0;
        if (p94Var2 != null) {
            p94Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            l0();
        }
        o22 o22Var = this.f0;
        if (o22Var != null) {
            o22Var.j(m22.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            byte b = 1;
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                b0a b0aVar = this.T;
                Uri data = intent.getData();
                if (data == null) {
                    b0aVar.getClass();
                    return;
                } else {
                    if (b0aVar.getContext() != null) {
                        Utilities.e.b(new hw9(b0aVar, data, b));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.T.h2(intent.getData());
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.G0;
        if (z2) {
            if (z2) {
                this.G0 = false;
                p94 p94Var = this.E0;
                if (p94Var != null) {
                    p94Var.r(false);
                    this.E0.z();
                }
                i0(false);
                return false;
            }
        } else {
            if (this.F0) {
                o0(true);
                return false;
            }
            if (!this.T.J2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.Z0) {
            A0();
            this.Z0 = true;
        }
        if (cn.S1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ee2 ee2Var = this.s;
        this.y = ee2Var.r;
        byte b = 0;
        ee2Var.e = false;
        ee2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.s2.setVisibility(4);
        I0();
        float f = z ? 0.0f : 1.0f;
        this.M = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.I = true;
        this.S.invalidate();
        ofFloat.addUpdateListener(new ux9(this, b));
        ofFloat.addListener(new fh8((Object) this, (Object) runnable, (byte) 11));
        FrameLayout frameLayout = this.W;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.W;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -cn.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property2, cn.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<b0a, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.W;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -cn.M(16.0f)), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property4, cn.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<b0a, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(m93.h);
        this.S.post(new bv(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.o5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        wx9 wx9Var;
        j38.f(this.currentAccount).n(this, j38.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        xx9 xx9Var = this.R0;
        if (xx9Var != null) {
            this.R0 = null;
            cn.g3(xx9Var);
        }
        fk7 fk7Var = this.S0;
        if (fk7Var != null) {
            fk7Var.g();
            this.S0 = null;
        }
        b0a b0aVar = this.T;
        if (b0aVar != null) {
            b0aVar.K2();
        }
        oic oicVar = this.D0;
        if (oicVar != null) {
            oicVar.b();
        }
        super.onFragmentDestroy();
        p94 p94Var = this.E0;
        if (p94Var != null) {
            p94Var.A();
        }
        ey9 ey9Var = this.S;
        if (ey9Var == null || (wx9Var = this.L0) == null) {
            return;
        }
        ey9Var.r.remove(wx9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = cn.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rqd onInsetsInternal(View view, rqd rqdVar) {
        g76 g76Var;
        b36 f = rqdVar.a.f(3);
        int i = rqdVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z = this.K0;
        boolean z2 = i2 > cn.M(20.0f);
        this.K0 = z2;
        if (z2 && i2 > cn.M(50.0f) && !cn.E && !cn.S1()) {
            Point point = cn.q;
            if (point.x > point.y) {
                this.J0 = i2;
                pq7.e1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                pq7.e1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z && this.F0 && !this.G0) {
            o0(false);
        }
        if (!this.K0 && z && (g76Var = this.B0) != null) {
            g76Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return rqd.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = l8c.X5;
            int themedColor = getThemedColor(i);
            int i2 = l8c.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = l8c.Je;
            int themedColor3 = getThemedColor(i3);
            if (this.d1 && themedColor == this.a1 && themedColor2 == this.b1 && themedColor3 == this.c1) {
                return;
            }
            this.d1 = true;
            this.a1 = themedColor;
            this.b1 = themedColor2;
            this.c1 = themedColor3;
            View view = this.U;
            if (view != null) {
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), l8c.q1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.V;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.X;
            if (imageView != null) {
                imageView.setBackground(new ky9(l8c.X(getThemedColor(i), l8c.s(getThemedColor(i), getThemedColor(i2)), cn.M(22.0f), cn.M(22.0f))));
            }
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.g0;
            if (imageView2 != null) {
                imageView2.setBackground(new ky9(l8c.X(getThemedColor(i), l8c.s(getThemedColor(i), getThemedColor(i2)), cn.M(22.0f), cn.M(22.0f))));
            }
            yj9 yj9Var = this.A0;
            if (yj9Var != null) {
                yj9Var.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.r0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.s0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            qo3 qo3Var = this.C0;
            if (qo3Var != null) {
                qo3Var.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        b0a b0aVar;
        int i;
        b0a b0aVar2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (b0aVar2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (b0aVar2.c2(i, i2)) {
                return;
            }
            b0aVar2.post(new zy9(b0aVar2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (b0aVar = this.T) == null || b0aVar.e3()) {
            return;
        }
        b0aVar.post(new ib2(b0aVar, (byte) 5));
    }

    public final boolean p0() {
        yx1 yx1Var;
        return this.r == null && (yx1Var = this.N) != null && yx1Var.b8();
    }

    public final boolean q0() {
        if (pq7.v1(this.currentAccount).I4() || hwc.h(this.currentAccount).p()) {
            return false;
        }
        b0a b0aVar = this.T;
        return g1a.d(b0aVar.w3, b0aVar.x3);
    }

    public final void r0(Context context, View view) {
        g76 g76Var = this.B0;
        if (g76Var != null) {
            g76Var.v();
            this.B0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (pq7.v1(this.currentAccount).I4() || hwc.h(this.currentAccount).p()) ? false : true;
        final nn0 U2 = this.T.U2();
        final g76 L = g76.L(this, view);
        L.h0 = true;
        g76 M = L.M();
        M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(L, (byte) 6), false);
        M.k();
        M.i(U2 != null && (U2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, xo6.M0(2131753983, null), new Runnable(this) { // from class: vx9
            public final /* synthetic */ ly9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                g76 g76Var2 = L;
                nn0 nn0Var = U2;
                ly9 ly9Var = this.b;
                switch (b3) {
                    case 0:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading1());
                        g76Var2.v();
                        break;
                    case 1:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading2());
                        g76Var2.v();
                        break;
                    case 2:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading3());
                        g76Var2.v();
                        break;
                    case 3:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading4());
                        g76Var2.v();
                        break;
                    case 4:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading5());
                        g76Var2.v();
                        break;
                    default:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading6());
                        g76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, yxa.S0 + 2);
        M.i(U2 != null && (U2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, xo6.M0(2131753982, null), new Runnable(this) { // from class: vx9
            public final /* synthetic */ ly9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                g76 g76Var2 = L;
                nn0 nn0Var = U2;
                ly9 ly9Var = this.b;
                switch (b32) {
                    case 0:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading1());
                        g76Var2.v();
                        break;
                    case 1:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading2());
                        g76Var2.v();
                        break;
                    case 2:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading3());
                        g76Var2.v();
                        break;
                    case 3:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading4());
                        g76Var2.v();
                        break;
                    case 4:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading5());
                        g76Var2.v();
                        break;
                    default:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading6());
                        g76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yxa.S0 + 1);
        M.i(U2 != null && (U2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, xo6.M0(2131753981, null), new Runnable(this) { // from class: vx9
            public final /* synthetic */ ly9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                g76 g76Var2 = L;
                nn0 nn0Var = U2;
                ly9 ly9Var = this.b;
                switch (b32) {
                    case 0:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading1());
                        g76Var2.v();
                        break;
                    case 1:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading2());
                        g76Var2.v();
                        break;
                    case 2:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading3());
                        g76Var2.v();
                        break;
                    case 3:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading4());
                        g76Var2.v();
                        break;
                    case 4:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading5());
                        g76Var2.v();
                        break;
                    default:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading6());
                        g76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yxa.S0);
        final byte b4 = 3;
        M.i(U2 != null && (U2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, xo6.M0(2131753980, null), new Runnable(this) { // from class: vx9
            public final /* synthetic */ ly9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                g76 g76Var2 = L;
                nn0 nn0Var = U2;
                ly9 ly9Var = this.b;
                switch (b32) {
                    case 0:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading1());
                        g76Var2.v();
                        break;
                    case 1:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading2());
                        g76Var2.v();
                        break;
                    case 2:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading3());
                        g76Var2.v();
                        break;
                    case 3:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading4());
                        g76Var2.v();
                        break;
                    case 4:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading5());
                        g76Var2.v();
                        break;
                    default:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading6());
                        g76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yxa.S0 - 1);
        final byte b5 = 4;
        M.i(U2 != null && (U2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, xo6.M0(2131753979, null), new Runnable(this) { // from class: vx9
            public final /* synthetic */ ly9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                g76 g76Var2 = L;
                nn0 nn0Var = U2;
                ly9 ly9Var = this.b;
                switch (b32) {
                    case 0:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading1());
                        g76Var2.v();
                        break;
                    case 1:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading2());
                        g76Var2.v();
                        break;
                    case 2:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading3());
                        g76Var2.v();
                        break;
                    case 3:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading4());
                        g76Var2.v();
                        break;
                    case 4:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading5());
                        g76Var2.v();
                        break;
                    default:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading6());
                        g76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yxa.S0 - 2);
        final byte b6 = 5;
        M.i(U2 != null && (U2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, xo6.M0(2131753978, null), new Runnable(this) { // from class: vx9
            public final /* synthetic */ ly9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                g76 g76Var2 = L;
                nn0 nn0Var = U2;
                ly9 ly9Var = this.b;
                switch (b32) {
                    case 0:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading1());
                        g76Var2.v();
                        break;
                    case 1:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading2());
                        g76Var2.v();
                        break;
                    case 2:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading3());
                        g76Var2.v();
                        break;
                    case 3:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading4());
                        g76Var2.v();
                        break;
                    case 4:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading5());
                        g76Var2.v();
                        break;
                    default:
                        ly9Var.T.g5(nn0Var, new TL_iv.pageBlockHeading6());
                        g76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yxa.S0 - 3);
        boolean z2 = U2 != null && b0a.G3(U2.b);
        jy9 jy9Var = new jy9(context, R.drawable.iv_h);
        jy9Var.a(z);
        int i = l8c.A8;
        jy9Var.d = i;
        L.i(z2, 0, jy9Var, xo6.M0(2131753984, null), new u30(L, M, (byte) 10));
        L.B().a.setTypeface(cn.o());
        L.B().setPadding(cn.M(xo6.a0 ? 18.0f : 9.0f), 0, cn.M(xo6.a0 ? 9.0f : 18.0f), 0);
        L.i(U2 != null && (U2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, xo6.M0(2131753941, null), new qx9(this, U2, b5));
        L.i(U2 != null && (U2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, xo6.M0(2131753949, null), new qx9(this, U2, (byte) 5));
        boolean z3 = U2 != null && (U2.b instanceof TL_iv.pageBlockPullquote);
        jy9 jy9Var2 = new jy9(context, R.drawable.iv_pullquote);
        jy9Var2.a(z);
        jy9Var2.d = i;
        L.i(z3, 0, jy9Var2, xo6.M0(2131753950, null), new qx9(this, U2, b2));
        L.B().setPadding(cn.M(xo6.a0 ? 18.0f : 9.0f), 0, cn.M(xo6.a0 ? 9.0f : 18.0f), 0);
        L.i(U2 != null && (U2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, xo6.M0(2131754008, null), new qx9(this, U2, b3));
        boolean z4 = U2 != null && (U2.b instanceof TL_iv.pageBlockFooter);
        jy9 jy9Var3 = new jy9(context, R.drawable.iv_footer);
        jy9Var3.a(z);
        jy9Var3.d = i;
        L.i(z4, 0, jy9Var3, xo6.M0(2131753985, null), new qx9(this, U2, b4));
        L.B().setPadding(cn.M(xo6.a0 ? 18.0f : 9.0f), 0, cn.M(xo6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.B0 = L;
    }

    public final void s0() {
        pz9 pz9Var = this.T.y3;
        if (pz9Var != null && pz9Var.w()) {
            w0();
        } else {
            new jw9(this.currentAccount, getResourceProvider(), new sj7(this, (byte) 29), getParentActivity()).show();
        }
    }

    public final void t0(fi7 fi7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, fi7 fi7Var2, fi7 fi7Var3, nx1 nx1Var, boolean z, int i, int i2, pna pnaVar, long j2) {
        int i3 = this.currentAccount;
        if (fi7Var == null) {
            eqa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, fi7Var2, fi7Var3, nx1Var, z, i, i2, pnaVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        yx1 yx1Var = this.N;
        pv3 pv3Var = eqa.M;
        if (arrayList.isEmpty()) {
            return;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        int i4 = 0;
        richMessage.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                richMessage.blocks.add(pageBlock);
            }
        }
        if (richMessage.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            richMessage.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            richMessage.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
            i4++;
            eqa.j(pageBlock2, identityHashMap);
        }
        eqa.B(a.a).u(fi7Var, richMessage, arrayList4, yx1Var, false);
    }

    public final /* synthetic */ void u0() {
        if (hwc.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new z19((e) this, 43, true));
    }

    public final void w0() {
        sz9 k2 = this.T.k2();
        if (k2 != null) {
            TL_iv.RichMessage a = k2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new hj2(k2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        yx1 yx1Var = this.N;
        byte b = 0;
        if (yx1Var != null && this.r == null && !yx1Var.b8() && this.T.o3() && !this.T.q3()) {
            if (!this.T.Q3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> d3 = this.T.d3();
            if (!d3.isEmpty()) {
                fk7 fk7Var = this.S0;
                if (fk7Var != null) {
                    fk7Var.f(false);
                    this.S0 = null;
                }
                fk7 fk7Var2 = new fk7(getParentActivity(), getResourceProvider());
                this.S0 = fk7Var2;
                byte b2 = 5;
                fk7Var2.setOnDismissListener(new fr8(this, b2));
                long a = this.N.a();
                fi7 fi7Var = this.N.J5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = pq7.v1(this.currentAccount).B1(a);
                tL_message.from_id = pq7.v1(this.currentAccount).B1(hwc.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = d3;
                richMessage.photos = this.T.F2();
                tL_message.rich_message.documents = this.T.C2();
                if (fi7Var != null && !fi7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = fi7Var.i1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                fi7 fi7Var2 = new fi7(this.currentAccount, tL_message, false, false);
                if (fi7Var != null && !fi7Var.p) {
                    fi7Var2.C = fi7Var;
                }
                fi7Var2.B0 = true;
                fi7Var2.c3 = Boolean.TRUE;
                fi7Var2.o0(null);
                fi7Var2.w1 = true;
                this.S0.r(yz6.r(fi7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                g22 s = this.S0.s(this.C0, true, new rx9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new ky9(l8c.Z(cn.M(22.0f), getThemedColor(l8c.xi))));
                    fk7 fk7Var3 = this.S0;
                    int M = cn.M(44.0f);
                    fk7Var3.s0 = true;
                    fk7Var3.b0 = M;
                }
                g76 K = g76.K(this, this.C0);
                boolean D = uwc.D(this.N.j());
                if (this.N.S4()) {
                    K.b(R.drawable.msg_calendar2, xo6.M0(D ? 2131745067 : 2131745418, null), new yx9(this, a, b), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, xo6.M0(2131745139, null), new sx9(this, b2), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, xo6.M0(2131745136, null), new sx9(this, (byte) 6), false);
                }
                K.b0();
                this.S0.q(K);
                this.S0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void y0(int i, int i2) {
        b0a b0aVar = this.T;
        b0aVar.n4 = b0aVar.U2();
        a52 a52Var = new a52(getParentActivity(), this, false, false, true, getResourceProvider());
        a52Var.g3 = new by9(this, a52Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        a52Var.X0(1, true);
        a52Var.Z(i);
        a52Var.y4 = new ay9(this, a52Var);
        a52Var.c1 = new ay9(this, a52Var);
        a52Var.b1 = new cy9(this, a52Var);
        a52Var.u0();
        if (i2 != 0) {
            a52Var.I0(i2);
        }
        a52Var.u(true, false);
        a52Var.show();
    }

    public ly9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new sx9(this, (byte) 0);
        this.f = str;
    }

    public ly9(TL_iv.RichMessage richMessage) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new sx9(this, (byte) 0);
        this.b = richMessage;
    }
}
