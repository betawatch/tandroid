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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class gxa extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public m2b D0;
    public final s76[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final gx4[] G;
    public final int[] G0;
    public final TextPaint H;
    public final drb I;
    public final st[] J;
    public final st K;
    public final FrameLayout L;
    public final de0 M;
    public final jwa N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final kqb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public mwa b0;
    public final zwa c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final de0[] d;
    public ge0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public ge0 e0;
    public final LinearLayout[] f;
    public ge0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final qy4 n;
    public float n0;
    public ValueAnimator o0;
    public final epa p0;
    public final Paint[] q0;
    public final s76[] r;
    public final RadialGradient[] r0;
    public final s76 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final tl[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public gxa(Context context, kqb kqbVar, Runnable runnable, View.OnClickListener onClickListener, tta ttaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new de0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new s76[5];
        this.E = new s76[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new gx4[5];
        this.b0 = new mwa(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new epa((Object) this, (byte) 10);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i2 = 1;
        this.v0 = new Paint(1);
        int i3 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new tl[2];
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
            tl[] tlVarArr = this.x0;
            f = 28.0f;
            if (i5 >= tlVarArr.length) {
                break;
            }
            tlVarArr[i5] = new tl(gl.M(28.0f), this);
            i5++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = kqbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            de0[] de0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= de0VarArr.length) {
                break;
            }
            de0VarArr[i6] = new ru4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i6], que.e(-1, -1, ep7.D1));
            de0 de0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            de0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        s76 s76Var = new s76(context, null);
        this.s = s76Var;
        s76Var.setTextSize(1, 12.0f);
        s76Var.setGravity(17);
        nrb.X(s76Var, pqb.G6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new cxa(this, (byte) 0));
        g1f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        g1f.a(textView2);
        drb drbVar = new drb((byte) 18, context, this);
        this.I = drbVar;
        drbVar.setOrientation(0);
        this.J = new st[3];
        int i7 = 0;
        while (true) {
            st[] stVarArr = this.J;
            if (i7 >= stVarArr.length) {
                break;
            }
            stVarArr[i7] = new st(context);
            if (i7 == 0) {
                i = i2;
                this.J[i7].e(R.drawable.filled_gift_send, sc6.M0(2131750386, null), false);
                this.J[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.J[i7].e(R.drawable.filled_crown_on, sc6.M0(2131750378, null), false);
                this.J[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.J[i7].e(R.drawable.filled_share, sc6.M0(2131750391, null), false);
                this.J[i7].setOnClickListener(onClickListener4);
            }
            this.J[i7].setBackground(pqb.Z(0, 285212671, 16, 16));
            g1f.b(this.J[i7], 0.075f, 1.5f);
            drb drbVar2 = this.I;
            st[] stVarArr2 = this.J;
            drbVar2.addView(stVarArr2[i7], que.q(0, 56, 1.0f, ep7.D1, 0, 0, i7 != stVarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        st stVar = new st(context);
        this.K = stVar;
        stVar.e(R.drawable.filled_card_color, sc6.M0(2131742751, null), false);
        stVar.setBackground(pqb.Z(0, 285212671, 16, 16));
        g1f.b(stVar, 0.075f, 1.5f);
        stVar.setVisibility(8);
        this.I.addView(stVar, i2, que.q(0, 56, 1.0f, ep7.D1, 0, 0, 11, 0));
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
                this.f[i8].addView(frameLayout, que.r(-1, ep7.Z1, ep7.D1));
                de0 de0Var2 = new de0(context);
                this.M = de0Var2;
                de0Var2.setRoundRadius(gl.M(41.0f));
                frameLayout.addView(de0Var2, que.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new s76(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(gl.o());
                this.r[i8].setSingleLine();
                s76 s76Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                s76Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], que.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i8] = new s76(context, null);
                this.E[i8].setTextColor(pqb.v0(pqb.j5, kqbVar));
                this.E[i8].setTextSize(1, 14.0f);
                nrb.G(this.E[i8], pqb.Xc, kqbVar);
                this.E[i8].setLineSpacing(gl.M(2.0f), 1.0f);
                this.E[i8].setDisablePaddingsOffsetY(true);
                this.E[i8].setSingleLine();
                this.E[i8].setGravity(17);
                this.E[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i8], que.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                jwa jwaVar = new jwa(context, kqbVar);
                this.N = jwaVar;
                this.f[i8].addView(jwaVar, que.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = que.d(-1, -2.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new s76(context, null);
                s76[] s76VarArr = this.r;
                if (i8 == 3) {
                    s76VarArr[i8].setTextColor(-1);
                } else {
                    s76VarArr[i8].setTextColor(pqb.v0(pqb.j5, kqbVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(gl.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], que.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, que.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, que.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i8] = new s76(context, null);
                    s76[] s76VarArr2 = this.E;
                    if (i8 == 3) {
                        s76VarArr2[i8].setTextColor(pqb.p1(0.75f, -1));
                    } else {
                        s76VarArr2[i8].setTextColor(pqb.v0(pqb.j5, kqbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    nrb.G(this.E[i8], pqb.Xc, kqbVar);
                    this.E[i8].setLineSpacing(gl.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i8], que.e(-2, -2, 17));
                    this.y.addView(this.P, que.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    LinearLayout.LayoutParams t = que.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.E[i8] = new s76(context, null);
                    s76[] s76VarArr3 = this.E;
                    if (i8 == 3) {
                        s76VarArr3[i8].setTextColor(pqb.p1(0.75f, -1));
                    } else {
                        s76VarArr3[i8].setTextColor(pqb.v0(pqb.j5, kqbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    nrb.G(this.E[i8], pqb.Xc, kqbVar);
                    this.E[i8].setLineSpacing(gl.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    s76 s76Var3 = this.E[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    LinearLayout.LayoutParams t2 = que.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(s76Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.c0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = gl.M(f3);
                this.G[i8] = new gx4(context);
                this.G[i8].setVisibility(8);
                this.G[i8].setPadding(gl.M(30.0f), gl.M(2.0f), gl.M(30.0f), gl.M(2.0f));
                if (i8 == 0) {
                    this.H = this.G[i8].getTextPaint();
                }
                this.f[i8].addView(this.G[i8], que.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.I, que.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = que.d(-1, -2.0f, ep7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, que.d(ep7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        zwa zwaVar = new zwa(context);
        this.c = zwaVar;
        addView(zwaVar, que.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(pqb.K(gl.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        g1f.a(imageView);
        addView(imageView, que.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new ol3(runnable, (byte) 7));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(pqb.f0(553648127, 1, -1));
        g1f.a(imageView2);
        if (ttaVar != null) {
            addView(imageView2, que.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(ttaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(sc6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(pqb.f0(553648127, 1, -1));
        g1f.a(imageView3);
        addView(imageView3, que.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        qy4 qy4Var = new qy4(context);
        this.n = qy4Var;
        qy4Var.b(sc6.M0(2131749691, null), true);
        sy4 sy4Var = qy4Var.a;
        if (sy4Var.w == null) {
            m2b m2bVar = new m2b(2, 12);
            sy4Var.w = m2bVar;
            m2bVar.h = 5.0f;
        }
        sy4Var.g();
        qy4Var.setScaleX(1.2f);
        qy4Var.setScaleY(1.2f);
        addView(qy4Var, que.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        qy4Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new dxa(this, (byte) 1));
        this.B0.addListener(new exa(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(t43.g);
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
                i2 = en2.k(en2.o(en2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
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
            return en2.k(en2.o(en2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = en2.k(en2.o(en2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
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
        return en2.k(en2.o(en2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = en2.f(this.z0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        tl[] tlVarArr = this.x0;
        tlVarArr[1].k(Integer.valueOf(f5));
        jta.a(canvas, 0, tlVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0318  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(mwa mwaVar) {
        View[] viewArr;
        s76[] s76VarArr;
        float a;
        int i;
        boolean z;
        this.b0 = mwaVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = mwaVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? mwaVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? mwaVar.a(1) : 0.0f);
        ImageView imageView = this.Q;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || mwaVar.b != 2) && (stargiftattributebackdropArr[1] == null || mwaVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.T;
        float a3 = mwaVar.a(0);
        byte b = mwaVar.b;
        float U1 = gl.U1(false, z2, a3);
        ImageView imageView2 = this.S;
        imageView2.setAlpha(U1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.U;
        int i3 = -1;
        kqb kqbVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.U = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(pqb.f0(553648127, 1, -1));
            } else {
                nrb.s(imageView2, pqb.J5, kqbVar, PorterDuff.Mode.SRC_IN);
                int i4 = pqb.i6;
                hf0 f0 = pqb.f0(pqb.v0(i4, kqbVar), 1, -1);
                jrb M = nrb.M(i4);
                imageView2.setBackground(f0);
                nrb.j(imageView2, f0, null, M, kqbVar);
            }
        }
        if (!this.k0) {
            float U12 = gl.U1(false, this.O, mwaVar.a(0));
            TextView textView = this.P;
            textView.setAlpha(U12);
            textView.setScaleX(gl.S1(0.4f, this.O ? 1.0f : 0.4f, mwaVar.a(0)));
            textView.setScaleY(gl.S1(0.4f, this.O ? 1.0f : 0.4f, mwaVar.a(0)));
            textView.setVisibility(!this.O ? 8 : b == 0 ? 0 : 4);
        }
        int v0 = pqb.v0(pqb.j5, kqbVar);
        int i5 = 0;
        while (true) {
            s76VarArr = this.E;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? v0 : i3);
            s76 s76Var = s76VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? v0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = en2.f(this.z0, i6, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            s76Var.setTextColor(i);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (stargiftattributebackdrop4 != null) {
                z = (gl.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == gl.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, gl.M(18.0f));
                    layoutParamsArr[i5].topMargin = gl.M(184.0f);
                }
            } else {
                z = (gl.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == gl.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, gl.M(3.0f));
                    layoutParamsArr[i5].topMargin = gl.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
            layoutParamsArr2[i5].topMargin = gl.M((i5 == 1 ? 7.33f : stargiftattributebackdropArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    s76VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = gl.M(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(pqb.b0(M2, stargiftattributebackdrop5 == null ? 553648127 : en2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        s76 s76Var2 = s76VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            v0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        s76Var2.setTextColor(v0);
        de0[] de0VarArr = this.d;
        de0 de0Var = de0VarArr[0];
        mwa mwaVar2 = this.b0;
        de0Var.setAlpha(Math.max((mwaVar2.b(0) && mwaVar2.b(2)) ? 1.0f : Math.max(mwaVar2.a(0), mwaVar2.a(2)), this.b0.a(3)));
        de0VarArr[1].setAlpha((1.0f - this.z0) * mwaVar.a(1));
        de0VarArr[2].setAlpha(mwaVar.a(1) * this.z0);
        float S1 = gl.S1(1.0f, this.n0, mwaVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(S1);
        frameLayout.setScaleY(gl.S1(1.0f, this.n0, mwaVar.a(2)));
        frameLayout.setTranslationX(mwaVar.a(2) * this.l0);
        frameLayout.setTranslationY((mwaVar.a(2) * this.m0) + (mwaVar.a(1) * gl.M(16.0f)));
        View view = viewArr[2];
        byte b2 = mwaVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.g0 || !this.b0.b(0)) ? 8 : 0;
            qy4 qy4Var = this.n;
            qy4Var.setVisibility(i7);
            qy4Var.setAlpha(this.b0.a(0));
            int i8 = mwaVar.a(4) <= 0.0f ? 8 : 0;
            jwa jwaVar = this.N;
            jwaVar.setVisibility(i8);
            jwaVar.setAlpha(mwaVar.a(4));
            invalidate();
        }
        a = (1.0f - mwaVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.g0) {
        }
        qy4 qy4Var2 = this.n;
        qy4Var2.setVisibility(i7);
        qy4Var2.setAlpha(this.b0.a(0));
        if (mwaVar.a(4) <= 0.0f) {
        }
        jwa jwaVar2 = this.N;
        jwaVar2.setVisibility(i8);
        jwaVar2.setAlpha(mwaVar.a(4));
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
        gxa gxaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        zwa zwaVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = gl.M(80.0f) + gl.V1(this.b0.a(1), gl.M(8.0f), gl.M(24.0f));
        mwa mwaVar = this.b0;
        float max = ((mwaVar.b(0) && mwaVar.b(2)) || (mwaVar.b(2) && mwaVar.b(3)) || (mwaVar.b(3) && mwaVar.b(0))) ? 1.0f : Math.max(mwaVar.a(0), Math.max(mwaVar.a(2), mwaVar.a(3)));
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
                iArr6[i2] = en2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        zwa zwaVar2 = this.c;
        if (zwaVar2.s == null && zwaVar2.w == null && zwaVar2.x == null) {
            gxaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            zwaVar = zwaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            twa twaVar = zwaVar2.s;
            float f10 = zwaVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            gxaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            zwaVar2.a(canvas2, twaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            zwaVar2.a(canvas2, zwaVar2.w, zwaVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            zwaVar2.a(canvas2, zwaVar2.x, zwaVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            zwaVar = zwaVar2;
            gxaVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            mwa mwaVar2 = gxaVar.b0;
            float max2 = (mwaVar2.b(0) && mwaVar2.b(3)) ? 1.0f : Math.max(mwaVar2.a(0), mwaVar2.a(3));
            tl[] tlVarArr = gxaVar.x0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                tlVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                jta.a(canvas, 0, tlVarArr[0], gxaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (gxaVar.b0.a(2) > f7) {
                canvas.save();
                tlVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = gl.P;
                LinearLayout[] linearLayoutArr = gxaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = gxaVar.L;
                float x2 = frameLayout.getX() + x;
                de0 de0Var = gxaVar.M;
                rectF.set(de0Var.getX() + x2, de0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), de0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + de0Var.getWidth(), de0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + de0Var.getHeight());
                jta.c(canvas, tlVarArr[0], gxaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, gxaVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                st[] stVarArr = gxaVar.J;
                if (i4 > stVarArr.length) {
                    break;
                }
                st stVar = i4 < stVarArr.length ? stVarArr[i4] : gxaVar.K;
                int[] iArr10 = iArr2;
                if (pqb.F1(stVar.getBackground(), iArr10[Utilities.j(Math.round((((stVar.getWidth() / f8) + stVar.getX()) / gxaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    stVar.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = gxaVar.w;
            if (textView != null && gxaVar.x != i5) {
                gxaVar.x = i5;
                textView.setTextColor(i5);
                pqb.F1(textView.getBackground(), i6, false);
            }
            if (zwaVar.s != null || zwaVar.w != null || zwaVar.x != null) {
                gxaVar.E[0].setTextColor(i5);
            }
            if (gxaVar.b0.a(2) > f7) {
                if (gxaVar.D0 == null) {
                    gxaVar.D0 = new m2b(i, 12);
                }
                FrameLayout frameLayout2 = gxaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = gxaVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                gxaVar.D0.g(rectF2);
                gxaVar.D0.d();
                gxaVar.D0.a(canvas2, pqb.p1(gxaVar.b0.a(2), -1));
                gxaVar.invalidate();
            }
        }
        if (gxaVar.b0.a(1) > f7) {
            gxaVar.c(f4, f3, gxaVar.getWidth(), gxaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, gl.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
        nj resellAmount;
        boolean z4;
        char c;
        boolean z5;
        int i2;
        int i3;
        this.O = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        drb drbVar = this.I;
        s76[] s76VarArr = this.E;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) wza.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) wza.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            s76VarArr[0].setTextSize(1, 13.0f);
            drbVar.setVisibility(z6 ? 0 : 8);
            st[] stVarArr = this.J;
            stVarArr[2].setVisibility(0);
            if (z6) {
                st stVar = stVarArr[1];
                if (z3) {
                    i2 = R.drawable.filled_crown_off;
                    i3 = 2131750375;
                } else {
                    i2 = R.drawable.filled_crown_on;
                    i3 = 2131750378;
                }
                stVar.e(i2, sc6.M0(i3, null), false);
            }
            CharSequence charSequence = this.h0;
            float f = 1.0f;
            TextView textView = this.P;
            if (charSequence != null) {
                this.O = true;
                textView.setText(charSequence);
                int M = gl.M(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(pqb.b0(M, en2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !kxa.E1(pdc.t0, starGift)) {
                this.O = true;
                boolean n = ev7.n(starGift);
                oj ojVar = oj.b;
                if (n && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(ojVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? ojVar : oj.a);
                }
                char c2 = 2;
                oj ojVar2 = resellAmount.a;
                boolean z8 = false;
                textView.setText(b2b.s1(sc6.V(null, null, 2131749618, b2b.W0(ojVar2 == ojVar, "⭐️ " + ((Object) b2b.G0(resellAmount.q(), 1.0f, ',')), resellAmount.a == ojVar ? 1.3f : 1.13f, null)), ojVar2 == ojVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(pqb.b0(gl.M(12.0f), en2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (kxa.G1(pdc.t0, fg3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new cxa(this, (byte) 1));
                    g1f.a(textView);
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
                st stVar2 = stVarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                stVar2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    stVarArr[c].e(R.drawable.filled_share, sc6.M0(2131750391, null), z9);
                    stVarArr[c].setOnClickListener(this.V);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.W;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        stVarArr[c].e(R.drawable.filled_gift_sell_off, sc6.M0(2131750385, null), z10);
                        stVarArr[c].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        stVarArr[c].e(R.drawable.filled_gift_sell_on, sc6.M0(2131750399, null), z11);
                        stVarArr[c].setOnClickListener(onClickListener);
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
            st stVar22 = stVarArr[1];
            if (!z) {
                f = 0.5f;
            }
            stVar22.setAlpha(f);
            if (z) {
            }
            this.g0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i = z5;
        } else {
            i = 0;
            stargiftattributebackdropArr[0] = null;
            s76VarArr[0].setTextSize(1, 14.0f);
            this.g0 = false;
            drbVar.setVisibility(8);
        }
        e(i, stargiftattributebackdropArr[i]);
        b2b.e1(this.d[i].getImageReceiver(), starGift, ep7.p2);
        this.e[i] = (TL_stars.starGiftAttributeModel) wza.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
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
            return linearLayoutArr[0].getMeasuredHeight() + gl.M(160.0f) + gl.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + gl.M(160.0f) + gl.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(2)) {
            M = gl.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.b0.d(3)) {
                if (!this.b0.d(4)) {
                    return 0;
                }
                jwa jwaVar = this.N;
                return jwaVar.getMeasuredHeight() > 0 ? jwaVar.getMeasuredHeight() : gl.M(550.0f);
            }
            M = gl.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        int M = gl.M(160.0f) + gl.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.b0.a(4) * (this.N.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : gl.M(550.0f))) + (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + gl.M(160.0f) + gl.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f))) + (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + gl.M(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + gl.M(160.0f) + gl.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f))) + (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        float f = this.z0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        return f > 0.5f ? stargiftattributebackdropArr[2] : stargiftattributebackdropArr[1];
    }

    public de0 getUpgradeImageView() {
        float f = this.z0;
        de0[] de0VarArr = this.d;
        return f > 0.5f ? de0VarArr[2] : de0VarArr[1];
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
        gx4 gx4Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        s76[] s76VarArr = this.E;
        s76 s76Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                s76Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    s76VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                s76Var.setText(spannableStringBuilder2);
                s76Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    s76VarArr[i].setVisibility(8);
                }
            }
            gx4[] gx4VarArr = this.G;
            gx4Var = gx4VarArr[i];
            if (gx4Var == null) {
                gx4Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                gx4VarArr[i].setUser(tLObject);
                gx4VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        s76VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            s76VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        s76Var.setVisibility(8);
        textView.setVisibility(8);
        gx4[] gx4VarArr2 = this.G;
        gx4Var = gx4VarArr2[i];
        if (gx4Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        drb drbVar = this.I;
        drbVar.setVisibility(0);
        st[] stVarArr = this.J;
        stVarArr[0].setAlpha(1.0f);
        stVarArr[0].e(R.drawable.filled_gift_send, sc6.M0(2131750386, null), false);
        stVarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        st stVar = this.K;
        stVar.setVisibility(i);
        stVar.setOnClickListener(onClickListener2);
        stVarArr[1].e(R.drawable.filled_crown_on, sc6.M0(2131750378, null), false);
        stVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) stVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        stVarArr[2].setVisibility(8);
        drbVar.requestLayout();
    }

    public final void l() {
        s76[] s76VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        s76 s76Var;
        int i;
        s76[] s76VarArr2 = this.r;
        if (s76VarArr2 == null || (s76VarArr = this.E) == null || (stargiftattributebackdropArr = this.c0) == null) {
            return;
        }
        int v0 = pqb.v0(pqb.j5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            s76 s76Var2 = s76VarArr2[i2];
            if (s76Var2 != null && s76VarArr[i2] != null) {
                s76Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? v0 : -1);
                s76 s76Var3 = s76VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? v0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = en2.f(this.z0, i3, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                s76Var3.setTextColor(i);
            }
        }
        if (s76VarArr.length <= 2 || (s76Var = s76VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            v0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        s76Var.setTextColor(v0);
    }

    public final void m() {
        boolean z = this.j0;
        st[] stVarArr = this.J;
        if (z || this.i0) {
            stVarArr[0].setAlpha(1.0f);
            stVarArr[0].e(R.drawable.filled_gift_send, sc6.M0(2131750386, null), false);
            return;
        }
        stVarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new fn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) sc6.M0(2131750386, null));
        stVarArr[0].e(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.n0 = gl.O(33.33f) / gl.O(160.0f);
        float f = -this.b.getLeft();
        s76[] s76VarArr = this.r;
        this.l0 = ((((Math.min(s76VarArr[2].getPaint().measureText(s76VarArr[2].getText().toString()), s76VarArr[2].getWidth()) + s76VarArr[2].getWidth()) / 2.0f) + (s76VarArr[2].getX() + f)) + gl.M(24.0f)) - (gl.M(126.67f) / 2.0f);
        this.m0 = (gl.M(124.0f) + (-r0.getTop())) - (gl.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tl[] tlVarArr = this.x0;
        tlVarArr[0].a();
        tlVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tl[] tlVarArr = this.x0;
        tlVarArr[0].b();
        tlVarArr[1].b();
        gl.r(this.p0);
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

    public void setPreviewAttributes(ota otaVar) {
        mwa mwaVar = this.b0;
        if (mwaVar != null && mwaVar.b == 1 && isAttachedToWindow()) {
            gl.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            de0[] de0VarArr = this.d;
            j49 y = de0VarArr[2 - i].getImageReceiver().y();
            j49 y2 = de0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.O(false, y.o());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = otaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, otaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = otaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            b2b.d1(de0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, ep7.p2);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new dxa(this, (byte) 0));
            this.o0.addListener(new exa(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(t43.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new ge0(wza.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new ge0(wza.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new ge0(wza.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.d0.b();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        de0[] de0VarArr = this.d;
        b2b.d1(de0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, ep7.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        b2b.d1(de0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, ep7.p2);
        epa epaVar = this.p0;
        gl.r(epaVar);
        gl.e3(epaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(nj njVar) {
        boolean l = njVar.l();
        oj ojVar = njVar.a;
        this.O = !l;
        s76[] s76VarArr = this.E;
        TextView textView = this.P;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).setListener(new exa(this, (byte) 2)).setListener(new exa(this, (byte) 1)).start();
            s76VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(t43Var).start();
        } else {
            oj ojVar2 = oj.b;
            textView.setText(b2b.s1(sc6.V(null, null, 2131749618, b2b.W0(ojVar == ojVar2, "⭐️ " + ((Object) b2b.G0(njVar.q(), 1.0f, ',')), ojVar == ojVar2 ? 1.3f : 0.9f, null)), ojVar == ojVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(pqb.b0(gl.M(12.0f), en2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            t43 t43Var2 = t43.h;
            duration2.setInterpolator(t43Var2).setListener(new exa(this, (byte) 0)).start();
            s76VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(t43Var2).start();
        }
        boolean z = this.O;
        st[] stVarArr = this.J;
        if (z) {
            stVarArr[2].e(R.drawable.filled_gift_sell_off, sc6.M0(2131750385, null), true);
        } else {
            stVarArr[2].e(R.drawable.filled_gift_sell_on, sc6.M0(2131750399, null), true);
        }
        stVarArr[2].setOnClickListener(this.W);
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
        st stVar = this.J[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742744;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742752;
        }
        stVar.e(i, sc6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.J[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = cec.r((TLRPC.User) tLObject);
            H = sc6.M0(2131747545, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = fd2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? sc6.H(',', "Subscribers", i) : sc6.M0(2131751347, null) : i > 1 ? sc6.H(',', "Members", i) : sc6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(tLObject);
        this.M.g(tLObject, rb0Var);
        this.r[2].setText(str);
        this.E[2].setText(H);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
