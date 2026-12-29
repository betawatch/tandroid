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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class r4b extends FrameLayout {
    public final psc[] A0;
    public final an[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final od6[] H;
    public w9b H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final i35[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final mme L;
    public final r89[] M;
    public final r89 N;
    public final FrameLayout O;
    public final cg0 P;
    public final u3b Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final ule a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final k4b c;
    public final View.OnClickListener c0;
    public final cg0[] d;
    public final View.OnClickListener d0;
    public final lsc[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public x3b f0;
    public final jsc[] g0;
    public final FrameLayout.LayoutParams[] h;
    public fg0 h0;
    public fg0 i0;
    public fg0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final r45 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final od6[] r;
    public float r0;
    public final od6 s;
    public ValueAnimator s0;
    public final qwa t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public r4b(Context context, ule uleVar, Runnable runnable, View.OnClickListener onClickListener, b1b b1bVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new cg0[5];
        this.e = new lsc[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new od6[5];
        this.H = new od6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new i35[5];
        this.f0 = new x3b(0, 0);
        this.g0 = new jsc[3];
        this.t0 = new qwa((Object) this, (byte) 10);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i2 = 1;
        this.z0 = new Paint(1);
        int i3 = 2;
        this.A0 = new psc[2];
        this.B0 = new an[2];
        int i4 = 0;
        while (true) {
            Paint[] paintArr = this.u0;
            if (i4 >= paintArr.length) {
                break;
            }
            paintArr[i4] = new Paint(1);
            i4++;
        }
        int i5 = 0;
        while (true) {
            an[] anVarArr = this.B0;
            f = 28.0f;
            if (i5 >= anVarArr.length) {
                break;
            }
            anVarArr[i5] = new an(nm.M(28.0f), this);
            i5++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = uleVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            cg0[] cg0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= cg0VarArr.length) {
                break;
            }
            cg0VarArr[i6] = new bz4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i6], euh.e(-1, -1, ex7.D1));
            cg0 cg0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            cg0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        od6 od6Var = new od6(context, null);
        this.s = od6Var;
        od6Var.setTextSize(1, 12.0f);
        od6Var.setGravity(17);
        ane.X(od6Var, yle.A6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new n4b(this, (byte) 0));
        u0i.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        u0i.a(textView2);
        mme mmeVar = new mme((byte) 19, context, this);
        this.L = mmeVar;
        mmeVar.setOrientation(0);
        this.M = new r89[3];
        int i7 = 0;
        while (true) {
            r89[] r89VarArr = this.M;
            if (i7 >= r89VarArr.length) {
                break;
            }
            r89VarArr[i7] = new r89(context);
            if (i7 == 0) {
                i = i2;
                this.M[i7].a(R.drawable.filled_gift_send, fj6.M0(2131750313, null), false);
                this.M[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.M[i7].a(R.drawable.filled_crown_on, fj6.M0(2131750305, null), false);
                this.M[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.M[i7].a(R.drawable.filled_share, fj6.M0(2131750318, null), false);
                this.M[i7].setOnClickListener(onClickListener4);
            }
            this.M[i7].setBackground(yle.X(0, 285212671, 16, 16));
            u0i.b(this.M[i7], 0.075f, 1.5f);
            mme mmeVar2 = this.L;
            r89[] r89VarArr2 = this.M;
            mmeVar2.addView(r89VarArr2[i7], euh.q(0, 56, 1.0f, ex7.D1, 0, 0, i7 != r89VarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        r89 r89Var = new r89(context);
        this.N = r89Var;
        r89Var.a(R.drawable.filled_card_color, fj6.M0(2131742516, null), false);
        r89Var.setBackground(yle.X(0, 285212671, 16, 16));
        u0i.b(r89Var, 0.075f, 1.5f);
        r89Var.setVisibility(8);
        this.L.addView(r89Var, i2, euh.q(0, 56, 1.0f, ex7.D1, 0, 0, 11, 0));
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
                this.O = frameLayout;
                this.f[i8].addView(frameLayout, euh.r(-1, ex7.Z1, ex7.D1));
                cg0 cg0Var2 = new cg0(context);
                this.P = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(41.0f));
                frameLayout.addView(cg0Var2, euh.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new od6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(nm.o());
                this.r[i8].setSingleLine();
                od6 od6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                od6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], euh.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i8] = new od6(context, null);
                this.H[i8].setTextColor(yle.u0(yle.d5, uleVar));
                this.H[i8].setTextSize(1, 14.0f);
                ane.G(this.H[i8], yle.Rc, uleVar);
                this.H[i8].setLineSpacing(nm.M(2.0f), 1.0f);
                this.H[i8].setDisablePaddingsOffsetY(true);
                this.H[i8].setSingleLine();
                this.H[i8].setGravity(17);
                this.H[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i8], euh.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                u3b u3bVar = new u3b(context, uleVar);
                this.Q = u3bVar;
                this.f[i8].addView(u3bVar, euh.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = euh.d(-1, -2.0f, ex7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new od6(context, null);
                od6[] od6VarArr = this.r;
                if (i8 == 3) {
                    od6VarArr[i8].setTextColor(-1);
                } else {
                    od6VarArr[i8].setTextColor(yle.u0(yle.d5, uleVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(nm.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], euh.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, euh.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, euh.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i8] = new od6(context, null);
                    od6[] od6VarArr2 = this.H;
                    if (i8 == 3) {
                        od6VarArr2[i8].setTextColor(yle.q1(0.75f, -1));
                    } else {
                        od6VarArr2[i8].setTextColor(yle.u0(yle.d5, uleVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    ane.G(this.H[i8], yle.Rc, uleVar);
                    this.H[i8].setLineSpacing(nm.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i8], euh.e(-2, -2, 17));
                    this.y.addView(this.T, euh.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    LinearLayout.LayoutParams t = euh.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.H[i8] = new od6(context, null);
                    od6[] od6VarArr3 = this.H;
                    if (i8 == 3) {
                        od6VarArr3[i8].setTextColor(yle.q1(0.75f, -1));
                    } else {
                        od6VarArr3[i8].setTextColor(yle.u0(yle.d5, uleVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    ane.G(this.H[i8], yle.Rc, uleVar);
                    this.H[i8].setLineSpacing(nm.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    od6 od6Var3 = this.H[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    LinearLayout.LayoutParams t2 = euh.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(od6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.g0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = nm.M(f3);
                this.J[i8] = new i35(context);
                this.J[i8].setVisibility(8);
                this.J[i8].setPadding(nm.M(30.0f), nm.M(2.0f), nm.M(30.0f), nm.M(2.0f));
                if (i8 == 0) {
                    this.K = this.J[i8].getTextPaint();
                }
                this.f[i8].addView(this.J[i8], euh.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.L, euh.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = euh.d(-1, -2.0f, ex7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, euh.d(ex7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        k4b k4bVar = new k4b(context);
        this.c = k4bVar;
        addView(k4bVar, euh.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(yle.I(nm.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        u0i.a(imageView);
        addView(imageView, euh.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new ko3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(yle.d0(553648127, 1, -1));
        u0i.a(imageView2);
        if (b1bVar != null) {
            addView(imageView2, euh.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(b1bVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(fj6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(yle.d0(553648127, 1, -1));
        u0i.a(imageView3);
        addView(imageView3, euh.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        r45 r45Var = new r45(context);
        this.n = r45Var;
        r45Var.b(fj6.M0(2131749616, null), true);
        u45 u45Var = r45Var.a;
        if (u45Var.w == null) {
            w9b w9bVar = new w9b(2, 12);
            u45Var.w = w9bVar;
            w9bVar.h = 5.0f;
        }
        u45Var.g();
        r45Var.setScaleX(1.2f);
        r45Var.setScaleY(1.2f);
        addView(r45Var, euh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r45Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new o4b(this, (byte) 1));
        this.F0.addListener(new p4b(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(i63.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        jsc[] jscVarArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && jscVarArr[1] != null) {
                paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                jsc jscVar = jscVarArr[1];
                i2 = so2.l(so2.p(so2.f(0.25f, jscVar.edge_color | (-16777216), jscVar.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.D0 <= 0.0f || jscVarArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            jsc jscVar2 = jscVarArr[2];
            return so2.l(so2.p(so2.f(0.25f, jscVar2.edge_color | (-16777216), jscVar2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && jscVarArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            jsc jscVar3 = jscVarArr[2];
            i2 = so2.l(so2.p(so2.f(0.25f, jscVar3.edge_color | (-16777216), jscVar3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.D0 >= 1.0f || jscVarArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        jsc jscVar4 = jscVarArr[1];
        return so2.l(so2.p(so2.f(0.25f, jscVar4.edge_color | (-16777216), jscVar4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        jsc[] jscVarArr = this.g0;
        jsc jscVar = jscVarArr[1];
        int i = jscVar == null ? 0 : jscVar.pattern_color | (-16777216);
        jsc jscVar2 = jscVarArr[2];
        int f5 = so2.f(this.D0, i, jscVar2 != null ? jscVar2.pattern_color | (-16777216) : 0);
        an[] anVarArr = this.B0;
        anVarArr[1].k(Integer.valueOf(f5));
        s0b.a(canvas, 0, anVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(x3b x3bVar) {
        View[] viewArr;
        float f;
        od6[] od6VarArr;
        float a;
        int i;
        boolean z;
        this.f0 = x3bVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = x3bVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        jsc[] jscVarArr = this.g0;
        float max = Math.max(jscVarArr[0] != null ? x3bVar.a(2) : 0.0f, jscVarArr[1] != null ? x3bVar.a(1) : 0.0f);
        ImageView imageView = this.U;
        imageView.setAlpha(max);
        imageView.setVisibility(((jscVarArr[0] == null || x3bVar.b != 2) && (jscVarArr[1] == null || x3bVar.b != 1)) ? 8 : 0);
        boolean z2 = jscVarArr[0] != null || this.a0;
        float a3 = x3bVar.a(0);
        byte b = x3bVar.b;
        float X1 = nm.X1(false, z2, a3);
        ImageView imageView2 = this.W;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = jscVarArr[0] != null;
        Boolean bool = this.b0;
        int i3 = -1;
        ule uleVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.b0 = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(yle.d0(553648127, 1, -1));
            } else {
                ane.s(imageView2, yle.D5, uleVar, PorterDuff.Mode.SRC_IN);
                int i4 = yle.c6;
                qw9 d0 = yle.d0(yle.u0(i4, uleVar), 1, -1);
                wme M = ane.M(i4);
                imageView2.setBackground(d0);
                ane.j(imageView2, d0, null, M, uleVar);
            }
        }
        if (this.o0) {
            f = 1.0f;
        } else {
            float X12 = nm.X1(false, this.R, x3bVar.a(0));
            TextView textView = this.T;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(nm.V1(0.4f, this.R ? 1.0f : 0.4f, x3bVar.a(0)));
            textView.setScaleY(nm.V1(0.4f, this.R ? 1.0f : 0.4f, x3bVar.a(0)));
            textView.setVisibility(!this.R ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = yle.u0(yle.d5, uleVar);
        int i5 = 0;
        while (true) {
            od6VarArr = this.H;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(jscVarArr[Math.min(1, i5)] == null ? u0 : i3);
            od6 od6Var = od6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                jsc jscVar = jscVarArr[i5];
                i = jscVar == null ? u0 : jscVar.text_color | (-16777216);
            } else {
                jsc jscVar2 = jscVarArr[1];
                int i6 = jscVar2 == null ? u0 : jscVar2.text_color | (-16777216);
                jsc jscVar3 = jscVarArr[2];
                i = so2.f(this.D0, i6, jscVar3 == null ? u0 : jscVar3.text_color | (-16777216));
            }
            od6Var.setTextColor(i);
            jsc jscVar4 = jscVarArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (jscVar4 != null) {
                z = (nm.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == nm.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, nm.M(18.0f));
                    layoutParamsArr[i5].topMargin = nm.M(184.0f);
                }
            } else {
                z = (nm.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == nm.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, nm.M(3.0f));
                    layoutParamsArr[i5].topMargin = nm.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
            layoutParamsArr2[i5].topMargin = nm.M((i5 == 1 ? 7.33f : jscVarArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    od6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = nm.M(24.0f);
        jsc jscVar5 = jscVarArr[0];
        this.w.setBackground(yle.Z(M2, jscVar5 == null ? 553648127 : so2.f(0.25f, jscVar5.edge_color | (-16777216), jscVar5.pattern_color | (-16777216))));
        od6 od6Var2 = od6VarArr[2];
        jsc jscVar6 = jscVarArr[0];
        if (jscVar6 != null) {
            u0 = jscVar6.text_color | (-16777216);
        }
        od6Var2.setTextColor(u0);
        cg0[] cg0VarArr = this.d;
        cg0 cg0Var = cg0VarArr[0];
        x3b x3bVar2 = this.f0;
        cg0Var.setAlpha(Math.max((x3bVar2.b(0) && x3bVar2.b(2)) ? f : Math.max(x3bVar2.a(0), x3bVar2.a(2)), this.f0.a(3)));
        cg0VarArr[1].setAlpha((f - this.D0) * x3bVar.a(1));
        cg0VarArr[2].setAlpha(x3bVar.a(1) * this.D0);
        float f2 = this.S ? 0.9f : f;
        float V1 = nm.V1(f2, this.r0, x3bVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(nm.V1(f2, this.r0, x3bVar.a(2)));
        frameLayout.setTranslationX(x3bVar.a(2) * this.p0);
        frameLayout.setTranslationY((x3bVar.a(2) * this.q0) + (x3bVar.a(1) * nm.M(16.0f)));
        View view = viewArr[2];
        byte b2 = x3bVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.k0 || !this.f0.b(0)) ? 8 : 0;
            r45 r45Var = this.n;
            r45Var.setVisibility(i7);
            r45Var.setAlpha(this.f0.a(0));
            int i8 = x3bVar.a(4) <= 0.0f ? 8 : 0;
            u3b u3bVar = this.Q;
            u3bVar.setVisibility(i8);
            u3bVar.setAlpha(x3bVar.a(4));
            invalidate();
        }
        a = (f - x3bVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.k0) {
        }
        r45 r45Var2 = this.n;
        r45Var2.setVisibility(i7);
        r45Var2.setAlpha(this.f0.a(0));
        if (x3bVar.a(4) <= 0.0f) {
        }
        u3b u3bVar2 = this.Q;
        u3bVar2.setVisibility(i8);
        u3bVar2.setAlpha(x3bVar.a(4));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        jsc[] jscVarArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        r4b r4bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        k4b k4bVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = nm.M(80.0f) + nm.Y1(this.f0.a(1), nm.M(8.0f), nm.M(24.0f));
        x3b x3bVar = this.f0;
        float max = ((x3bVar.b(0) && x3bVar.b(2)) || (x3bVar.b(2) && x3bVar.b(3)) || (x3bVar.b(3) && x3bVar.b(0))) ? 1.0f : Math.max(x3bVar.a(0), Math.max(x3bVar.a(2), x3bVar.a(3)));
        jsc[] jscVarArr2 = this.g0;
        if (max <= 0.0f || jscVarArr2[0] == null) {
            jscVarArr = jscVarArr2;
        } else {
            if (this.x0 == null || this.f0.a(2) < 1.0f) {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                jscVarArr = jscVarArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                jscVarArr = jscVarArr2;
            }
            if (this.x0 != null && this.f0.a(2) > 0.0f) {
                int a = (int) (this.f0.a(2) * 255.0f);
                Paint paint = this.z0;
                paint.setAlpha(a);
                Matrix matrix = this.y0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.x0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        }
        if (this.f0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        jsc jscVar = jscVarArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (jscVar != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                jsc jscVar2 = jscVarArr[0];
                iArr5[i2] = jscVar2.text_color | (-16777216);
                iArr6[i2] = so2.f(0.25f, jscVar2.edge_color | (-16777216), jscVar2.pattern_color | (-16777216));
                iArr4[i2] = jscVarArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        k4b k4bVar2 = this.c;
        if (k4bVar2.s == null && k4bVar2.w == null && k4bVar2.x == null) {
            r4bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            k4bVar = k4bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            e4b e4bVar = k4bVar2.s;
            float f10 = k4bVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            r4bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            k4bVar2.a(canvas2, e4bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            k4bVar2.a(canvas2, k4bVar2.w, k4bVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            k4bVar2.a(canvas2, k4bVar2.x, k4bVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            k4bVar = k4bVar2;
            r4bVar.invalidate();
        }
        if (max > 0.0f && jscVarArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            x3b x3bVar2 = r4bVar.f0;
            float max2 = (x3bVar2.b(0) && x3bVar2.b(3)) ? 1.0f : Math.max(x3bVar2.a(0), x3bVar2.a(3));
            an[] anVarArr = r4bVar.B0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                anVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                s0b.a(canvas, 0, anVarArr[0], r4bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (r4bVar.f0.a(2) > f7) {
                canvas.save();
                anVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = nm.P;
                LinearLayout[] linearLayoutArr = r4bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = r4bVar.O;
                float x2 = frameLayout.getX() + x;
                cg0 cg0Var = r4bVar.P;
                rectF.set(cg0Var.getX() + x2, cg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), cg0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + cg0Var.getWidth(), cg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + cg0Var.getHeight());
                s0b.c(canvas, anVarArr[0], r4bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, r4bVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                r89[] r89VarArr = r4bVar.M;
                if (i4 > r89VarArr.length) {
                    break;
                }
                r89 r89Var = i4 < r89VarArr.length ? r89VarArr[i4] : r4bVar.N;
                int[] iArr10 = iArr2;
                if (yle.G1(r89Var.getBackground(), iArr10[Utilities.j(Math.round((((r89Var.getWidth() / f8) + r89Var.getX()) / r4bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    r89Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = r4bVar.w;
            if (textView != null && r4bVar.x != i5) {
                r4bVar.x = i5;
                textView.setTextColor(i5);
                yle.G1(textView.getBackground(), i6, false);
            }
            if (k4bVar.s != null || k4bVar.w != null || k4bVar.x != null) {
                r4bVar.H[0].setTextColor(i5);
            }
            if (r4bVar.f0.a(2) > f7) {
                if (r4bVar.H0 == null) {
                    r4bVar.H0 = new w9b(i, 12);
                }
                FrameLayout frameLayout2 = r4bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = r4bVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                r4bVar.H0.g(rectF2);
                r4bVar.H0.d();
                r4bVar.H0.a(canvas2, yle.q1(r4bVar.f0.a(2), -1));
                r4bVar.invalidate();
            }
        }
        if (r4bVar.f0.a(1) > f7) {
            r4bVar.c(f4, f3, r4bVar.getWidth(), r4bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, jsc jscVar) {
        if (jscVar == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(200.0f), new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, nm.M(168.0f), new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.x0 = radialGradient2;
            this.z0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.w0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.u0[i].setShader(radialGradientArr[i]);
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
        uk resellAmount;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        this.R = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        mme mmeVar = this.L;
        od6[] od6VarArr = this.H;
        jsc[] jscVarArr = this.g0;
        if (z7) {
            jscVarArr[0] = (jsc) h7b.i(starGift.attributes, jsc.class);
            g(0, (psc) h7b.i(starGift.attributes, psc.class), false);
            od6VarArr[0].setTextSize(1, 13.0f);
            mmeVar.setVisibility(z6 ? 0 : 8);
            r89[] r89VarArr = this.M;
            r89VarArr[2].setVisibility(0);
            if (z6) {
                r89 r89Var = r89VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750302;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750305;
                }
                r89Var.a(i3, fj6.M0(i4, null), false);
            }
            CharSequence charSequence = this.l0;
            float f = 1.0f;
            TextView textView = this.T;
            if (charSequence != null) {
                this.R = true;
                textView.setText(charSequence);
                int M = nm.M(12.0f);
                jsc jscVar = jscVarArr[0];
                textView.setBackground(yle.Z(M, so2.f(0.25f, jscVar.edge_color | (-16777216), jscVar.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !v4b.D1(t9f.w0, starGift)) {
                this.R = true;
                boolean p = v38.p(starGift);
                vk vkVar = vk.b;
                if (p && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(vkVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? vkVar : vk.a);
                }
                vk vkVar2 = resellAmount.a;
                i = 2;
                boolean z8 = false;
                textView.setText(l9b.B1(fj6.V(null, null, 2131749529, l9b.f1(vkVar2 == vkVar, "⭐️ " + ((Object) l9b.P0(resellAmount.q(), 1.0f, ',')), resellAmount.a == vkVar ? 1.3f : 1.13f, null)), vkVar2 == vkVar));
                jsc jscVar2 = jscVarArr[0];
                textView.setBackground(yle.Z(nm.M(12.0f), so2.f(0.25f, jscVar2.edge_color | (-16777216), jscVar2.pattern_color | (-16777216))));
                if (v4b.F1(t9f.w0, gj3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new n4b(this, (byte) 1));
                    u0i.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.n0 = z;
                m();
                r89 r89Var2 = r89VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                r89Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    r89VarArr[i].a(R.drawable.filled_share, fj6.M0(2131750318, null), z9);
                    r89VarArr[i].setOnClickListener(this.c0);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.d0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        r89VarArr[i].a(R.drawable.filled_gift_sell_off, fj6.M0(2131750312, null), z10);
                        r89VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        r89VarArr[i].a(R.drawable.filled_gift_sell_on, fj6.M0(2131750326, null), z11);
                        r89VarArr[i].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.k0 = starGift.crafted;
                this.n.a.e(jscVarArr[z5 ? 1 : 0], z5, true);
                i2 = z5;
            }
            z4 = false;
            i = 2;
            this.n0 = z;
            m();
            r89 r89Var22 = r89VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            r89Var22.setAlpha(f);
            if (z) {
            }
            this.k0 = starGift.crafted;
            this.n.a.e(jscVarArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            jscVarArr[0] = null;
            od6VarArr[0].setTextSize(1, 14.0f);
            this.k0 = false;
            mmeVar.setVisibility(8);
        }
        e(i2, jscVarArr[i2]);
        cg0[] cg0VarArr = this.d;
        l9b.n1(cg0VarArr[i2].getImageReceiver(), starGift, ex7.p2);
        if (this.S) {
            cg0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (lsc) h7b.i(starGift.attributes, lsc.class);
        d(this.f0);
    }

    public final void g(int i, psc pscVar, boolean z) {
        if (pscVar != null) {
            psc[] pscVarArr = this.A0;
            if (pscVarArr[i] != pscVar) {
                pscVarArr[i] = pscVar;
                this.B0[i].i(pscVar.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        jsc[] jscVarArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + nm.M(160.0f) + nm.M(jscVarArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + nm.M(160.0f) + nm.M(jscVarArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(2)) {
            M = nm.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.f0.d(3)) {
                if (!this.f0.d(4)) {
                    return 0;
                }
                u3b u3bVar = this.Q;
                return u3bVar.getMeasuredHeight() > 0 ? u3bVar.getMeasuredHeight() : nm.M(550.0f);
            }
            M = nm.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        jsc[] jscVarArr = this.g0;
        int M = nm.M(160.0f) + nm.M(jscVarArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.f0.a(4) * (this.Q.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : nm.M(550.0f))) + (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + nm.M(160.0f) + nm.M(jscVarArr[0] != null ? 24.0f : 10.0f))) + (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + nm.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + nm.M(160.0f) + nm.M(jscVarArr[1] != null ? 24.0f : 10.0f))) + (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public jsc getUpgradeBackdropAttribute() {
        float f = this.D0;
        jsc[] jscVarArr = this.g0;
        return f > 0.5f ? jscVarArr[2] : jscVarArr[1];
    }

    public cg0 getUpgradeImageView() {
        float f = this.D0;
        cg0[] cg0VarArr = this.d;
        return f > 0.5f ? cg0VarArr[2] : cg0VarArr[1];
    }

    public lsc getUpgradeImageViewAttribute() {
        float f = this.D0;
        lsc[] lscVarArr = this.e;
        return f > 0.5f ? lscVarArr[2] : lscVarArr[1];
    }

    public psc getUpgradePatternAttribute() {
        return this.A0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        i35 i35Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        od6[] od6VarArr = this.H;
        od6 od6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                od6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    od6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                od6Var.setText(spannableStringBuilder2);
                od6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    od6VarArr[i].setVisibility(8);
                }
            }
            i35[] i35VarArr = this.J;
            i35Var = i35VarArr[i];
            if (i35Var == null) {
                i35Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                i35VarArr[i].setUser(tLObject);
                i35VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        od6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            od6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        od6Var.setVisibility(8);
        textView.setVisibility(8);
        i35[] i35VarArr2 = this.J;
        i35Var = i35VarArr2[i];
        if (i35Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        mme mmeVar = this.L;
        mmeVar.setVisibility(0);
        r89[] r89VarArr = this.M;
        r89VarArr[0].setAlpha(1.0f);
        r89VarArr[0].a(R.drawable.filled_gift_send, fj6.M0(2131750313, null), false);
        r89VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        r89 r89Var = this.N;
        r89Var.setVisibility(i);
        r89Var.setOnClickListener(onClickListener2);
        r89VarArr[1].a(R.drawable.filled_crown_on, fj6.M0(2131750305, null), false);
        r89VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) r89VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        r89VarArr[2].setVisibility(8);
        mmeVar.requestLayout();
    }

    public final void l() {
        od6[] od6VarArr;
        jsc[] jscVarArr;
        od6 od6Var;
        int i;
        od6[] od6VarArr2 = this.r;
        if (od6VarArr2 == null || (od6VarArr = this.H) == null || (jscVarArr = this.g0) == null) {
            return;
        }
        int u0 = yle.u0(yle.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            od6 od6Var2 = od6VarArr2[i2];
            if (od6Var2 != null && od6VarArr[i2] != null) {
                od6Var2.setTextColor(jscVarArr[Math.min(1, i2)] == null ? u0 : -1);
                od6 od6Var3 = od6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    jsc jscVar = jscVarArr[i2];
                    i = jscVar == null ? u0 : (-16777216) | jscVar.text_color;
                } else {
                    jsc jscVar2 = jscVarArr[1];
                    int i3 = jscVar2 == null ? u0 : jscVar2.text_color | (-16777216);
                    jsc jscVar3 = jscVarArr[2];
                    i = so2.f(this.D0, i3, jscVar3 == null ? u0 : jscVar3.text_color | (-16777216));
                }
                od6Var3.setTextColor(i);
            }
        }
        if (od6VarArr.length <= 2 || (od6Var = od6VarArr[2]) == null) {
            return;
        }
        jsc jscVar4 = jscVarArr[0];
        if (jscVar4 != null) {
            u0 = jscVar4.text_color | (-16777216);
        }
        od6Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.n0;
        r89[] r89VarArr = this.M;
        if (z || this.m0) {
            r89VarArr[0].setAlpha(1.0f);
            r89VarArr[0].a(R.drawable.filled_gift_send, fj6.M0(2131750313, null), false);
            return;
        }
        r89VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new to2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131750313, null));
        r89VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.r0 = nm.O(33.33f) / nm.O(160.0f);
        float f = -this.b.getLeft();
        od6[] od6VarArr = this.r;
        this.p0 = ((((Math.min(od6VarArr[2].getPaint().measureText(od6VarArr[2].getText().toString()), od6VarArr[2].getWidth()) + od6VarArr[2].getWidth()) / 2.0f) + (od6VarArr[2].getX() + f)) + nm.M(24.0f)) - (nm.M(126.67f) / 2.0f);
        this.q0 = (nm.M(124.0f) + (-r0.getTop())) - (nm.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an[] anVarArr = this.B0;
        anVarArr[0].a();
        anVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an[] anVarArr = this.B0;
        anVarArr[0].b();
        anVarArr[1].b();
        nm.r(this.t0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f0.b(2)) {
            n();
            d(this.f0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        m();
    }

    public void setPreviewAttributes(w0b w0bVar) {
        x3b x3bVar = this.f0;
        if (x3bVar != null && x3bVar.b == 1 && isAttachedToWindow()) {
            nm.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            cg0[] cg0VarArr = this.d;
            ic9 x = cg0VarArr[2 - i].getImageReceiver().x();
            ic9 x2 = cg0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            jsc jscVar = w0bVar.a;
            this.g0[i2] = jscVar;
            e(i2, jscVar);
            g(1, w0bVar.b, true);
            int i3 = this.C0 + 1;
            lsc lscVar = w0bVar.c;
            lsc[] lscVarArr = this.e;
            lscVarArr[i3] = lscVar;
            l9b.m1(cg0VarArr[i3].getImageReceiver(), lscVarArr[this.C0 + 1].document, ex7.p2);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new o4b(this, (byte) 0));
            this.s0.addListener(new p4b(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(i63.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<xrc> arrayList) {
        this.h0 = new fg0(h7b.j(arrayList, lsc.class));
        this.i0 = new fg0(h7b.j(arrayList, psc.class));
        this.j0 = new fg0(h7b.j(arrayList, jsc.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (psc) this.i0.e(), true);
        lsc lscVar = (lsc) this.h0.e();
        lsc[] lscVarArr = this.e;
        lscVarArr[1] = lscVar;
        cg0[] cg0VarArr = this.d;
        l9b.m1(cg0VarArr[1].getImageReceiver(), lscVarArr[1].document, ex7.p2);
        jsc jscVar = (jsc) this.j0.e();
        this.g0[1] = jscVar;
        e(1, jscVar);
        lscVarArr[2] = (lsc) this.h0.f;
        l9b.m1(cg0VarArr[2].getImageReceiver(), lscVarArr[2].document, ex7.p2);
        qwa qwaVar = this.t0;
        nm.r(qwaVar);
        nm.i3(qwaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(uk ukVar) {
        boolean l = ukVar.l();
        vk vkVar = ukVar.a;
        this.R = !l;
        od6[] od6VarArr = this.H;
        TextView textView = this.T;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).setListener(new p4b(this, (byte) 2)).setListener(new p4b(this, (byte) 1)).start();
            od6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(i63Var).start();
        } else {
            vk vkVar2 = vk.b;
            textView.setText(l9b.B1(fj6.V(null, null, 2131749529, l9b.f1(vkVar == vkVar2, "⭐️ " + ((Object) l9b.P0(ukVar.q(), 1.0f, ',')), vkVar == vkVar2 ? 1.3f : 0.9f, null)), vkVar == vkVar2));
            jsc jscVar = this.g0[0];
            textView.setBackground(yle.Z(nm.M(12.0f), so2.f(0.25f, jscVar.edge_color | (-16777216), jscVar.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            i63 i63Var2 = i63.h;
            duration2.setInterpolator(i63Var2).setListener(new p4b(this, (byte) 0)).start();
            od6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(i63Var2).start();
        }
        boolean z = this.R;
        r89[] r89VarArr = this.M;
        if (z) {
            r89VarArr[2].a(R.drawable.filled_gift_sell_off, fj6.M0(2131750312, null), true);
        } else {
            r89VarArr[2].a(R.drawable.filled_gift_sell_on, fj6.M0(2131750326, null), true);
        }
        r89VarArr[2].setOnClickListener(this.d0);
    }

    public void setShowOptions(boolean z) {
        this.a0 = z;
        d(this.f0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.l0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        r89 r89Var = this.M[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742509;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742517;
        }
        r89Var.a(i, fj6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.M[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof k2d) {
            str = faf.r((k2d) tLObject);
            H = fj6.M0(2131747358, null);
        } else {
            if (!(tLObject instanceof bxb)) {
                return;
            }
            bxb bxbVar = (bxb) tLObject;
            String str2 = bxbVar.title;
            boolean V = qe2.V(bxbVar);
            int i = bxbVar.participants_count;
            H = V ? i > 1 ? fj6.H(',', "Subscribers", i) : fj6.M0(2131751313, null) : i > 1 ? fj6.H(',', "Members", i) : fj6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(tLObject);
        this.P.g(tLObject, sd0Var);
        this.r[2].setText(str);
        this.H[2].setText(H);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
