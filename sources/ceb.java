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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public class ceb extends FrameLayout {
    public final TL_stars.starGiftAttributePattern[] A0;
    public final nn[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final pj6[] H;
    public hjb H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final i75[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final csd L;
    public final yf9[] M;
    public final yf9 N;
    public final FrameLayout O;
    public final vg0 P;
    public final fdb Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final krd a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final vdb c;
    public final View.OnClickListener c0;
    public final vg0[] d;
    public final View.OnClickListener d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public idb f0;
    public final TL_stars.starGiftAttributeBackdrop[] g0;
    public final FrameLayout.LayoutParams[] h;
    public yg0 h0;
    public yg0 i0;
    public yg0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final s85 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final pj6[] r;
    public float r0;
    public final pj6 s;
    public ValueAnimator s0;
    public final tcb t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public ceb(Context context, krd krdVar, Runnable runnable, View.OnClickListener onClickListener, jab jabVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new vg0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new pj6[5];
        this.H = new pj6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new i75[5];
        this.f0 = new idb(0, 0);
        this.g0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.t0 = new tcb((Object) this, (byte) 5);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i2 = 1;
        this.z0 = new Paint(1);
        int i3 = 2;
        this.A0 = new TL_stars.starGiftAttributePattern[2];
        this.B0 = new nn[2];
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
            nn[] nnVarArr = this.B0;
            f = 28.0f;
            if (i5 >= nnVarArr.length) {
                break;
            }
            nnVarArr[i5] = new nn(an.M(28.0f), this);
            i5++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = krdVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            vg0[] vg0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= vg0VarArr.length) {
                break;
            }
            vg0VarArr[i6] = new a35(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i6], tzg.e(-1, -1, e38.D1));
            vg0 vg0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            vg0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        pj6 pj6Var = new pj6(context, null);
        this.s = pj6Var;
        pj6Var.setTextSize(1, 12.0f);
        pj6Var.setGravity(17);
        qsd.X(pj6Var, ord.A6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new ydb(this, (byte) 0));
        m6h.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        m6h.a(textView2);
        csd csdVar = new csd((byte) 18, context, this);
        this.L = csdVar;
        csdVar.setOrientation(0);
        this.M = new yf9[3];
        int i7 = 0;
        while (true) {
            yf9[] yf9VarArr = this.M;
            if (i7 >= yf9VarArr.length) {
                break;
            }
            yf9VarArr[i7] = new yf9(context);
            if (i7 == 0) {
                i = i2;
                this.M[i7].a(R.drawable.filled_gift_send, qo6.M0(2131750313, null), false);
                this.M[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.M[i7].a(R.drawable.filled_crown_on, qo6.M0(2131750305, null), false);
                this.M[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.M[i7].a(R.drawable.filled_share, qo6.M0(2131750318, null), false);
                this.M[i7].setOnClickListener(onClickListener4);
            }
            this.M[i7].setBackground(ord.X(0, 285212671, 16, 16));
            m6h.b(this.M[i7], 0.075f, 1.5f);
            csd csdVar2 = this.L;
            yf9[] yf9VarArr2 = this.M;
            csdVar2.addView(yf9VarArr2[i7], tzg.q(0, 56, 1.0f, e38.D1, 0, 0, i7 != yf9VarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        yf9 yf9Var = new yf9(context);
        this.N = yf9Var;
        yf9Var.a(R.drawable.filled_card_color, qo6.M0(2131742551, null), false);
        yf9Var.setBackground(ord.X(0, 285212671, 16, 16));
        m6h.b(yf9Var, 0.075f, 1.5f);
        yf9Var.setVisibility(8);
        this.L.addView(yf9Var, i2, tzg.q(0, 56, 1.0f, e38.D1, 0, 0, 11, 0));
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
                this.f[i8].addView(frameLayout, tzg.r(-1, e38.Z1, e38.D1));
                vg0 vg0Var2 = new vg0(context);
                this.P = vg0Var2;
                vg0Var2.setRoundRadius(an.M(41.0f));
                frameLayout.addView(vg0Var2, tzg.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new pj6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(an.o());
                this.r[i8].setSingleLine();
                pj6 pj6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                pj6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], tzg.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i8] = new pj6(context, null);
                this.H[i8].setTextColor(ord.u0(ord.d5, krdVar));
                this.H[i8].setTextSize(1, 14.0f);
                qsd.G(this.H[i8], ord.Rc, krdVar);
                this.H[i8].setLineSpacing(an.M(2.0f), 1.0f);
                this.H[i8].setDisablePaddingsOffsetY(true);
                this.H[i8].setSingleLine();
                this.H[i8].setGravity(17);
                this.H[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i8], tzg.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                fdb fdbVar = new fdb(context, krdVar);
                this.Q = fdbVar;
                this.f[i8].addView(fdbVar, tzg.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = tzg.d(-1, -2.0f, e38.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new pj6(context, null);
                pj6[] pj6VarArr = this.r;
                if (i8 == 3) {
                    pj6VarArr[i8].setTextColor(-1);
                } else {
                    pj6VarArr[i8].setTextColor(ord.u0(ord.d5, krdVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(an.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], tzg.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, tzg.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, tzg.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i8] = new pj6(context, null);
                    pj6[] pj6VarArr2 = this.H;
                    if (i8 == 3) {
                        pj6VarArr2[i8].setTextColor(ord.q1(0.75f, -1));
                    } else {
                        pj6VarArr2[i8].setTextColor(ord.u0(ord.d5, krdVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    qsd.G(this.H[i8], ord.Rc, krdVar);
                    this.H[i8].setLineSpacing(an.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i8], tzg.e(-2, -2, 17));
                    this.y.addView(this.T, tzg.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    LinearLayout.LayoutParams t = tzg.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.H[i8] = new pj6(context, null);
                    pj6[] pj6VarArr3 = this.H;
                    if (i8 == 3) {
                        pj6VarArr3[i8].setTextColor(ord.q1(0.75f, -1));
                    } else {
                        pj6VarArr3[i8].setTextColor(ord.u0(ord.d5, krdVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    qsd.G(this.H[i8], ord.Rc, krdVar);
                    this.H[i8].setLineSpacing(an.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    pj6 pj6Var3 = this.H[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    LinearLayout.LayoutParams t2 = tzg.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(pj6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.g0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = an.M(f3);
                this.J[i8] = new i75(context);
                this.J[i8].setVisibility(8);
                this.J[i8].setPadding(an.M(30.0f), an.M(2.0f), an.M(30.0f), an.M(2.0f));
                if (i8 == 0) {
                    this.K = this.J[i8].getTextPaint();
                }
                this.f[i8].addView(this.J[i8], tzg.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.L, tzg.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = tzg.d(-1, -2.0f, e38.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, tzg.d(e38.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        vdb vdbVar = new vdb(context);
        this.c = vdbVar;
        addView(vdbVar, tzg.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(ord.I(an.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        m6h.a(imageView);
        addView(imageView, tzg.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new jr3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(ord.d0(553648127, 1, -1));
        m6h.a(imageView2);
        if (jabVar != null) {
            addView(imageView2, tzg.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(jabVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(qo6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(ord.d0(553648127, 1, -1));
        m6h.a(imageView3);
        addView(imageView3, tzg.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        s85 s85Var = new s85(context);
        this.n = s85Var;
        s85Var.b(qo6.M0(2131749616, null), true);
        u85 u85Var = s85Var.a;
        if (u85Var.w == null) {
            hjb hjbVar = new hjb(2, 12);
            u85Var.w = hjbVar;
            hjbVar.h = 5.0f;
        }
        u85Var.g();
        s85Var.setScaleX(1.2f);
        s85Var.setScaleY(1.2f);
        addView(s85Var, tzg.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        s85Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new zdb(this, (byte) 1));
        this.F0.addListener(new aeb(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(d93.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                i2 = gr2.l(gr2.p(gr2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.D0 <= 0.0f || stargiftattributebackdropArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
            return gr2.l(gr2.p(gr2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = gr2.l(gr2.p(gr2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.D0 >= 1.0f || stargiftattributebackdropArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[1];
        return gr2.l(gr2.p(gr2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = gr2.f(this.D0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        nn[] nnVarArr = this.B0;
        nnVarArr[1].k(Integer.valueOf(f5));
        z9b.a(canvas, 0, nnVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(idb idbVar) {
        View[] viewArr;
        float f;
        pj6[] pj6VarArr;
        float a;
        int i;
        boolean z;
        this.f0 = idbVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = idbVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? idbVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? idbVar.a(1) : 0.0f);
        ImageView imageView = this.U;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || idbVar.b != 2) && (stargiftattributebackdropArr[1] == null || idbVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.a0;
        float a3 = idbVar.a(0);
        byte b = idbVar.b;
        float X1 = an.X1(false, z2, a3);
        ImageView imageView2 = this.W;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.b0;
        int i3 = -1;
        krd krdVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.b0 = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(ord.d0(553648127, 1, -1));
            } else {
                qsd.s(imageView2, ord.D5, krdVar, PorterDuff.Mode.SRC_IN);
                int i4 = ord.c6;
                e4a d0 = ord.d0(ord.u0(i4, krdVar), 1, -1);
                msd M = qsd.M(i4);
                imageView2.setBackground(d0);
                qsd.j(imageView2, d0, null, M, krdVar);
            }
        }
        if (this.o0) {
            f = 1.0f;
        } else {
            float X12 = an.X1(false, this.R, idbVar.a(0));
            TextView textView = this.T;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(an.V1(0.4f, this.R ? 1.0f : 0.4f, idbVar.a(0)));
            textView.setScaleY(an.V1(0.4f, this.R ? 1.0f : 0.4f, idbVar.a(0)));
            textView.setVisibility(!this.R ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = ord.u0(ord.d5, krdVar);
        int i5 = 0;
        while (true) {
            pj6VarArr = this.H;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? u0 : i3);
            pj6 pj6Var = pj6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? u0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = gr2.f(this.D0, i6, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            pj6Var.setTextColor(i);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (stargiftattributebackdrop4 != null) {
                z = (an.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == an.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, an.M(18.0f));
                    layoutParamsArr[i5].topMargin = an.M(184.0f);
                }
            } else {
                z = (an.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == an.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, an.M(3.0f));
                    layoutParamsArr[i5].topMargin = an.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
            layoutParamsArr2[i5].topMargin = an.M((i5 == 1 ? 7.33f : stargiftattributebackdropArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    pj6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = an.M(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(ord.Z(M2, stargiftattributebackdrop5 == null ? 553648127 : gr2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        pj6 pj6Var2 = pj6VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            u0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        pj6Var2.setTextColor(u0);
        vg0[] vg0VarArr = this.d;
        vg0 vg0Var = vg0VarArr[0];
        idb idbVar2 = this.f0;
        vg0Var.setAlpha(Math.max((idbVar2.b(0) && idbVar2.b(2)) ? f : Math.max(idbVar2.a(0), idbVar2.a(2)), this.f0.a(3)));
        vg0VarArr[1].setAlpha((f - this.D0) * idbVar.a(1));
        vg0VarArr[2].setAlpha(idbVar.a(1) * this.D0);
        float f2 = this.S ? 0.9f : f;
        float V1 = an.V1(f2, this.r0, idbVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(an.V1(f2, this.r0, idbVar.a(2)));
        frameLayout.setTranslationX(idbVar.a(2) * this.p0);
        frameLayout.setTranslationY((idbVar.a(2) * this.q0) + (idbVar.a(1) * an.M(16.0f)));
        View view = viewArr[2];
        byte b2 = idbVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.k0 || !this.f0.b(0)) ? 8 : 0;
            s85 s85Var = this.n;
            s85Var.setVisibility(i7);
            s85Var.setAlpha(this.f0.a(0));
            int i8 = idbVar.a(4) <= 0.0f ? 8 : 0;
            fdb fdbVar = this.Q;
            fdbVar.setVisibility(i8);
            fdbVar.setAlpha(idbVar.a(4));
            invalidate();
        }
        a = (f - idbVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.k0) {
        }
        s85 s85Var2 = this.n;
        s85Var2.setVisibility(i7);
        s85Var2.setAlpha(this.f0.a(0));
        if (idbVar.a(4) <= 0.0f) {
        }
        fdb fdbVar2 = this.Q;
        fdbVar2.setVisibility(i8);
        fdbVar2.setAlpha(idbVar.a(4));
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
        ceb cebVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        vdb vdbVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = an.M(80.0f) + an.Y1(this.f0.a(1), an.M(8.0f), an.M(24.0f));
        idb idbVar = this.f0;
        float max = ((idbVar.b(0) && idbVar.b(2)) || (idbVar.b(2) && idbVar.b(3)) || (idbVar.b(3) && idbVar.b(0))) ? 1.0f : Math.max(idbVar.a(0), Math.max(idbVar.a(2), idbVar.a(3)));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.g0;
        if (max <= 0.0f || stargiftattributebackdropArr2[0] == null) {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        } else {
            if (this.x0 == null || this.f0.a(2) < 1.0f) {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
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
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (stargiftattributebackdrop != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i2] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i2] = gr2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        vdb vdbVar2 = this.c;
        if (vdbVar2.s == null && vdbVar2.w == null && vdbVar2.x == null) {
            cebVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            vdbVar = vdbVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            pdb pdbVar = vdbVar2.s;
            float f10 = vdbVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            cebVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            vdbVar2.a(canvas2, pdbVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            vdbVar2.a(canvas2, vdbVar2.w, vdbVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            vdbVar2.a(canvas2, vdbVar2.x, vdbVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            vdbVar = vdbVar2;
            cebVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            idb idbVar2 = cebVar.f0;
            float max2 = (idbVar2.b(0) && idbVar2.b(3)) ? 1.0f : Math.max(idbVar2.a(0), idbVar2.a(3));
            nn[] nnVarArr = cebVar.B0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                nnVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                z9b.a(canvas, 0, nnVarArr[0], cebVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (cebVar.f0.a(2) > f7) {
                canvas.save();
                nnVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = an.P;
                LinearLayout[] linearLayoutArr = cebVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = cebVar.O;
                float x2 = frameLayout.getX() + x;
                vg0 vg0Var = cebVar.P;
                rectF.set(vg0Var.getX() + x2, vg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), vg0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + vg0Var.getWidth(), vg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + vg0Var.getHeight());
                z9b.c(canvas, nnVarArr[0], cebVar.getWidth(), f12 * 0.7f, 1.0f, rectF, cebVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                yf9[] yf9VarArr = cebVar.M;
                if (i4 > yf9VarArr.length) {
                    break;
                }
                yf9 yf9Var = i4 < yf9VarArr.length ? yf9VarArr[i4] : cebVar.N;
                int[] iArr10 = iArr2;
                if (ord.G1(yf9Var.getBackground(), iArr10[Utilities.j(Math.round((((yf9Var.getWidth() / f8) + yf9Var.getX()) / cebVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    yf9Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = cebVar.w;
            if (textView != null && cebVar.x != i5) {
                cebVar.x = i5;
                textView.setTextColor(i5);
                ord.G1(textView.getBackground(), i6, false);
            }
            if (vdbVar.s != null || vdbVar.w != null || vdbVar.x != null) {
                cebVar.H[0].setTextColor(i5);
            }
            if (cebVar.f0.a(2) > f7) {
                if (cebVar.H0 == null) {
                    cebVar.H0 = new hjb(i, 12);
                }
                FrameLayout frameLayout2 = cebVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = cebVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                cebVar.H0.g(rectF2);
                cebVar.H0.d();
                cebVar.H0.a(canvas2, ord.q1(cebVar.f0.a(2), -1));
                cebVar.invalidate();
            }
        }
        if (cebVar.f0.a(1) > f7) {
            cebVar.c(f4, f3, cebVar.getWidth(), cebVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, an.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
        hl resellAmount;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        this.R = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        csd csdVar = this.L;
        pj6[] pj6VarArr = this.H;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            pj6VarArr[0].setTextSize(1, 13.0f);
            csdVar.setVisibility(z6 ? 0 : 8);
            yf9[] yf9VarArr = this.M;
            yf9VarArr[2].setVisibility(0);
            if (z6) {
                yf9 yf9Var = yf9VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750302;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750305;
                }
                yf9Var.a(i3, qo6.M0(i4, null), false);
            }
            CharSequence charSequence = this.l0;
            float f = 1.0f;
            TextView textView = this.T;
            if (charSequence != null) {
                this.R = true;
                textView.setText(charSequence);
                int M = an.M(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(ord.Z(M, gr2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !geb.D1(mfe.w0, starGift)) {
                this.R = true;
                boolean p = u98.p(starGift);
                il ilVar = il.b;
                if (p && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(ilVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? ilVar : il.a);
                }
                il ilVar2 = resellAmount.a;
                i = 2;
                boolean z8 = false;
                textView.setText(wib.B1(qo6.V(null, null, 2131749529, wib.f1(ilVar2 == ilVar, "⭐️ " + ((Object) wib.P0(resellAmount.q(), 1.0f, ',')), resellAmount.a == ilVar ? 1.3f : 1.13f, null)), ilVar2 == ilVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(ord.Z(an.M(12.0f), gr2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (geb.F1(mfe.w0, dm3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new ydb(this, (byte) 1));
                    m6h.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.n0 = z;
                m();
                yf9 yf9Var2 = yf9VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                yf9Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    yf9VarArr[i].a(R.drawable.filled_share, qo6.M0(2131750318, null), z9);
                    yf9VarArr[i].setOnClickListener(this.c0);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.d0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        yf9VarArr[i].a(R.drawable.filled_gift_sell_off, qo6.M0(2131750312, null), z10);
                        yf9VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        yf9VarArr[i].a(R.drawable.filled_gift_sell_on, qo6.M0(2131750326, null), z11);
                        yf9VarArr[i].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.k0 = starGift.crafted;
                this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
                i2 = z5;
            }
            z4 = false;
            i = 2;
            this.n0 = z;
            m();
            yf9 yf9Var22 = yf9VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            yf9Var22.setAlpha(f);
            if (z) {
            }
            this.k0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            stargiftattributebackdropArr[0] = null;
            pj6VarArr[0].setTextSize(1, 14.0f);
            this.k0 = false;
            csdVar.setVisibility(8);
        }
        e(i2, stargiftattributebackdropArr[i2]);
        vg0[] vg0VarArr = this.d;
        wib.n1(vg0VarArr[i2].getImageReceiver(), starGift, e38.p2);
        if (this.S) {
            vg0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (TL_stars.starGiftAttributeModel) sgb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        d(this.f0);
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.A0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.B0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + an.M(160.0f) + an.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + an.M(160.0f) + an.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(2)) {
            M = an.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.f0.d(3)) {
                if (!this.f0.d(4)) {
                    return 0;
                }
                fdb fdbVar = this.Q;
                return fdbVar.getMeasuredHeight() > 0 ? fdbVar.getMeasuredHeight() : an.M(550.0f);
            }
            M = an.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        int M = an.M(160.0f) + an.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.f0.a(4) * (this.Q.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : an.M(550.0f))) + (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + an.M(160.0f) + an.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f))) + (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + an.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + an.M(160.0f) + an.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f))) + (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        float f = this.D0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        return f > 0.5f ? stargiftattributebackdropArr[2] : stargiftattributebackdropArr[1];
    }

    public vg0 getUpgradeImageView() {
        float f = this.D0;
        vg0[] vg0VarArr = this.d;
        return f > 0.5f ? vg0VarArr[2] : vg0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        float f = this.D0;
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        return f > 0.5f ? stargiftattributemodelArr[2] : stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.A0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        i75 i75Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        pj6[] pj6VarArr = this.H;
        pj6 pj6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                pj6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    pj6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                pj6Var.setText(spannableStringBuilder2);
                pj6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    pj6VarArr[i].setVisibility(8);
                }
            }
            i75[] i75VarArr = this.J;
            i75Var = i75VarArr[i];
            if (i75Var == null) {
                i75Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                i75VarArr[i].setUser(tLObject);
                i75VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        pj6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            pj6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        pj6Var.setVisibility(8);
        textView.setVisibility(8);
        i75[] i75VarArr2 = this.J;
        i75Var = i75VarArr2[i];
        if (i75Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        csd csdVar = this.L;
        csdVar.setVisibility(0);
        yf9[] yf9VarArr = this.M;
        yf9VarArr[0].setAlpha(1.0f);
        yf9VarArr[0].a(R.drawable.filled_gift_send, qo6.M0(2131750313, null), false);
        yf9VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        yf9 yf9Var = this.N;
        yf9Var.setVisibility(i);
        yf9Var.setOnClickListener(onClickListener2);
        yf9VarArr[1].a(R.drawable.filled_crown_on, qo6.M0(2131750305, null), false);
        yf9VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) yf9VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        yf9VarArr[2].setVisibility(8);
        csdVar.requestLayout();
    }

    public final void l() {
        pj6[] pj6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        pj6 pj6Var;
        int i;
        pj6[] pj6VarArr2 = this.r;
        if (pj6VarArr2 == null || (pj6VarArr = this.H) == null || (stargiftattributebackdropArr = this.g0) == null) {
            return;
        }
        int u0 = ord.u0(ord.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            pj6 pj6Var2 = pj6VarArr2[i2];
            if (pj6Var2 != null && pj6VarArr[i2] != null) {
                pj6Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? u0 : -1);
                pj6 pj6Var3 = pj6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? u0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = gr2.f(this.D0, i3, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                pj6Var3.setTextColor(i);
            }
        }
        if (pj6VarArr.length <= 2 || (pj6Var = pj6VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            u0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        pj6Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.n0;
        yf9[] yf9VarArr = this.M;
        if (z || this.m0) {
            yf9VarArr[0].setAlpha(1.0f);
            yf9VarArr[0].a(R.drawable.filled_gift_send, qo6.M0(2131750313, null), false);
            return;
        }
        yf9VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new hr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131750313, null));
        yf9VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.r0 = an.O(33.33f) / an.O(160.0f);
        float f = -this.b.getLeft();
        pj6[] pj6VarArr = this.r;
        this.p0 = ((((Math.min(pj6VarArr[2].getPaint().measureText(pj6VarArr[2].getText().toString()), pj6VarArr[2].getWidth()) + pj6VarArr[2].getWidth()) / 2.0f) + (pj6VarArr[2].getX() + f)) + an.M(24.0f)) - (an.M(126.67f) / 2.0f);
        this.q0 = (an.M(124.0f) + (-r0.getTop())) - (an.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nn[] nnVarArr = this.B0;
        nnVarArr[0].a();
        nnVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nn[] nnVarArr = this.B0;
        nnVarArr[0].b();
        nnVarArr[1].b();
        an.r(this.t0);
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

    public void setPreviewAttributes(eab eabVar) {
        idb idbVar = this.f0;
        if (idbVar != null && idbVar.b == 1 && isAttachedToWindow()) {
            an.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            vg0[] vg0VarArr = this.d;
            qj9 x = vg0VarArr[2 - i].getImageReceiver().x();
            qj9 x2 = vg0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = eabVar.a;
            this.g0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, eabVar.b, true);
            int i3 = this.C0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = eabVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            wib.m1(vg0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.C0 + 1].document, e38.p2);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new zdb(this, (byte) 0));
            this.s0.addListener(new aeb(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(d93.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.h0 = new yg0(sgb.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.i0 = new yg0(sgb.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.j0 = new yg0(sgb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.i0.e(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.h0.e();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        vg0[] vg0VarArr = this.d;
        wib.m1(vg0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, e38.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.j0.e();
        this.g0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.h0.f;
        wib.m1(vg0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, e38.p2);
        tcb tcbVar = this.t0;
        an.r(tcbVar);
        an.i3(tcbVar, 2500L);
        invalidate();
    }

    public void setResellPrice(hl hlVar) {
        boolean l = hlVar.l();
        il ilVar = hlVar.a;
        this.R = !l;
        pj6[] pj6VarArr = this.H;
        TextView textView = this.T;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).setListener(new aeb(this, (byte) 2)).setListener(new aeb(this, (byte) 1)).start();
            pj6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(d93Var).start();
        } else {
            il ilVar2 = il.b;
            textView.setText(wib.B1(qo6.V(null, null, 2131749529, wib.f1(ilVar == ilVar2, "⭐️ " + ((Object) wib.P0(hlVar.q(), 1.0f, ',')), ilVar == ilVar2 ? 1.3f : 0.9f, null)), ilVar == ilVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.g0[0];
            textView.setBackground(ord.Z(an.M(12.0f), gr2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            d93 d93Var2 = d93.h;
            duration2.setInterpolator(d93Var2).setListener(new aeb(this, (byte) 0)).start();
            pj6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(d93Var2).start();
        }
        boolean z = this.R;
        yf9[] yf9VarArr = this.M;
        if (z) {
            yf9VarArr[2].a(R.drawable.filled_gift_sell_off, qo6.M0(2131750312, null), true);
        } else {
            yf9VarArr[2].a(R.drawable.filled_gift_sell_on, qo6.M0(2131750326, null), true);
        }
        yf9VarArr[2].setOnClickListener(this.d0);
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
        yf9 yf9Var = this.M[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742544;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742552;
        }
        yf9Var.a(i, qo6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.M[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = zfe.r((TLRPC.User) tLObject);
            H = qo6.M0(2131747391, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = yg2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? qo6.H(',', "Subscribers", i) : qo6.M0(2131751313, null) : i > 1 ? qo6.H(',', "Members", i) : qo6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        je0 je0Var = new je0((krd) null);
        je0Var.k(tLObject);
        this.P.g(tLObject, je0Var);
        this.r[2].setText(str);
        this.H[2].setText(H);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
