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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class l0b extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public p5b D0;
    public final ma6[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final rz4[] G;
    public final int[] G0;
    public final TextPaint H;
    public final kub I;
    public final eu[] J;
    public final eu K;
    public final FrameLayout L;
    public final af0 M;
    public final oza N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final rtb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public rza b0;
    public final e0b c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final af0[] d;
    public df0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public df0 e0;
    public final LinearLayout[] f;
    public df0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final b15 n;
    public float n0;
    public ValueAnimator o0;
    public final eoa p0;
    public final Paint[] q0;
    public final ma6[] r;
    public final RadialGradient[] r0;
    public final ma6 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final bm[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public l0b(Context context, rtb rtbVar, Runnable runnable, View.OnClickListener onClickListener, ywa ywaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new af0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new ma6[5];
        this.E = new ma6[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new rz4[5];
        this.b0 = new rza(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new eoa((Object) this, (byte) 13);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i2 = 1;
        this.v0 = new Paint(1);
        int i3 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new bm[2];
        int i4 = 0;
        while (true) {
            Paint[] paintArr = this.q0;
            if (i4 >= paintArr.length) {
                break;
            }
            paintArr[i4] = new Paint(1);
            i4++;
        }
        int i5 = 0;
        while (true) {
            bm[] bmVarArr = this.x0;
            f = 28.0f;
            if (i5 >= bmVarArr.length) {
                break;
            }
            bmVarArr[i5] = new bm(ol.M(28.0f), this);
            i5++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = rtbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            af0[] af0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= af0VarArr.length) {
                break;
            }
            af0VarArr[i6] = new pw4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i6], sye.e(-1, -1, ds7.D1));
            af0 af0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            af0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        ma6 ma6Var = new ma6(context, null);
        this.s = ma6Var;
        ma6Var.setTextSize(1, 12.0f);
        ma6Var.setGravity(17);
        uub.X(ma6Var, wtb.G6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new h0b(this, (byte) 0));
        d5f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(ol.M(7.0f), 0, ol.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(ol.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        d5f.a(textView2);
        kub kubVar = new kub((byte) 18, context, this);
        this.I = kubVar;
        kubVar.setOrientation(0);
        this.J = new eu[3];
        int i7 = 0;
        while (true) {
            eu[] euVarArr = this.J;
            if (i7 >= euVarArr.length) {
                break;
            }
            euVarArr[i7] = new eu(context);
            if (i7 == 0) {
                i = i2;
                this.J[i7].e(R.drawable.filled_gift_send, of6.M0(2131750386, null), false);
                this.J[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.J[i7].e(R.drawable.filled_crown_on, of6.M0(2131750378, null), false);
                this.J[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.J[i7].e(R.drawable.filled_share, of6.M0(2131750391, null), false);
                this.J[i7].setOnClickListener(onClickListener4);
            }
            this.J[i7].setBackground(wtb.Z(0, 285212671, 16, 16));
            d5f.b(this.J[i7], 0.075f, 1.5f);
            kub kubVar2 = this.I;
            eu[] euVarArr2 = this.J;
            kubVar2.addView(euVarArr2[i7], sye.q(0, 56, 1.0f, ds7.D1, 0, 0, i7 != euVarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        eu euVar = new eu(context);
        this.K = euVar;
        euVar.e(R.drawable.filled_card_color, of6.M0(2131742745, null), false);
        euVar.setBackground(wtb.Z(0, 285212671, 16, 16));
        d5f.b(euVar, 0.075f, 1.5f);
        euVar.setVisibility(8);
        this.I.addView(euVar, i2, sye.q(0, 56, 1.0f, ds7.D1, 0, 0, 11, 0));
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
                this.f[i8].addView(frameLayout, sye.r(-1, ds7.Z1, ds7.D1));
                af0 af0Var2 = new af0(context);
                this.M = af0Var2;
                af0Var2.setRoundRadius(ol.M(41.0f));
                frameLayout.addView(af0Var2, sye.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new ma6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(ol.o());
                this.r[i8].setSingleLine();
                ma6 ma6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                ma6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], sye.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i8] = new ma6(context, null);
                this.E[i8].setTextColor(wtb.v0(wtb.j5, rtbVar));
                this.E[i8].setTextSize(1, 14.0f);
                uub.G(this.E[i8], wtb.Xc, rtbVar);
                this.E[i8].setLineSpacing(ol.M(2.0f), 1.0f);
                this.E[i8].setDisablePaddingsOffsetY(true);
                this.E[i8].setSingleLine();
                this.E[i8].setGravity(17);
                this.E[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i8], sye.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                oza ozaVar = new oza(context, rtbVar);
                this.N = ozaVar;
                this.f[i8].addView(ozaVar, sye.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = sye.d(-1, -2.0f, ds7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new ma6(context, null);
                ma6[] ma6VarArr = this.r;
                if (i8 == 3) {
                    ma6VarArr[i8].setTextColor(-1);
                } else {
                    ma6VarArr[i8].setTextColor(wtb.v0(wtb.j5, rtbVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(ol.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], sye.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, sye.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, sye.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i8] = new ma6(context, null);
                    ma6[] ma6VarArr2 = this.E;
                    if (i8 == 3) {
                        ma6VarArr2[i8].setTextColor(wtb.p1(0.75f, -1));
                    } else {
                        ma6VarArr2[i8].setTextColor(wtb.v0(wtb.j5, rtbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    uub.G(this.E[i8], wtb.Xc, rtbVar);
                    this.E[i8].setLineSpacing(ol.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i8], sye.e(-2, -2, 17));
                    this.y.addView(this.P, sye.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    LinearLayout.LayoutParams t = sye.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.E[i8] = new ma6(context, null);
                    ma6[] ma6VarArr3 = this.E;
                    if (i8 == 3) {
                        ma6VarArr3[i8].setTextColor(wtb.p1(0.75f, -1));
                    } else {
                        ma6VarArr3[i8].setTextColor(wtb.v0(wtb.j5, rtbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    uub.G(this.E[i8], wtb.Xc, rtbVar);
                    this.E[i8].setLineSpacing(ol.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    ma6 ma6Var3 = this.E[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    LinearLayout.LayoutParams t2 = sye.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(ma6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.c0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = ol.M(f3);
                this.G[i8] = new rz4(context);
                this.G[i8].setVisibility(8);
                this.G[i8].setPadding(ol.M(30.0f), ol.M(2.0f), ol.M(30.0f), ol.M(2.0f));
                if (i8 == 0) {
                    this.H = this.G[i8].getTextPaint();
                }
                this.f[i8].addView(this.G[i8], sye.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.I, sye.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = sye.d(-1, -2.0f, ds7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, sye.d(ds7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        e0b e0bVar = new e0b(context);
        this.c = e0bVar;
        addView(e0bVar, sye.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(wtb.K(ol.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        d5f.a(imageView);
        addView(imageView, sye.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new bn3(runnable, (byte) 7));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(wtb.f0(553648127, 1, -1));
        d5f.a(imageView2);
        if (ywaVar != null) {
            addView(imageView2, sye.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(ywaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(of6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(wtb.f0(553648127, 1, -1));
        d5f.a(imageView3);
        addView(imageView3, sye.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        b15 b15Var = new b15(context);
        this.n = b15Var;
        b15Var.b(of6.M0(2131749691, null), true);
        d15 d15Var = b15Var.a;
        if (d15Var.w == null) {
            p5b p5bVar = new p5b(2, 12);
            d15Var.w = p5bVar;
            p5bVar.h = 5.0f;
        }
        d15Var.g();
        b15Var.setScaleX(1.2f);
        b15Var.setScaleY(1.2f);
        addView(b15Var, sye.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        b15Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new i0b(this, (byte) 1));
        this.B0.addListener(new j0b(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(j63.g);
        this.B0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.y0;
        float f5 = this.z0;
        RadialGradient[] radialGradientArr = this.r0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        Matrix[] matrixArr = this.s0;
        Paint[] paintArr = this.q0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) (this.b0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                i2 = lo2.k(lo2.o(lo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.z0 <= 0.0f || stargiftattributebackdropArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f * this.z0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
            return lo2.k(lo2.o(lo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = lo2.k(lo2.o(lo2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.z0 >= 1.0f || stargiftattributebackdropArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.z0) * this.b0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[1];
        return lo2.k(lo2.o(lo2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = lo2.f(this.z0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        bm[] bmVarArr = this.x0;
        bmVarArr[1].k(Integer.valueOf(f5));
        owa.a(canvas, 0, bmVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0318  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(rza rzaVar) {
        View[] viewArr;
        ma6[] ma6VarArr;
        float a;
        int i;
        boolean z;
        this.b0 = rzaVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = rzaVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? rzaVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? rzaVar.a(1) : 0.0f);
        ImageView imageView = this.Q;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || rzaVar.b != 2) && (stargiftattributebackdropArr[1] == null || rzaVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.T;
        float a3 = rzaVar.a(0);
        byte b = rzaVar.b;
        float U1 = ol.U1(false, z2, a3);
        ImageView imageView2 = this.S;
        imageView2.setAlpha(U1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.U;
        int i3 = -1;
        rtb rtbVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.U = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(wtb.f0(553648127, 1, -1));
            } else {
                uub.s(imageView2, wtb.J5, rtbVar, PorterDuff.Mode.SRC_IN);
                int i4 = wtb.i6;
                eg0 f0 = wtb.f0(wtb.v0(i4, rtbVar), 1, -1);
                qub M = uub.M(i4);
                imageView2.setBackground(f0);
                uub.j(imageView2, f0, null, M, rtbVar);
            }
        }
        if (!this.k0) {
            float U12 = ol.U1(false, this.O, rzaVar.a(0));
            TextView textView = this.P;
            textView.setAlpha(U12);
            textView.setScaleX(ol.S1(0.4f, this.O ? 1.0f : 0.4f, rzaVar.a(0)));
            textView.setScaleY(ol.S1(0.4f, this.O ? 1.0f : 0.4f, rzaVar.a(0)));
            textView.setVisibility(!this.O ? 8 : b == 0 ? 0 : 4);
        }
        int v0 = wtb.v0(wtb.j5, rtbVar);
        int i5 = 0;
        while (true) {
            ma6VarArr = this.E;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? v0 : i3);
            ma6 ma6Var = ma6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? v0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = lo2.f(this.z0, i6, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            ma6Var.setTextColor(i);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (stargiftattributebackdrop4 != null) {
                z = (ol.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == ol.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, ol.M(18.0f));
                    layoutParamsArr[i5].topMargin = ol.M(184.0f);
                }
            } else {
                z = (ol.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == ol.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, ol.M(3.0f));
                    layoutParamsArr[i5].topMargin = ol.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
            layoutParamsArr2[i5].topMargin = ol.M((i5 == 1 ? 7.33f : stargiftattributebackdropArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    ma6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = ol.M(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(wtb.b0(M2, stargiftattributebackdrop5 == null ? 553648127 : lo2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        ma6 ma6Var2 = ma6VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            v0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        ma6Var2.setTextColor(v0);
        af0[] af0VarArr = this.d;
        af0 af0Var = af0VarArr[0];
        rza rzaVar2 = this.b0;
        af0Var.setAlpha(Math.max((rzaVar2.b(0) && rzaVar2.b(2)) ? 1.0f : Math.max(rzaVar2.a(0), rzaVar2.a(2)), this.b0.a(3)));
        af0VarArr[1].setAlpha((1.0f - this.z0) * rzaVar.a(1));
        af0VarArr[2].setAlpha(rzaVar.a(1) * this.z0);
        float S1 = ol.S1(1.0f, this.n0, rzaVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(S1);
        frameLayout.setScaleY(ol.S1(1.0f, this.n0, rzaVar.a(2)));
        frameLayout.setTranslationX(rzaVar.a(2) * this.l0);
        frameLayout.setTranslationY((rzaVar.a(2) * this.m0) + (rzaVar.a(1) * ol.M(16.0f)));
        View view = viewArr[2];
        byte b2 = rzaVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.g0 || !this.b0.b(0)) ? 8 : 0;
            b15 b15Var = this.n;
            b15Var.setVisibility(i7);
            b15Var.setAlpha(this.b0.a(0));
            int i8 = rzaVar.a(4) <= 0.0f ? 8 : 0;
            oza ozaVar = this.N;
            ozaVar.setVisibility(i8);
            ozaVar.setAlpha(rzaVar.a(4));
            invalidate();
        }
        a = (1.0f - rzaVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.g0) {
        }
        b15 b15Var2 = this.n;
        b15Var2.setVisibility(i7);
        b15Var2.setAlpha(this.b0.a(0));
        if (rzaVar.a(4) <= 0.0f) {
        }
        oza ozaVar2 = this.N;
        ozaVar2.setVisibility(i8);
        ozaVar2.setAlpha(rzaVar.a(4));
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
        l0b l0bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        e0b e0bVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = ol.M(80.0f) + ol.V1(this.b0.a(1), ol.M(8.0f), ol.M(24.0f));
        rza rzaVar = this.b0;
        float max = ((rzaVar.b(0) && rzaVar.b(2)) || (rzaVar.b(2) && rzaVar.b(3)) || (rzaVar.b(3) && rzaVar.b(0))) ? 1.0f : Math.max(rzaVar.a(0), Math.max(rzaVar.a(2), rzaVar.a(3)));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.c0;
        if (max <= 0.0f || stargiftattributebackdropArr2[0] == null) {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        } else {
            if (this.t0 == null || this.b0.a(2) < 1.0f) {
                Paint[] paintArr = this.q0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.s0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.r0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            }
            if (this.t0 != null && this.b0.a(2) > 0.0f) {
                int a = (int) (this.b0.a(2) * 255.0f);
                Paint paint = this.v0;
                paint.setAlpha(a);
                Matrix matrix = this.u0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.t0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        }
        if (this.b0.a(1) > 0.0f) {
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
        int[] iArr4 = this.G0;
        int[] iArr5 = this.F0;
        int[] iArr6 = this.E0;
        if (stargiftattributebackdrop != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i2] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i2] = lo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        e0b e0bVar2 = this.c;
        if (e0bVar2.s == null && e0bVar2.w == null && e0bVar2.x == null) {
            l0bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            e0bVar = e0bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            yza yzaVar = e0bVar2.s;
            float f10 = e0bVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            l0bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            e0bVar2.a(canvas2, yzaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            e0bVar2.a(canvas2, e0bVar2.w, e0bVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            e0bVar2.a(canvas2, e0bVar2.x, e0bVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            e0bVar = e0bVar2;
            l0bVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            rza rzaVar2 = l0bVar.b0;
            float max2 = (rzaVar2.b(0) && rzaVar2.b(3)) ? 1.0f : Math.max(rzaVar2.a(0), rzaVar2.a(3));
            bm[] bmVarArr = l0bVar.x0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                bmVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                owa.a(canvas, 0, bmVarArr[0], l0bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (l0bVar.b0.a(2) > f7) {
                canvas.save();
                bmVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = ol.P;
                LinearLayout[] linearLayoutArr = l0bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = l0bVar.L;
                float x2 = frameLayout.getX() + x;
                af0 af0Var = l0bVar.M;
                rectF.set(af0Var.getX() + x2, af0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), af0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + af0Var.getWidth(), af0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + af0Var.getHeight());
                owa.c(canvas, bmVarArr[0], l0bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, l0bVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                eu[] euVarArr = l0bVar.J;
                if (i4 > euVarArr.length) {
                    break;
                }
                eu euVar = i4 < euVarArr.length ? euVarArr[i4] : l0bVar.K;
                int[] iArr10 = iArr2;
                if (wtb.F1(euVar.getBackground(), iArr10[Utilities.j(Math.round((((euVar.getWidth() / f8) + euVar.getX()) / l0bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    euVar.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = l0bVar.w;
            if (textView != null && l0bVar.x != i5) {
                l0bVar.x = i5;
                textView.setTextColor(i5);
                wtb.F1(textView.getBackground(), i6, false);
            }
            if (e0bVar.s != null || e0bVar.w != null || e0bVar.x != null) {
                l0bVar.E[0].setTextColor(i5);
            }
            if (l0bVar.b0.a(2) > f7) {
                if (l0bVar.D0 == null) {
                    l0bVar.D0 = new p5b(i, 12);
                }
                FrameLayout frameLayout2 = l0bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = l0bVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                l0bVar.D0.g(rectF2);
                l0bVar.D0.d();
                l0bVar.D0.a(canvas2, wtb.p1(l0bVar.b0.a(2), -1));
                l0bVar.invalidate();
            }
        }
        if (l0bVar.b0.a(1) > f7) {
            l0bVar.c(f4, f3, l0bVar.getWidth(), l0bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ol.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, ol.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.t0 = radialGradient2;
            this.v0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.s0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.q0[i].setShader(radialGradientArr[i]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3) {
        int i;
        vj resellAmount;
        boolean z4;
        char c;
        boolean z5;
        int i2;
        int i3;
        this.O = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        kub kubVar = this.I;
        ma6[] ma6VarArr = this.E;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) b3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) b3b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            ma6VarArr[0].setTextSize(1, 13.0f);
            kubVar.setVisibility(z6 ? 0 : 8);
            eu[] euVarArr = this.J;
            euVarArr[2].setVisibility(0);
            if (z6) {
                eu euVar = euVarArr[1];
                if (z3) {
                    i2 = R.drawable.filled_crown_off;
                    i3 = 2131750375;
                } else {
                    i2 = R.drawable.filled_crown_on;
                    i3 = 2131750378;
                }
                euVar.e(i2, of6.M0(i3, null), false);
            }
            CharSequence charSequence = this.h0;
            float f = 1.0f;
            TextView textView = this.P;
            if (charSequence != null) {
                this.O = true;
                textView.setText(charSequence);
                int M = ol.M(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(wtb.b0(M, lo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !p0b.y1(xgc.t0, starGift)) {
                this.O = true;
                boolean n = fy7.n(starGift);
                wj wjVar = wj.b;
                if (n && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(wjVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? wjVar : wj.a);
                }
                char c2 = 2;
                wj wjVar2 = resellAmount.a;
                boolean z8 = false;
                textView.setText(e5b.t1(of6.V(null, null, 2131749618, e5b.X0(wjVar2 == wjVar, "⭐️ " + ((Object) e5b.H0(resellAmount.q(), 1.0f, ',')), resellAmount.a == wjVar ? 1.3f : 1.13f, null)), wjVar2 == wjVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(wtb.b0(ol.M(12.0f), lo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (p0b.A1(xgc.t0, uh3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new h0b(this, (byte) 1));
                    d5f.a(textView);
                    c = c2;
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    c = c2;
                    z4 = z8;
                }
                this.j0 = z;
                m();
                eu euVar2 = euVarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                euVar2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    euVarArr[c].e(R.drawable.filled_share, of6.M0(2131750391, null), z9);
                    euVarArr[c].setOnClickListener(this.V);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.W;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        euVarArr[c].e(R.drawable.filled_gift_sell_off, of6.M0(2131750385, null), z10);
                        euVarArr[c].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        euVarArr[c].e(R.drawable.filled_gift_sell_on, of6.M0(2131750399, null), z11);
                        euVarArr[c].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.g0 = starGift.crafted;
                this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
                i = z5;
            }
            z4 = false;
            c = 2;
            this.j0 = z;
            m();
            eu euVar22 = euVarArr[1];
            if (!z) {
                f = 0.5f;
            }
            euVar22.setAlpha(f);
            if (z) {
            }
            this.g0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i = z5;
        } else {
            i = 0;
            stargiftattributebackdropArr[0] = null;
            ma6VarArr[0].setTextSize(1, 14.0f);
            this.g0 = false;
            kubVar.setVisibility(8);
        }
        e(i, stargiftattributebackdropArr[i]);
        e5b.f1(this.d[i].getImageReceiver(), starGift, ds7.p2);
        this.e[i] = (TL_stars.starGiftAttributeModel) b3b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        d(this.b0);
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.w0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.x0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.b0.d(0);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + ol.M(160.0f) + ol.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + ol.M(160.0f) + ol.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(2)) {
            M = ol.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.b0.d(3)) {
                if (!this.b0.d(4)) {
                    return 0;
                }
                oza ozaVar = this.N;
                return ozaVar.getMeasuredHeight() > 0 ? ozaVar.getMeasuredHeight() : ol.M(550.0f);
            }
            M = ol.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        int M = ol.M(160.0f) + ol.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.b0.a(4) * (this.N.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : ol.M(550.0f))) + (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + ol.M(160.0f) + ol.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f))) + (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + ol.M(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + ol.M(160.0f) + ol.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f))) + (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        float f = this.z0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        return f > 0.5f ? stargiftattributebackdropArr[2] : stargiftattributebackdropArr[1];
    }

    public af0 getUpgradeImageView() {
        float f = this.z0;
        af0[] af0VarArr = this.d;
        return f > 0.5f ? af0VarArr[2] : af0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        float f = this.z0;
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        return f > 0.5f ? stargiftattributemodelArr[2] : stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.w0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        rz4 rz4Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        ma6[] ma6VarArr = this.E;
        ma6 ma6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                ma6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    ma6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                ma6Var.setText(spannableStringBuilder2);
                ma6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    ma6VarArr[i].setVisibility(8);
                }
            }
            rz4[] rz4VarArr = this.G;
            rz4Var = rz4VarArr[i];
            if (rz4Var == null) {
                rz4Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                rz4VarArr[i].setUser(tLObject);
                rz4VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        ma6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            ma6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        ma6Var.setVisibility(8);
        textView.setVisibility(8);
        rz4[] rz4VarArr2 = this.G;
        rz4Var = rz4VarArr2[i];
        if (rz4Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        kub kubVar = this.I;
        kubVar.setVisibility(0);
        eu[] euVarArr = this.J;
        euVarArr[0].setAlpha(1.0f);
        euVarArr[0].e(R.drawable.filled_gift_send, of6.M0(2131750386, null), false);
        euVarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        eu euVar = this.K;
        euVar.setVisibility(i);
        euVar.setOnClickListener(onClickListener2);
        euVarArr[1].e(R.drawable.filled_crown_on, of6.M0(2131750378, null), false);
        euVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) euVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        euVarArr[2].setVisibility(8);
        kubVar.requestLayout();
    }

    public final void l() {
        ma6[] ma6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        ma6 ma6Var;
        int i;
        ma6[] ma6VarArr2 = this.r;
        if (ma6VarArr2 == null || (ma6VarArr = this.E) == null || (stargiftattributebackdropArr = this.c0) == null) {
            return;
        }
        int v0 = wtb.v0(wtb.j5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            ma6 ma6Var2 = ma6VarArr2[i2];
            if (ma6Var2 != null && ma6VarArr[i2] != null) {
                ma6Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? v0 : -1);
                ma6 ma6Var3 = ma6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? v0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = lo2.f(this.z0, i3, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                ma6Var3.setTextColor(i);
            }
        }
        if (ma6VarArr.length <= 2 || (ma6Var = ma6VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            v0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        ma6Var.setTextColor(v0);
    }

    public final void m() {
        boolean z = this.j0;
        eu[] euVarArr = this.J;
        if (z || this.i0) {
            euVarArr[0].setAlpha(1.0f);
            euVarArr[0].e(R.drawable.filled_gift_send, of6.M0(2131750386, null), false);
            return;
        }
        euVarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new mo2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) of6.M0(2131750386, null));
        euVarArr[0].e(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.n0 = ol.O(33.33f) / ol.O(160.0f);
        float f = -this.b.getLeft();
        ma6[] ma6VarArr = this.r;
        this.l0 = ((((Math.min(ma6VarArr[2].getPaint().measureText(ma6VarArr[2].getText().toString()), ma6VarArr[2].getWidth()) + ma6VarArr[2].getWidth()) / 2.0f) + (ma6VarArr[2].getX() + f)) + ol.M(24.0f)) - (ol.M(126.67f) / 2.0f);
        this.m0 = (ol.M(124.0f) + (-r0.getTop())) - (ol.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm[] bmVarArr = this.x0;
        bmVarArr[0].a();
        bmVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm[] bmVarArr = this.x0;
        bmVarArr[0].b();
        bmVarArr[1].b();
        ol.r(this.p0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.b0.b(2)) {
            n();
            d(this.b0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        m();
    }

    public void setPreviewAttributes(twa twaVar) {
        rza rzaVar = this.b0;
        if (rzaVar != null && rzaVar.b == 1 && isAttachedToWindow()) {
            ol.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            af0[] af0VarArr = this.d;
            k79 y = af0VarArr[2 - i].getImageReceiver().y();
            k79 y2 = af0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.P(false, y.p());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = twaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, twaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = twaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            e5b.e1(af0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, ds7.p2);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new i0b(this, (byte) 0));
            this.o0.addListener(new j0b(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(j63.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new df0(b3b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new df0(b3b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new df0(b3b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.d0.b();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        af0[] af0VarArr = this.d;
        e5b.e1(af0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, ds7.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        e5b.e1(af0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, ds7.p2);
        eoa eoaVar = this.p0;
        ol.r(eoaVar);
        ol.e3(eoaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(vj vjVar) {
        boolean l = vjVar.l();
        wj wjVar = vjVar.a;
        this.O = !l;
        ma6[] ma6VarArr = this.E;
        TextView textView = this.P;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).setListener(new j0b(this, (byte) 2)).setListener(new j0b(this, (byte) 1)).start();
            ma6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(j63Var).start();
        } else {
            wj wjVar2 = wj.b;
            textView.setText(e5b.t1(of6.V(null, null, 2131749618, e5b.X0(wjVar == wjVar2, "⭐️ " + ((Object) e5b.H0(vjVar.q(), 1.0f, ',')), wjVar == wjVar2 ? 1.3f : 0.9f, null)), wjVar == wjVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(wtb.b0(ol.M(12.0f), lo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            j63 j63Var2 = j63.h;
            duration2.setInterpolator(j63Var2).setListener(new j0b(this, (byte) 0)).start();
            ma6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(j63Var2).start();
        }
        boolean z = this.O;
        eu[] euVarArr = this.J;
        if (z) {
            euVarArr[2].e(R.drawable.filled_gift_sell_off, of6.M0(2131750385, null), true);
        } else {
            euVarArr[2].e(R.drawable.filled_gift_sell_on, of6.M0(2131750399, null), true);
        }
        euVarArr[2].setOnClickListener(this.W);
    }

    public void setShowOptions(boolean z) {
        this.T = z;
        d(this.b0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.h0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        eu euVar = this.J[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742738;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742746;
        }
        euVar.e(i, of6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.J[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = lhc.r((TLRPC.User) tLObject);
            H = of6.M0(2131747540, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = ne2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? of6.H(',', "Subscribers", i) : of6.M0(2131751347, null) : i > 1 ? of6.H(',', "Members", i) : of6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.k(tLObject);
        this.M.g(tLObject, oc0Var);
        this.r[2].setText(str);
        this.E[2].setText(H);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
