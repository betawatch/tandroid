// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class k6b extends FrameLayout {
    public float A0;
    public float B0;
    public ValueAnimator C0;
    public final RectF D0;
    public final ud6[] E;
    public qbb E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final m25[] G;
    public final int[] G0;
    public final TextPaint H;
    public final int[] H0;
    public final d1c I;
    public final l99[] J;
    public final l99 K;
    public final FrameLayout L;
    public final mf0 M;
    public final n5b N;
    public boolean O;
    public boolean P;
    public final TextView Q;
    public final ImageView R;
    public final ImageView S;
    public final ImageView T;
    public boolean U;
    public Boolean V;
    public final View.OnClickListener W;
    public final k0c a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public final View.OnClickListener b0;
    public final d6b c;
    public q5b c0;
    public final mf0[] d;
    public final TL_stars.starGiftAttributeBackdrop[] d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public pf0 e0;
    public final LinearLayout[] f;
    public pf0 f0;
    public pf0 g0;
    public final FrameLayout.LayoutParams[] h;
    public boolean h0;
    public CharSequence i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public float m0;
    public final v35 n;
    public float n0;
    public float o0;
    public ValueAnimator p0;
    public final jha q0;
    public final ud6[] r;
    public final Paint[] r0;
    public final ud6 s;
    public final RadialGradient[] s0;
    public final Matrix[] t0;
    public RadialGradient u0;
    public final Matrix v0;
    public final TextView w;
    public final Paint w0;
    public int x;
    public final TL_stars.starGiftAttributePattern[] x0;
    public final FrameLayout y;
    public final om[] y0;
    public int z0;

    public k6b(Context context, k0c k0cVar, Runnable runnable, View.OnClickListener onClickListener, v2b v2bVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new mf0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new ud6[5];
        this.E = new ud6[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new m25[5];
        this.c0 = new q5b(0, 0);
        this.d0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.q0 = new jha(this, (byte) 24);
        this.r0 = new Paint[3];
        this.s0 = new RadialGradient[3];
        this.t0 = new Matrix[3];
        this.v0 = new Matrix();
        int i2 = 1;
        this.w0 = new Paint(1);
        int i3 = 2;
        this.x0 = new TL_stars.starGiftAttributePattern[2];
        this.y0 = new om[2];
        int i4 = 0;
        while (true) {
            Paint[] paintArr = this.r0;
            if (i4 >= paintArr.length) {
                break;
            }
            paintArr[i4] = new Paint(1);
            i4++;
        }
        int i5 = 0;
        while (true) {
            om[] omVarArr = this.y0;
            f = 28.0f;
            if (i5 >= omVarArr.length) {
                break;
            }
            omVarArr[i5] = new om(bm.M(28.0f), this);
            i5++;
        }
        this.B0 = 1.0f;
        this.D0 = new RectF();
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.H0 = new int[12];
        this.a = k0cVar;
        this.W = onClickListener4;
        this.a0 = onClickListener5;
        this.b0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            mf0[] mf0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= mf0VarArr.length) {
                break;
            }
            mf0VarArr[i6] = new fy4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().s1 = (short) 1;
            }
            this.b.addView(this.d[i6], o6f.e(-1, -1, xw7.D1));
            mf0 mf0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            mf0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        ud6 ud6Var = new ud6(context, null);
        this.s = ud6Var;
        ud6Var.setTextSize(1, 12.0f);
        ud6Var.setGravity(17);
        r1c.X(ud6Var, p0c.A6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new g6b(this, (byte) 0));
        cdf.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.Q = textView2;
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        cdf.a(textView2);
        d1c d1cVar = new d1c((byte) 17, context, this);
        this.I = d1cVar;
        d1cVar.setOrientation(0);
        this.J = new l99[3];
        int i7 = 0;
        while (true) {
            l99[] l99VarArr = this.J;
            if (i7 >= l99VarArr.length) {
                break;
            }
            l99VarArr[i7] = new l99(context);
            if (i7 == 0) {
                i = i2;
                this.J[i7].a(R.drawable.filled_gift_send, wi6.M0(2131750347, null), false);
                this.J[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.J[i7].a(R.drawable.filled_crown_on, wi6.M0(2131750339, null), false);
                this.J[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.J[i7].a(R.drawable.filled_share, wi6.M0(2131750352, null), false);
                this.J[i7].setOnClickListener(onClickListener4);
            }
            this.J[i7].setBackground(p0c.X(0, 285212671, 16, 16));
            cdf.b(this.J[i7], 0.075f, 1.5f);
            d1c d1cVar2 = this.I;
            l99[] l99VarArr2 = this.J;
            d1cVar2.addView(l99VarArr2[i7], o6f.q(0, 56, 1.0f, xw7.D1, 0, 0, i7 != l99VarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        l99 l99Var = new l99(context);
        this.K = l99Var;
        l99Var.a(R.drawable.filled_card_color, wi6.M0(2131742579, null), false);
        l99Var.setBackground(p0c.X(0, 285212671, 16, 16));
        cdf.b(l99Var, 0.075f, 1.5f);
        l99Var.setVisibility(8);
        this.I.addView(l99Var, i2, o6f.q(0, 56, 1.0f, xw7.D1, 0, 0, 11, 0));
        this.y = new FrameLayout(context);
        int i8 = 0;
        while (true) {
            LinearLayout[] linearLayoutArr = this.f;
            if (i8 >= linearLayoutArr.length) {
                break;
            }
            linearLayoutArr[i8] = new LinearLayout(context);
            this.f[i8].setOrientation(1);
            if (i8 == 2) {
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                this.f[i8].addView(frameLayout, o6f.r(-1, xw7.Z1, xw7.D1));
                mf0 mf0Var2 = new mf0(context);
                this.M = mf0Var2;
                mf0Var2.setRoundRadius(bm.M(41.0f));
                frameLayout.addView(mf0Var2, o6f.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new ud6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(bm.o());
                this.r[i8].setSingleLine();
                ud6 ud6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                ud6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], o6f.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i8] = new ud6(context, null);
                this.E[i8].setTextColor(p0c.u0(p0c.d5, k0cVar));
                this.E[i8].setTextSize(1, 14.0f);
                r1c.G(this.E[i8], p0c.Rc, k0cVar);
                this.E[i8].setLineSpacing(bm.M(2.0f), 1.0f);
                this.E[i8].setDisablePaddingsOffsetY(true);
                this.E[i8].setSingleLine();
                this.E[i8].setGravity(17);
                this.E[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i8], o6f.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                n5b n5bVar = new n5b(context, k0cVar);
                this.N = n5bVar;
                this.f[i8].addView(n5bVar, o6f.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = o6f.d(-1, -2.0f, xw7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new ud6(context, null);
                ud6[] ud6VarArr = this.r;
                if (i8 == 3) {
                    ud6VarArr[i8].setTextColor(-1);
                } else {
                    ud6VarArr[i8].setTextColor(p0c.u0(p0c.d5, k0cVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(bm.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], o6f.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, o6f.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, o6f.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i8] = new ud6(context, null);
                    ud6[] ud6VarArr2 = this.E;
                    if (i8 == 3) {
                        ud6VarArr2[i8].setTextColor(p0c.p1(0.75f, -1));
                    } else {
                        ud6VarArr2[i8].setTextColor(p0c.u0(p0c.d5, k0cVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    r1c.G(this.E[i8], p0c.Rc, k0cVar);
                    this.E[i8].setLineSpacing(bm.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i8], o6f.e(-2, -2, 17));
                    this.y.addView(this.Q, o6f.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    LinearLayout.LayoutParams t = o6f.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.E[i8] = new ud6(context, null);
                    ud6[] ud6VarArr3 = this.E;
                    if (i8 == 3) {
                        ud6VarArr3[i8].setTextColor(p0c.p1(0.75f, -1));
                    } else {
                        ud6VarArr3[i8].setTextColor(p0c.u0(p0c.d5, k0cVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    r1c.G(this.E[i8], p0c.Rc, k0cVar);
                    this.E[i8].setLineSpacing(bm.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    ud6 ud6Var3 = this.E[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    LinearLayout.LayoutParams t2 = o6f.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(ud6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.d0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = bm.M(f3);
                this.G[i8] = new m25(context);
                this.G[i8].setVisibility(8);
                this.G[i8].setPadding(bm.M(30.0f), bm.M(2.0f), bm.M(30.0f), bm.M(2.0f));
                if (i8 == 0) {
                    this.H = this.G[i8].getTextPaint();
                }
                this.f[i8].addView(this.G[i8], o6f.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.I, o6f.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = o6f.d(-1, -2.0f, xw7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, o6f.d(xw7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        d6b d6bVar = new d6b(context);
        this.c = d6bVar;
        addView(d6bVar, o6f.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.R = imageView;
        imageView.setBackground(p0c.I(bm.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        cdf.a(imageView);
        addView(imageView, o6f.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new xn3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.S = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(p0c.d0(553648127, 1, -1));
        cdf.a(imageView2);
        if (v2bVar != null) {
            addView(imageView2, o6f.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(v2bVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setContentDescription(wi6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(p0c.d0(553648127, 1, -1));
        cdf.a(imageView3);
        addView(imageView3, o6f.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        v35 v35Var = new v35(context);
        this.n = v35Var;
        v35Var.b(wi6.M0(2131749650, null), true);
        x35 x35Var = v35Var.a;
        if (x35Var.w == null) {
            qbb qbbVar = new qbb(2, 12);
            x35Var.w = qbbVar;
            qbbVar.h = 5.0f;
        }
        x35Var.g();
        v35Var.setScaleX(1.2f);
        v35Var.setScaleY(1.2f);
        addView(v35Var, o6f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        v35Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.C0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new h6b(this, (byte) 1));
        this.C0.addListener(new i6b(this, (byte) 4));
        this.C0.setDuration(320L);
        this.C0.setInterpolator(a73.g);
        this.C0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.z0;
        float f5 = this.A0;
        RadialGradient[] radialGradientArr = this.s0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        Matrix[] matrixArr = this.t0;
        Paint[] paintArr = this.r0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) (this.c0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                i2 = fp2.l(fp2.p(fp2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.A0 <= 0.0f || stargiftattributebackdropArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.c0.a(1) * 255.0f * this.A0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
            return fp2.l(fp2.p(fp2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.c0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = fp2.l(fp2.p(fp2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.A0 >= 1.0f || stargiftattributebackdropArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.A0) * this.c0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[1];
        return fp2.l(fp2.p(fp2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = fp2.f(this.A0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        om[] omVarArr = this.y0;
        omVarArr[1].k(Integer.valueOf(f5));
        l2b.a(canvas, 0, omVarArr[1], f3, f4, this.c0.a(1), this.B0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(q5b q5bVar) {
        View[] viewArr;
        float f;
        ud6[] ud6VarArr;
        float a;
        int i;
        boolean z;
        this.c0 = q5bVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = q5bVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? q5bVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? q5bVar.a(1) : 0.0f);
        ImageView imageView = this.R;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || q5bVar.b != 2) && (stargiftattributebackdropArr[1] == null || q5bVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.U;
        float a3 = q5bVar.a(0);
        byte b = q5bVar.b;
        float X1 = bm.X1(false, z2, a3);
        ImageView imageView2 = this.T;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.V;
        int i3 = -1;
        k0c k0cVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.V = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(p0c.d0(553648127, 1, -1));
            } else {
                r1c.s(imageView2, p0c.D5, k0cVar, PorterDuff.Mode.SRC_IN);
                int i4 = p0c.c6;
                tx9 d0 = p0c.d0(p0c.u0(i4, k0cVar), 1, -1);
                n1c M = r1c.M(i4);
                imageView2.setBackground(d0);
                r1c.j(imageView2, d0, null, M, k0cVar);
            }
        }
        if (this.l0) {
            f = 1.0f;
        } else {
            float X12 = bm.X1(false, this.O, q5bVar.a(0));
            TextView textView = this.Q;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(bm.V1(0.4f, this.O ? 1.0f : 0.4f, q5bVar.a(0)));
            textView.setScaleY(bm.V1(0.4f, this.O ? 1.0f : 0.4f, q5bVar.a(0)));
            textView.setVisibility(!this.O ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = p0c.u0(p0c.d5, k0cVar);
        int i5 = 0;
        while (true) {
            ud6VarArr = this.E;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? u0 : i3);
            ud6 ud6Var = ud6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? u0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = fp2.f(this.A0, i6, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            ud6Var.setTextColor(i);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (stargiftattributebackdrop4 != null) {
                z = (bm.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == bm.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, bm.M(18.0f));
                    layoutParamsArr[i5].topMargin = bm.M(184.0f);
                }
            } else {
                z = (bm.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == bm.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, bm.M(3.0f));
                    layoutParamsArr[i5].topMargin = bm.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
            layoutParamsArr2[i5].topMargin = bm.M((i5 == 1 ? 7.33f : stargiftattributebackdropArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    ud6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = bm.M(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(p0c.Z(M2, stargiftattributebackdrop5 == null ? 553648127 : fp2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        ud6 ud6Var2 = ud6VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            u0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        ud6Var2.setTextColor(u0);
        mf0[] mf0VarArr = this.d;
        mf0 mf0Var = mf0VarArr[0];
        q5b q5bVar2 = this.c0;
        mf0Var.setAlpha(Math.max((q5bVar2.b(0) && q5bVar2.b(2)) ? f : Math.max(q5bVar2.a(0), q5bVar2.a(2)), this.c0.a(3)));
        mf0VarArr[1].setAlpha((f - this.A0) * q5bVar.a(1));
        mf0VarArr[2].setAlpha(q5bVar.a(1) * this.A0);
        float f2 = this.P ? 0.9f : f;
        float V1 = bm.V1(f2, this.o0, q5bVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(bm.V1(f2, this.o0, q5bVar.a(2)));
        frameLayout.setTranslationX(q5bVar.a(2) * this.m0);
        frameLayout.setTranslationY((q5bVar.a(2) * this.n0) + (q5bVar.a(1) * bm.M(16.0f)));
        View view = viewArr[2];
        byte b2 = q5bVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.h0 || !this.c0.b(0)) ? 8 : 0;
            v35 v35Var = this.n;
            v35Var.setVisibility(i7);
            v35Var.setAlpha(this.c0.a(0));
            int i8 = q5bVar.a(4) <= 0.0f ? 8 : 0;
            n5b n5bVar = this.N;
            n5bVar.setVisibility(i8);
            n5bVar.setAlpha(q5bVar.a(4));
            invalidate();
        }
        a = (f - q5bVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.h0) {
        }
        v35 v35Var2 = this.n;
        v35Var2.setVisibility(i7);
        v35Var2.setAlpha(this.c0.a(0));
        if (q5bVar.a(4) <= 0.0f) {
        }
        n5b n5bVar2 = this.N;
        n5bVar2.setVisibility(i8);
        n5bVar2.setAlpha(q5bVar.a(4));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        k6b k6bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        d6b d6bVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = bm.M(80.0f) + bm.Y1(this.c0.a(1), bm.M(8.0f), bm.M(24.0f));
        q5b q5bVar = this.c0;
        float max = ((q5bVar.b(0) && q5bVar.b(2)) || (q5bVar.b(2) && q5bVar.b(3)) || (q5bVar.b(3) && q5bVar.b(0))) ? 1.0f : Math.max(q5bVar.a(0), Math.max(q5bVar.a(2), q5bVar.a(3)));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.d0;
        if (max <= 0.0f || stargiftattributebackdropArr2[0] == null) {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        } else {
            if (this.u0 == null || this.c0.a(2) < 1.0f) {
                Paint[] paintArr = this.r0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.t0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.s0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            }
            if (this.u0 != null && this.c0.a(2) > 0.0f) {
                int a = (int) (this.c0.a(2) * 255.0f);
                Paint paint = this.w0;
                paint.setAlpha(a);
                Matrix matrix = this.v0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.u0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        }
        if (this.c0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
        int[] iArr4 = this.H0;
        int[] iArr5 = this.G0;
        int[] iArr6 = this.F0;
        if (stargiftattributebackdrop != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i2] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i2] = fp2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        d6b d6bVar2 = this.c;
        if (d6bVar2.s == null && d6bVar2.w == null && d6bVar2.x == null) {
            k6bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            d6bVar = d6bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            x5b x5bVar = d6bVar2.s;
            float f10 = d6bVar2.y;
            int[] iArr7 = this.G0;
            int[] iArr8 = this.F0;
            int[] iArr9 = this.H0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            k6bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            d6bVar2.a(canvas2, x5bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            d6bVar2.a(canvas2, d6bVar2.w, d6bVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            d6bVar2.a(canvas2, d6bVar2.x, d6bVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            d6bVar = d6bVar2;
            k6bVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            q5b q5bVar2 = k6bVar.c0;
            float max2 = (q5bVar2.b(0) && q5bVar2.b(3)) ? 1.0f : Math.max(q5bVar2.a(0), q5bVar2.a(3));
            om[] omVarArr = k6bVar.y0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                omVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                l2b.a(canvas, 0, omVarArr[0], k6bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (k6bVar.c0.a(2) > f7) {
                canvas.save();
                omVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = bm.P;
                LinearLayout[] linearLayoutArr = k6bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = k6bVar.L;
                float x2 = frameLayout.getX() + x;
                mf0 mf0Var = k6bVar.M;
                rectF.set(mf0Var.getX() + x2, mf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), mf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + mf0Var.getWidth(), mf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + mf0Var.getHeight());
                l2b.c(canvas, omVarArr[0], k6bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, k6bVar.c0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                l99[] l99VarArr = k6bVar.J;
                if (i4 > l99VarArr.length) {
                    break;
                }
                l99 l99Var = i4 < l99VarArr.length ? l99VarArr[i4] : k6bVar.K;
                int[] iArr10 = iArr2;
                if (p0c.F1(l99Var.getBackground(), iArr10[Utilities.j(Math.round((((l99Var.getWidth() / f8) + l99Var.getX()) / k6bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    l99Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = k6bVar.w;
            if (textView != null && k6bVar.x != i5) {
                k6bVar.x = i5;
                textView.setTextColor(i5);
                p0c.F1(textView.getBackground(), i6, false);
            }
            if (d6bVar.s != null || d6bVar.w != null || d6bVar.x != null) {
                k6bVar.E[0].setTextColor(i5);
            }
            if (k6bVar.c0.a(2) > f7) {
                if (k6bVar.E0 == null) {
                    k6bVar.E0 = new qbb(i, 12);
                }
                FrameLayout frameLayout2 = k6bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = k6bVar.D0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                k6bVar.E0.g(rectF2);
                k6bVar.E0.d();
                k6bVar.E0.a(canvas2, p0c.p1(k6bVar.c0.a(2), -1));
                k6bVar.invalidate();
            }
        }
        if (k6bVar.c0.a(1) > f7) {
            k6bVar.c(f4, f3, k6bVar.getWidth(), k6bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.s0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, bm.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.u0 = radialGradient2;
            this.w0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.t0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.r0[i].setShader(radialGradientArr[i]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        ik resellAmount;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        this.O = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        d1c d1cVar = this.I;
        ud6[] ud6VarArr = this.E;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) a9b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) a9b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            ud6VarArr[0].setTextSize(1, 13.0f);
            d1cVar.setVisibility(z6 ? 0 : 8);
            l99[] l99VarArr = this.J;
            l99VarArr[2].setVisibility(0);
            if (z6) {
                l99 l99Var = l99VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750336;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750339;
                }
                l99Var.a(i3, wi6.M0(i4, null), false);
            }
            CharSequence charSequence = this.i0;
            float f = 1.0f;
            TextView textView = this.Q;
            if (charSequence != null) {
                this.O = true;
                textView.setText(charSequence);
                int M = bm.M(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(p0c.Z(M, fp2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !o6b.D1(znc.t0, starGift)) {
                this.O = true;
                boolean p = l38.p(starGift);
                jk jkVar = jk.b;
                if (p && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(jkVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? jkVar : jk.a);
                }
                jk jkVar2 = resellAmount.a;
                i = 2;
                boolean z8 = false;
                textView.setText(fbb.u1(wi6.V(null, null, 2131749559, fbb.Y0(jkVar2 == jkVar, "⭐️ " + ((Object) fbb.I0(resellAmount.q(), 1.0f, ',')), resellAmount.a == jkVar ? 1.3f : 1.13f, null)), jkVar2 == jkVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(p0c.Z(bm.M(12.0f), fp2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (o6b.F1(znc.t0, qi3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new g6b(this, (byte) 1));
                    cdf.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.k0 = z;
                m();
                l99 l99Var2 = l99VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                l99Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    l99VarArr[i].a(R.drawable.filled_share, wi6.M0(2131750352, null), z9);
                    l99VarArr[i].setOnClickListener(this.W);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.a0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        l99VarArr[i].a(R.drawable.filled_gift_sell_off, wi6.M0(2131750346, null), z10);
                        l99VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        l99VarArr[i].a(R.drawable.filled_gift_sell_on, wi6.M0(2131750360, null), z11);
                        l99VarArr[i].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.h0 = starGift.crafted;
                this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
                i2 = z5;
            }
            z4 = false;
            i = 2;
            this.k0 = z;
            m();
            l99 l99Var22 = l99VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            l99Var22.setAlpha(f);
            if (z) {
            }
            this.h0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            stargiftattributebackdropArr[0] = null;
            ud6VarArr[0].setTextSize(1, 14.0f);
            this.h0 = false;
            d1cVar.setVisibility(8);
        }
        e(i2, stargiftattributebackdropArr[i2]);
        mf0[] mf0VarArr = this.d;
        fbb.g1(mf0VarArr[i2].getImageReceiver(), starGift, xw7.p2);
        if (this.P) {
            mf0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (TL_stars.starGiftAttributeModel) a9b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        d(this.c0);
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.x0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.y0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.c0.d(0);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + bm.M(160.0f) + bm.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.c0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + bm.M(160.0f) + bm.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.c0.d(2)) {
            M = bm.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.c0.d(3)) {
                if (!this.c0.d(4)) {
                    return 0;
                }
                n5b n5bVar = this.N;
                return n5bVar.getMeasuredHeight() > 0 ? n5bVar.getMeasuredHeight() : bm.M(550.0f);
            }
            M = bm.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        int M = bm.M(160.0f) + bm.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.c0.a(4) * (this.N.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : bm.M(550.0f))) + (this.c0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + bm.M(160.0f) + bm.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f))) + (this.c0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + bm.M(64.0f))) + (this.c0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + bm.M(160.0f) + bm.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f))) + (this.c0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        float f = this.A0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        return f > 0.5f ? stargiftattributebackdropArr[2] : stargiftattributebackdropArr[1];
    }

    public mf0 getUpgradeImageView() {
        float f = this.A0;
        mf0[] mf0VarArr = this.d;
        return f > 0.5f ? mf0VarArr[2] : mf0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        float f = this.A0;
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        return f > 0.5f ? stargiftattributemodelArr[2] : stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.x0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        m25 m25Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        ud6[] ud6VarArr = this.E;
        ud6 ud6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                ud6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    ud6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                ud6Var.setText(spannableStringBuilder2);
                ud6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    ud6VarArr[i].setVisibility(8);
                }
            }
            m25[] m25VarArr = this.G;
            m25Var = m25VarArr[i];
            if (m25Var == null) {
                m25Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                m25VarArr[i].setUser(tLObject);
                m25VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        ud6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            ud6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        ud6Var.setVisibility(8);
        textView.setVisibility(8);
        m25[] m25VarArr2 = this.G;
        m25Var = m25VarArr2[i];
        if (m25Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        d1c d1cVar = this.I;
        d1cVar.setVisibility(0);
        l99[] l99VarArr = this.J;
        l99VarArr[0].setAlpha(1.0f);
        l99VarArr[0].a(R.drawable.filled_gift_send, wi6.M0(2131750347, null), false);
        l99VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        l99 l99Var = this.K;
        l99Var.setVisibility(i);
        l99Var.setOnClickListener(onClickListener2);
        l99VarArr[1].a(R.drawable.filled_crown_on, wi6.M0(2131750339, null), false);
        l99VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) l99VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        l99VarArr[2].setVisibility(8);
        d1cVar.requestLayout();
    }

    public final void l() {
        ud6[] ud6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        ud6 ud6Var;
        int i;
        ud6[] ud6VarArr2 = this.r;
        if (ud6VarArr2 == null || (ud6VarArr = this.E) == null || (stargiftattributebackdropArr = this.d0) == null) {
            return;
        }
        int u0 = p0c.u0(p0c.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            ud6 ud6Var2 = ud6VarArr2[i2];
            if (ud6Var2 != null && ud6VarArr[i2] != null) {
                ud6Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? u0 : -1);
                ud6 ud6Var3 = ud6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? u0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = fp2.f(this.A0, i3, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                ud6Var3.setTextColor(i);
            }
        }
        if (ud6VarArr.length <= 2 || (ud6Var = ud6VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            u0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        ud6Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.k0;
        l99[] l99VarArr = this.J;
        if (z || this.j0) {
            l99VarArr[0].setAlpha(1.0f);
            l99VarArr[0].a(R.drawable.filled_gift_send, wi6.M0(2131750347, null), false);
            return;
        }
        l99VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new gp2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131750347, null));
        l99VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.o0 = bm.O(33.33f) / bm.O(160.0f);
        float f = -this.b.getLeft();
        ud6[] ud6VarArr = this.r;
        this.m0 = ((((Math.min(ud6VarArr[2].getPaint().measureText(ud6VarArr[2].getText().toString()), ud6VarArr[2].getWidth()) + ud6VarArr[2].getWidth()) / 2.0f) + (ud6VarArr[2].getX() + f)) + bm.M(24.0f)) - (bm.M(126.67f) / 2.0f);
        this.n0 = (bm.M(124.0f) + (-r0.getTop())) - (bm.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        om[] omVarArr = this.y0;
        omVarArr[0].a();
        omVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om[] omVarArr = this.y0;
        omVarArr[0].b();
        omVarArr[1].b();
        bm.r(this.q0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c0.b(2)) {
            n();
            d(this.c0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        m();
    }

    public void setPreviewAttributes(q2b q2bVar) {
        q5b q5bVar = this.c0;
        if (q5bVar != null && q5bVar.b == 1 && isAttachedToWindow()) {
            bm.r(this.q0);
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.p0 = null;
            }
            int i = 1 - this.z0;
            this.z0 = i;
            mf0[] mf0VarArr = this.d;
            cd9 x = mf0VarArr[2 - i].getImageReceiver().x();
            cd9 x2 = mf0VarArr[this.z0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.z0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = q2bVar.a;
            this.d0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, q2bVar.b, true);
            int i3 = this.z0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = q2bVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            fbb.f1(mf0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.z0 + 1].document, xw7.p2);
            a();
            float f = this.z0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new h6b(this, (byte) 0));
            this.p0.addListener(new i6b(this, (byte) 3));
            this.p0.setDuration(320L);
            this.p0.setInterpolator(a73.h);
            this.p0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.e0 = new pf0(a9b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.f0 = new pf0(a9b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.g0 = new pf0(a9b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.A0 = 0.0f;
        this.z0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.f0.b(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.e0.b();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        mf0[] mf0VarArr = this.d;
        fbb.f1(mf0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, xw7.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.g0.b();
        this.d0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.e0.f;
        fbb.f1(mf0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, xw7.p2);
        jha jhaVar = this.q0;
        bm.r(jhaVar);
        bm.h3(jhaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(ik ikVar) {
        boolean l = ikVar.l();
        jk jkVar = ikVar.a;
        this.O = !l;
        ud6[] ud6VarArr = this.E;
        TextView textView = this.Q;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).setListener(new i6b(this, (byte) 2)).setListener(new i6b(this, (byte) 1)).start();
            ud6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(a73Var).start();
        } else {
            jk jkVar2 = jk.b;
            textView.setText(fbb.u1(wi6.V(null, null, 2131749559, fbb.Y0(jkVar == jkVar2, "⭐️ " + ((Object) fbb.I0(ikVar.q(), 1.0f, ',')), jkVar == jkVar2 ? 1.3f : 0.9f, null)), jkVar == jkVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.d0[0];
            textView.setBackground(p0c.Z(bm.M(12.0f), fp2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.l0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            a73 a73Var2 = a73.h;
            duration2.setInterpolator(a73Var2).setListener(new i6b(this, (byte) 0)).start();
            ud6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(a73Var2).start();
        }
        boolean z = this.O;
        l99[] l99VarArr = this.J;
        if (z) {
            l99VarArr[2].a(R.drawable.filled_gift_sell_off, wi6.M0(2131750346, null), true);
        } else {
            l99VarArr[2].a(R.drawable.filled_gift_sell_on, wi6.M0(2131750360, null), true);
        }
        l99VarArr[2].setOnClickListener(this.a0);
    }

    public void setShowOptions(boolean z) {
        this.U = z;
        d(this.c0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.i0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        l99 l99Var = this.J[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742572;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742580;
        }
        l99Var.a(i, wi6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.J[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = moc.r((TLRPC.User) tLObject);
            H = wi6.M0(2131747419, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = bf2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? wi6.H(',', "Subscribers", i) : wi6.M0(2131751346, null) : i > 1 ? wi6.H(',', "Members", i) : wi6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(tLObject);
        this.M.g(tLObject, ad0Var);
        this.r[2].setText(str);
        this.E[2].setText(H);
        n();
        d(this.c0);
    }

    public void k(int i) {
    }
}
