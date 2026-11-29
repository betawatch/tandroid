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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class oxa extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public s2b D0;
    public final n86[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final cy4[] G;
    public final int[] G0;
    public final TextPaint H;
    public final qrb I;
    public final su[] J;
    public final su K;
    public final FrameLayout L;
    public final df0 M;
    public final rwa N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final wqb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public uwa b0;
    public final hxa c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final df0[] d;
    public gf0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public gf0 e0;
    public final LinearLayout[] f;
    public gf0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final mz4 n;
    public float n0;
    public ValueAnimator o0;
    public final mma p0;
    public final Paint[] q0;
    public final n86[] r;
    public final RadialGradient[] r0;
    public final n86 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final um[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public oxa(Context context, wqb wqbVar, Runnable runnable, View.OnClickListener onClickListener, cua cuaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new df0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new n86[5];
        this.E = new n86[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new cy4[5];
        this.b0 = new uwa(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new mma((Object) this, (byte) 12);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i2 = 1;
        this.v0 = new Paint(1);
        int i3 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new um[2];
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
            um[] umVarArr = this.x0;
            f = 28.0f;
            if (i5 >= umVarArr.length) {
                break;
            }
            umVarArr[i5] = new um(hm.L(28.0f), this);
            i5++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = wqbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            df0[] df0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= df0VarArr.length) {
                break;
            }
            df0VarArr[i6] = new av4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i6], dve.e(-1, -1, op7.D1));
            df0 df0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            df0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        n86 n86Var = new n86(context, null);
        this.s = n86Var;
        n86Var.setTextSize(1, 12.0f);
        n86Var.setGravity(17);
        asb.X(n86Var, brb.G6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new kxa(this, (byte) 0));
        s1f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(hm.L(7.0f), 0, hm.L(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(hm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        s1f.a(textView2);
        qrb qrbVar = new qrb((byte) 18, context, this);
        this.I = qrbVar;
        qrbVar.setOrientation(0);
        this.J = new su[3];
        int i7 = 0;
        while (true) {
            su[] suVarArr = this.J;
            if (i7 >= suVarArr.length) {
                break;
            }
            suVarArr[i7] = new su(context);
            if (i7 == 0) {
                i = i2;
                this.J[i7].e(R.drawable.filled_gift_send, nd6.M0(2131750362, null), false);
                this.J[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.J[i7].e(R.drawable.filled_crown_on, nd6.M0(2131750354, null), false);
                this.J[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.J[i7].e(R.drawable.filled_share, nd6.M0(2131750367, null), false);
                this.J[i7].setOnClickListener(onClickListener4);
            }
            this.J[i7].setBackground(brb.Z(0, 285212671, 16, 16));
            s1f.b(this.J[i7], 0.075f, 1.5f);
            qrb qrbVar2 = this.I;
            su[] suVarArr2 = this.J;
            qrbVar2.addView(suVarArr2[i7], dve.q(0, 56, 1.0f, op7.D1, 0, 0, i7 != suVarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        su suVar = new su(context);
        this.K = suVar;
        suVar.e(R.drawable.filled_card_color, nd6.M0(2131742727, null), false);
        suVar.setBackground(brb.Z(0, 285212671, 16, 16));
        s1f.b(suVar, 0.075f, 1.5f);
        suVar.setVisibility(8);
        this.I.addView(suVar, i2, dve.q(0, 56, 1.0f, op7.D1, 0, 0, 11, 0));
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
                this.f[i8].addView(frameLayout, dve.r(-1, op7.Z1, op7.D1));
                df0 df0Var2 = new df0(context);
                this.M = df0Var2;
                df0Var2.setRoundRadius(hm.L(41.0f));
                frameLayout.addView(df0Var2, dve.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new n86(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(hm.o());
                this.r[i8].setSingleLine();
                n86 n86Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                n86Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], dve.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i8] = new n86(context, null);
                this.E[i8].setTextColor(brb.v0(brb.j5, wqbVar));
                this.E[i8].setTextSize(1, 14.0f);
                asb.G(this.E[i8], brb.Xc, wqbVar);
                this.E[i8].setLineSpacing(hm.L(2.0f), 1.0f);
                this.E[i8].setDisablePaddingsOffsetY(true);
                this.E[i8].setSingleLine();
                this.E[i8].setGravity(17);
                this.E[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i8], dve.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                rwa rwaVar = new rwa(context, wqbVar);
                this.N = rwaVar;
                this.f[i8].addView(rwaVar, dve.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = dve.d(-1, -2.0f, op7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new n86(context, null);
                n86[] n86VarArr = this.r;
                if (i8 == 3) {
                    n86VarArr[i8].setTextColor(-1);
                } else {
                    n86VarArr[i8].setTextColor(brb.v0(brb.j5, wqbVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(hm.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], dve.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, dve.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, dve.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i8] = new n86(context, null);
                    n86[] n86VarArr2 = this.E;
                    if (i8 == 3) {
                        n86VarArr2[i8].setTextColor(brb.p1(0.75f, -1));
                    } else {
                        n86VarArr2[i8].setTextColor(brb.v0(brb.j5, wqbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    asb.G(this.E[i8], brb.Xc, wqbVar);
                    this.E[i8].setLineSpacing(hm.L(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i8], dve.e(-2, -2, 17));
                    this.y.addView(this.P, dve.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    LinearLayout.LayoutParams t = dve.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.E[i8] = new n86(context, null);
                    n86[] n86VarArr3 = this.E;
                    if (i8 == 3) {
                        n86VarArr3[i8].setTextColor(brb.p1(0.75f, -1));
                    } else {
                        n86VarArr3[i8].setTextColor(brb.v0(brb.j5, wqbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    asb.G(this.E[i8], brb.Xc, wqbVar);
                    this.E[i8].setLineSpacing(hm.L(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    n86 n86Var3 = this.E[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    LinearLayout.LayoutParams t2 = dve.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(n86Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.c0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = hm.L(f3);
                this.G[i8] = new cy4(context);
                this.G[i8].setVisibility(8);
                this.G[i8].setPadding(hm.L(30.0f), hm.L(2.0f), hm.L(30.0f), hm.L(2.0f));
                if (i8 == 0) {
                    this.H = this.G[i8].getTextPaint();
                }
                this.f[i8].addView(this.G[i8], dve.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.I, dve.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = dve.d(-1, -2.0f, op7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, dve.d(op7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        hxa hxaVar = new hxa(context);
        this.c = hxaVar;
        addView(hxaVar, dve.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(brb.K(hm.L(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        s1f.a(imageView);
        addView(imageView, dve.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new lm3(runnable, (byte) 7));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(brb.f0(553648127, 1, -1));
        s1f.a(imageView2);
        if (cuaVar != null) {
            addView(imageView2, dve.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(cuaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(nd6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(brb.f0(553648127, 1, -1));
        s1f.a(imageView3);
        addView(imageView3, dve.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        mz4 mz4Var = new mz4(context);
        this.n = mz4Var;
        mz4Var.b(nd6.M0(2131749667, null), true);
        oz4 oz4Var = mz4Var.a;
        if (oz4Var.w == null) {
            s2b s2bVar = new s2b(2, 12);
            oz4Var.w = s2bVar;
            s2bVar.h = 5.0f;
        }
        oz4Var.g();
        mz4Var.setScaleX(1.2f);
        mz4Var.setScaleY(1.2f);
        addView(mz4Var, dve.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        mz4Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new lxa(this, (byte) 1));
        this.B0.addListener(new mxa(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(r53.g);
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
                i2 = co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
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
            return co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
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
        return co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = co2.f(this.z0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        um[] umVarArr = this.x0;
        umVarArr[1].k(Integer.valueOf(f5));
        sta.a(canvas, 0, umVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0318  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(uwa uwaVar) {
        View[] viewArr;
        n86[] n86VarArr;
        float a;
        int i;
        boolean z;
        this.b0 = uwaVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = uwaVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? uwaVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? uwaVar.a(1) : 0.0f);
        ImageView imageView = this.Q;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || uwaVar.b != 2) && (stargiftattributebackdropArr[1] == null || uwaVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.T;
        float a3 = uwaVar.a(0);
        byte b = uwaVar.b;
        float T1 = hm.T1(false, z2, a3);
        ImageView imageView2 = this.S;
        imageView2.setAlpha(T1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.U;
        int i3 = -1;
        wqb wqbVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.U = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(brb.f0(553648127, 1, -1));
            } else {
                asb.s(imageView2, brb.J5, wqbVar, PorterDuff.Mode.SRC_IN);
                int i4 = brb.i6;
                hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 1, -1);
                wrb M = asb.M(i4);
                imageView2.setBackground(f0);
                asb.j(imageView2, f0, null, M, wqbVar);
            }
        }
        if (!this.k0) {
            float T12 = hm.T1(false, this.O, uwaVar.a(0));
            TextView textView = this.P;
            textView.setAlpha(T12);
            textView.setScaleX(hm.R1(0.4f, this.O ? 1.0f : 0.4f, uwaVar.a(0)));
            textView.setScaleY(hm.R1(0.4f, this.O ? 1.0f : 0.4f, uwaVar.a(0)));
            textView.setVisibility(!this.O ? 8 : b == 0 ? 0 : 4);
        }
        int v0 = brb.v0(brb.j5, wqbVar);
        int i5 = 0;
        while (true) {
            n86VarArr = this.E;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? v0 : i3);
            n86 n86Var = n86VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? v0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = co2.f(this.z0, i6, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            n86Var.setTextColor(i);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (stargiftattributebackdrop4 != null) {
                z = (hm.L(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == hm.L(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, hm.L(18.0f));
                    layoutParamsArr[i5].topMargin = hm.L(184.0f);
                }
            } else {
                z = (hm.L(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == hm.L(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, hm.L(3.0f));
                    layoutParamsArr[i5].topMargin = hm.L(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
            layoutParamsArr2[i5].topMargin = hm.L((i5 == 1 ? 7.33f : stargiftattributebackdropArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    n86VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int L = hm.L(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(brb.b0(L, stargiftattributebackdrop5 == null ? 553648127 : co2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        n86 n86Var2 = n86VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            v0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        n86Var2.setTextColor(v0);
        df0[] df0VarArr = this.d;
        df0 df0Var = df0VarArr[0];
        uwa uwaVar2 = this.b0;
        df0Var.setAlpha(Math.max((uwaVar2.b(0) && uwaVar2.b(2)) ? 1.0f : Math.max(uwaVar2.a(0), uwaVar2.a(2)), this.b0.a(3)));
        df0VarArr[1].setAlpha((1.0f - this.z0) * uwaVar.a(1));
        df0VarArr[2].setAlpha(uwaVar.a(1) * this.z0);
        float R1 = hm.R1(1.0f, this.n0, uwaVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(R1);
        frameLayout.setScaleY(hm.R1(1.0f, this.n0, uwaVar.a(2)));
        frameLayout.setTranslationX(uwaVar.a(2) * this.l0);
        frameLayout.setTranslationY((uwaVar.a(2) * this.m0) + (uwaVar.a(1) * hm.L(16.0f)));
        View view = viewArr[2];
        byte b2 = uwaVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.g0 || !this.b0.b(0)) ? 8 : 0;
            mz4 mz4Var = this.n;
            mz4Var.setVisibility(i7);
            mz4Var.setAlpha(this.b0.a(0));
            int i8 = uwaVar.a(4) <= 0.0f ? 8 : 0;
            rwa rwaVar = this.N;
            rwaVar.setVisibility(i8);
            rwaVar.setAlpha(uwaVar.a(4));
            invalidate();
        }
        a = (1.0f - uwaVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.g0) {
        }
        mz4 mz4Var2 = this.n;
        mz4Var2.setVisibility(i7);
        mz4Var2.setAlpha(this.b0.a(0));
        if (uwaVar.a(4) <= 0.0f) {
        }
        rwa rwaVar2 = this.N;
        rwaVar2.setVisibility(i8);
        rwaVar2.setAlpha(uwaVar.a(4));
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
        oxa oxaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        hxa hxaVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float L = hm.L(80.0f) + hm.U1(this.b0.a(1), hm.L(8.0f), hm.L(24.0f));
        uwa uwaVar = this.b0;
        float max = ((uwaVar.b(0) && uwaVar.b(2)) || (uwaVar.b(2) && uwaVar.b(3)) || (uwaVar.b(3) && uwaVar.b(0))) ? 1.0f : Math.max(uwaVar.a(0), Math.max(uwaVar.a(2), uwaVar.a(3)));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.c0;
        if (max <= 0.0f || stargiftattributebackdropArr2[0] == null) {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        } else {
            if (this.t0 == null || this.b0.a(2) < 1.0f) {
                Paint[] paintArr = this.q0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.s0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, L);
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
            f2 = L;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = L;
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
                iArr6[i2] = co2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        hxa hxaVar2 = this.c;
        if (hxaVar2.s == null && hxaVar2.w == null && hxaVar2.x == null) {
            oxaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            hxaVar = hxaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            bxa bxaVar = hxaVar2.s;
            float f10 = hxaVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            oxaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            hxaVar2.a(canvas2, bxaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            hxaVar2.a(canvas2, hxaVar2.w, hxaVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            hxaVar2.a(canvas2, hxaVar2.x, hxaVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            hxaVar = hxaVar2;
            oxaVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            uwa uwaVar2 = oxaVar.b0;
            float max2 = (uwaVar2.b(0) && uwaVar2.b(3)) ? 1.0f : Math.max(uwaVar2.a(0), uwaVar2.a(3));
            um[] umVarArr = oxaVar.x0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                umVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                sta.a(canvas, 0, umVarArr[0], oxaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (oxaVar.b0.a(2) > f7) {
                canvas.save();
                umVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = hm.P;
                LinearLayout[] linearLayoutArr = oxaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = oxaVar.L;
                float x2 = frameLayout.getX() + x;
                df0 df0Var = oxaVar.M;
                rectF.set(df0Var.getX() + x2, df0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), df0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + df0Var.getWidth(), df0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + df0Var.getHeight());
                sta.c(canvas, umVarArr[0], oxaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, oxaVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                su[] suVarArr = oxaVar.J;
                if (i4 > suVarArr.length) {
                    break;
                }
                su suVar = i4 < suVarArr.length ? suVarArr[i4] : oxaVar.K;
                int[] iArr10 = iArr2;
                if (brb.F1(suVar.getBackground(), iArr10[Utilities.j(Math.round((((suVar.getWidth() / f8) + suVar.getX()) / oxaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    suVar.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = oxaVar.w;
            if (textView != null && oxaVar.x != i5) {
                oxaVar.x = i5;
                textView.setTextColor(i5);
                brb.F1(textView.getBackground(), i6, false);
            }
            if (hxaVar.s != null || hxaVar.w != null || hxaVar.x != null) {
                oxaVar.E[0].setTextColor(i5);
            }
            if (oxaVar.b0.a(2) > f7) {
                if (oxaVar.D0 == null) {
                    oxaVar.D0 = new s2b(i, 12);
                }
                FrameLayout frameLayout2 = oxaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = oxaVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                oxaVar.D0.g(rectF2);
                oxaVar.D0.d();
                oxaVar.D0.a(canvas2, brb.p1(oxaVar.b0.a(2), -1));
                oxaVar.invalidate();
            }
        }
        if (oxaVar.b0.a(1) > f7) {
            oxaVar.c(f4, f3, oxaVar.getWidth(), oxaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hm.L(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, hm.L(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
        ok resellAmount;
        boolean z4;
        char c;
        boolean z5;
        int i2;
        int i3;
        this.O = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        qrb qrbVar = this.I;
        n86[] n86VarArr = this.E;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) e0b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) e0b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            n86VarArr[0].setTextSize(1, 13.0f);
            qrbVar.setVisibility(z6 ? 0 : 8);
            su[] suVarArr = this.J;
            suVarArr[2].setVisibility(0);
            if (z6) {
                su suVar = suVarArr[1];
                if (z3) {
                    i2 = R.drawable.filled_crown_off;
                    i3 = 2131750351;
                } else {
                    i2 = R.drawable.filled_crown_on;
                    i3 = 2131750354;
                }
                suVar.e(i2, nd6.M0(i3, null), false);
            }
            CharSequence charSequence = this.h0;
            float f = 1.0f;
            TextView textView = this.P;
            if (charSequence != null) {
                this.O = true;
                textView.setText(charSequence);
                int L = hm.L(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(brb.b0(L, co2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !sxa.E1(aec.t0, starGift)) {
                this.O = true;
                boolean n = nv7.n(starGift);
                pk pkVar = pk.b;
                if (n && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(pkVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? pkVar : pk.a);
                }
                char c2 = 2;
                pk pkVar2 = resellAmount.a;
                boolean z8 = false;
                textView.setText(h2b.t1(nd6.V(null, null, 2131749594, h2b.X0(pkVar2 == pkVar, "⭐️ " + ((Object) h2b.H0(resellAmount.q(), 1.0f, ',')), resellAmount.a == pkVar ? 1.3f : 1.13f, null)), pkVar2 == pkVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(brb.b0(hm.L(12.0f), co2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (sxa.G1(aec.t0, fh3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new kxa(this, (byte) 1));
                    s1f.a(textView);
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
                su suVar2 = suVarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                suVar2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    suVarArr[c].e(R.drawable.filled_share, nd6.M0(2131750367, null), z9);
                    suVarArr[c].setOnClickListener(this.V);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.W;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        suVarArr[c].e(R.drawable.filled_gift_sell_off, nd6.M0(2131750361, null), z10);
                        suVarArr[c].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        suVarArr[c].e(R.drawable.filled_gift_sell_on, nd6.M0(2131750375, null), z11);
                        suVarArr[c].setOnClickListener(onClickListener);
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
            su suVar22 = suVarArr[1];
            if (!z) {
                f = 0.5f;
            }
            suVar22.setAlpha(f);
            if (z) {
            }
            this.g0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i = z5;
        } else {
            i = 0;
            stargiftattributebackdropArr[0] = null;
            n86VarArr[0].setTextSize(1, 14.0f);
            this.g0 = false;
            qrbVar.setVisibility(8);
        }
        e(i, stargiftattributebackdropArr[i]);
        h2b.f1(this.d[i].getImageReceiver(), starGift, op7.p2);
        this.e[i] = (TL_stars.starGiftAttributeModel) e0b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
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
        int L;
        int measuredHeight;
        boolean d = this.b0.d(0);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + hm.L(160.0f) + hm.L(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + hm.L(160.0f) + hm.L(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(2)) {
            L = hm.L(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.b0.d(3)) {
                if (!this.b0.d(4)) {
                    return 0;
                }
                rwa rwaVar = this.N;
                return rwaVar.getMeasuredHeight() > 0 ? rwaVar.getMeasuredHeight() : hm.L(550.0f);
            }
            L = hm.L(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + L;
    }

    public float getRealHeight() {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        int L = hm.L(160.0f) + hm.L(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.b0.a(4) * (this.N.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : hm.L(550.0f))) + (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + hm.L(160.0f) + hm.L(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f))) + (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + hm.L(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + hm.L(160.0f) + hm.L(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f))) + (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + L)) + 0.0f;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        float f = this.z0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        return f > 0.5f ? stargiftattributebackdropArr[2] : stargiftattributebackdropArr[1];
    }

    public df0 getUpgradeImageView() {
        float f = this.z0;
        df0[] df0VarArr = this.d;
        return f > 0.5f ? df0VarArr[2] : df0VarArr[1];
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
        cy4 cy4Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        n86[] n86VarArr = this.E;
        n86 n86Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                n86Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    n86VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                n86Var.setText(spannableStringBuilder2);
                n86Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    n86VarArr[i].setVisibility(8);
                }
            }
            cy4[] cy4VarArr = this.G;
            cy4Var = cy4VarArr[i];
            if (cy4Var == null) {
                cy4Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                cy4VarArr[i].setUser(tLObject);
                cy4VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        n86VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            n86VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        n86Var.setVisibility(8);
        textView.setVisibility(8);
        cy4[] cy4VarArr2 = this.G;
        cy4Var = cy4VarArr2[i];
        if (cy4Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        qrb qrbVar = this.I;
        qrbVar.setVisibility(0);
        su[] suVarArr = this.J;
        suVarArr[0].setAlpha(1.0f);
        suVarArr[0].e(R.drawable.filled_gift_send, nd6.M0(2131750362, null), false);
        suVarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        su suVar = this.K;
        suVar.setVisibility(i);
        suVar.setOnClickListener(onClickListener2);
        suVarArr[1].e(R.drawable.filled_crown_on, nd6.M0(2131750354, null), false);
        suVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) suVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        suVarArr[2].setVisibility(8);
        qrbVar.requestLayout();
    }

    public final void l() {
        n86[] n86VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        n86 n86Var;
        int i;
        n86[] n86VarArr2 = this.r;
        if (n86VarArr2 == null || (n86VarArr = this.E) == null || (stargiftattributebackdropArr = this.c0) == null) {
            return;
        }
        int v0 = brb.v0(brb.j5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            n86 n86Var2 = n86VarArr2[i2];
            if (n86Var2 != null && n86VarArr[i2] != null) {
                n86Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? v0 : -1);
                n86 n86Var3 = n86VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? v0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = co2.f(this.z0, i3, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                n86Var3.setTextColor(i);
            }
        }
        if (n86VarArr.length <= 2 || (n86Var = n86VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            v0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        n86Var.setTextColor(v0);
    }

    public final void m() {
        boolean z = this.j0;
        su[] suVarArr = this.J;
        if (z || this.i0) {
            suVarArr[0].setAlpha(1.0f);
            suVarArr[0].e(R.drawable.filled_gift_send, nd6.M0(2131750362, null), false);
            return;
        }
        suVarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new do2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131750362, null));
        suVarArr[0].e(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.n0 = hm.N(33.33f) / hm.N(160.0f);
        float f = -this.b.getLeft();
        n86[] n86VarArr = this.r;
        this.l0 = ((((Math.min(n86VarArr[2].getPaint().measureText(n86VarArr[2].getText().toString()), n86VarArr[2].getWidth()) + n86VarArr[2].getWidth()) / 2.0f) + (n86VarArr[2].getX() + f)) + hm.L(24.0f)) - (hm.L(126.67f) / 2.0f);
        this.m0 = (hm.L(124.0f) + (-r0.getTop())) - (hm.L(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        um[] umVarArr = this.x0;
        umVarArr[0].a();
        umVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        um[] umVarArr = this.x0;
        umVarArr[0].b();
        umVarArr[1].b();
        hm.r(this.p0);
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

    public void setPreviewAttributes(xta xtaVar) {
        uwa uwaVar = this.b0;
        if (uwaVar != null && uwaVar.b == 1 && isAttachedToWindow()) {
            hm.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            df0[] df0VarArr = this.d;
            q49 y = df0VarArr[2 - i].getImageReceiver().y();
            q49 y2 = df0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.O(false, y.o());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = xtaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, xtaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = xtaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            h2b.e1(df0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, op7.p2);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new lxa(this, (byte) 0));
            this.o0.addListener(new mxa(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(r53.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new gf0(e0b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new gf0(e0b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new gf0(e0b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.d0.b();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        df0[] df0VarArr = this.d;
        h2b.e1(df0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, op7.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        h2b.e1(df0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, op7.p2);
        mma mmaVar = this.p0;
        hm.r(mmaVar);
        hm.d3(mmaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(ok okVar) {
        boolean l = okVar.l();
        pk pkVar = okVar.a;
        this.O = !l;
        n86[] n86VarArr = this.E;
        TextView textView = this.P;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).setListener(new mxa(this, (byte) 2)).setListener(new mxa(this, (byte) 1)).start();
            n86VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(r53Var).start();
        } else {
            pk pkVar2 = pk.b;
            textView.setText(h2b.t1(nd6.V(null, null, 2131749594, h2b.X0(pkVar == pkVar2, "⭐️ " + ((Object) h2b.H0(okVar.q(), 1.0f, ',')), pkVar == pkVar2 ? 1.3f : 0.9f, null)), pkVar == pkVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(brb.b0(hm.L(12.0f), co2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            r53 r53Var2 = r53.h;
            duration2.setInterpolator(r53Var2).setListener(new mxa(this, (byte) 0)).start();
            n86VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(r53Var2).start();
        }
        boolean z = this.O;
        su[] suVarArr = this.J;
        if (z) {
            suVarArr[2].e(R.drawable.filled_gift_sell_off, nd6.M0(2131750361, null), true);
        } else {
            suVarArr[2].e(R.drawable.filled_gift_sell_on, nd6.M0(2131750375, null), true);
        }
        suVarArr[2].setOnClickListener(this.W);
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
        su suVar = this.J[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742720;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742728;
        }
        suVar.e(i, nd6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.J[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = nec.r((TLRPC.User) tLObject);
            H = nd6.M0(2131747521, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = de2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? nd6.H(',', "Subscribers", i) : nd6.M0(2131751323, null) : i > 1 ? nd6.H(',', "Members", i) : nd6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        this.M.g(tLObject, rc0Var);
        this.r[2].setText(str);
        this.E[2].setText(H);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
