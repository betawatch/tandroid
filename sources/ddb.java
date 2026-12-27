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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class ddb extends FrameLayout {
    public final TL_stars.starGiftAttributePattern[] A0;
    public final nn[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final nj6[] H;
    public iib H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final h75[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final tqd L;
    public final ye9[] M;
    public final ye9 N;
    public final FrameLayout O;
    public final vg0 P;
    public final gcb Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final bqd a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final wcb c;
    public final View.OnClickListener c0;
    public final vg0[] d;
    public final View.OnClickListener d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public jcb f0;
    public final TL_stars.starGiftAttributeBackdrop[] g0;
    public final FrameLayout.LayoutParams[] h;
    public yg0 h0;
    public yg0 i0;
    public yg0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final r85 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final nj6[] r;
    public float r0;
    public final nj6 s;
    public ValueAnimator s0;
    public final ubb t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public ddb(Context context, bqd bqdVar, Runnable runnable, View.OnClickListener onClickListener, k9b k9bVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new vg0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new nj6[5];
        this.H = new nj6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new h75[5];
        this.f0 = new jcb(0, 0);
        this.g0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.t0 = new ubb((Object) this, (byte) 5);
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
        this.a = bqdVar;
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
            vg0VarArr[i6] = new z25(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i6], hyg.e(-1, -1, q28.D1));
            vg0 vg0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            vg0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        nj6 nj6Var = new nj6(context, null);
        this.s = nj6Var;
        nj6Var.setTextSize(1, 12.0f);
        nj6Var.setGravity(17);
        hrd.X(nj6Var, fqd.A6, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        nj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new zcb(this, (byte) 0));
        y4h.b(textView, 0.05f, 1.25f);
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
        y4h.a(textView2);
        tqd tqdVar = new tqd((byte) 18, context, this);
        this.L = tqdVar;
        tqdVar.setOrientation(0);
        this.M = new ye9[3];
        int i7 = 0;
        while (true) {
            ye9[] ye9VarArr = this.M;
            if (i7 >= ye9VarArr.length) {
                break;
            }
            ye9VarArr[i7] = new ye9(context);
            if (i7 == 0) {
                i = i2;
                this.M[i7].a(R.drawable.filled_gift_send, oo6.M0(2131750313, null), false);
                this.M[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.M[i7].a(R.drawable.filled_crown_on, oo6.M0(2131750305, null), false);
                this.M[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.M[i7].a(R.drawable.filled_share, oo6.M0(2131750318, null), false);
                this.M[i7].setOnClickListener(onClickListener4);
            }
            this.M[i7].setBackground(fqd.X(0, 285212671, 16, 16));
            y4h.b(this.M[i7], 0.075f, 1.5f);
            tqd tqdVar2 = this.L;
            ye9[] ye9VarArr2 = this.M;
            tqdVar2.addView(ye9VarArr2[i7], hyg.q(0, 56, 1.0f, q28.D1, 0, 0, i7 != ye9VarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        ye9 ye9Var = new ye9(context);
        this.N = ye9Var;
        ye9Var.a(R.drawable.filled_card_color, oo6.M0(2131742551, null), false);
        ye9Var.setBackground(fqd.X(0, 285212671, 16, 16));
        y4h.b(ye9Var, 0.075f, 1.5f);
        ye9Var.setVisibility(8);
        this.L.addView(ye9Var, i2, hyg.q(0, 56, 1.0f, q28.D1, 0, 0, 11, 0));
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
                this.f[i8].addView(frameLayout, hyg.r(-1, q28.Z1, q28.D1));
                vg0 vg0Var2 = new vg0(context);
                this.P = vg0Var2;
                vg0Var2.setRoundRadius(an.M(41.0f));
                frameLayout.addView(vg0Var2, hyg.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new nj6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(an.o());
                this.r[i8].setSingleLine();
                nj6 nj6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                nj6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], hyg.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i8] = new nj6(context, null);
                this.H[i8].setTextColor(fqd.u0(fqd.d5, bqdVar));
                this.H[i8].setTextSize(1, 14.0f);
                hrd.G(this.H[i8], fqd.Rc, bqdVar);
                this.H[i8].setLineSpacing(an.M(2.0f), 1.0f);
                this.H[i8].setDisablePaddingsOffsetY(true);
                this.H[i8].setSingleLine();
                this.H[i8].setGravity(17);
                this.H[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i8], hyg.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                gcb gcbVar = new gcb(context, bqdVar);
                this.Q = gcbVar;
                this.f[i8].addView(gcbVar, hyg.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = hyg.d(-1, -2.0f, q28.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new nj6(context, null);
                nj6[] nj6VarArr = this.r;
                if (i8 == 3) {
                    nj6VarArr[i8].setTextColor(-1);
                } else {
                    nj6VarArr[i8].setTextColor(fqd.u0(fqd.d5, bqdVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(an.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], hyg.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, hyg.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, hyg.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i8] = new nj6(context, null);
                    nj6[] nj6VarArr2 = this.H;
                    if (i8 == 3) {
                        nj6VarArr2[i8].setTextColor(fqd.q1(0.75f, -1));
                    } else {
                        nj6VarArr2[i8].setTextColor(fqd.u0(fqd.d5, bqdVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    hrd.G(this.H[i8], fqd.Rc, bqdVar);
                    this.H[i8].setLineSpacing(an.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i8], hyg.e(-2, -2, 17));
                    this.y.addView(this.T, hyg.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    LinearLayout.LayoutParams t = hyg.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.H[i8] = new nj6(context, null);
                    nj6[] nj6VarArr3 = this.H;
                    if (i8 == 3) {
                        nj6VarArr3[i8].setTextColor(fqd.q1(0.75f, -1));
                    } else {
                        nj6VarArr3[i8].setTextColor(fqd.u0(fqd.d5, bqdVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    hrd.G(this.H[i8], fqd.Rc, bqdVar);
                    this.H[i8].setLineSpacing(an.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    nj6 nj6Var3 = this.H[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    LinearLayout.LayoutParams t2 = hyg.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(nj6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.g0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = an.M(f3);
                this.J[i8] = new h75(context);
                this.J[i8].setVisibility(8);
                this.J[i8].setPadding(an.M(30.0f), an.M(2.0f), an.M(30.0f), an.M(2.0f));
                if (i8 == 0) {
                    this.K = this.J[i8].getTextPaint();
                }
                this.f[i8].addView(this.J[i8], hyg.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.L, hyg.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = hyg.d(-1, -2.0f, q28.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, hyg.d(q28.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        wcb wcbVar = new wcb(context);
        this.c = wcbVar;
        addView(wcbVar, hyg.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(fqd.I(an.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        y4h.a(imageView);
        addView(imageView, hyg.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new ir3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(fqd.d0(553648127, 1, -1));
        y4h.a(imageView2);
        if (k9bVar != null) {
            addView(imageView2, hyg.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(k9bVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(oo6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(fqd.d0(553648127, 1, -1));
        y4h.a(imageView3);
        addView(imageView3, hyg.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        r85 r85Var = new r85(context);
        this.n = r85Var;
        r85Var.b(oo6.M0(2131749616, null), true);
        t85 t85Var = r85Var.a;
        if (t85Var.w == null) {
            iib iibVar = new iib(2, 12);
            t85Var.w = iibVar;
            iibVar.h = 5.0f;
        }
        t85Var.g();
        r85Var.setScaleX(1.2f);
        r85Var.setScaleY(1.2f);
        addView(r85Var, hyg.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r85Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new adb(this, (byte) 1));
        this.F0.addListener(new bdb(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(c93.g);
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
                i2 = fr2.l(fr2.p(fr2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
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
            return fr2.l(fr2.p(fr2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = fr2.l(fr2.p(fr2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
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
        return fr2.l(fr2.p(fr2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = fr2.f(this.D0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        nn[] nnVarArr = this.B0;
        nnVarArr[1].k(Integer.valueOf(f5));
        a9b.a(canvas, 0, nnVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(jcb jcbVar) {
        View[] viewArr;
        float f;
        nj6[] nj6VarArr;
        float a;
        int i;
        boolean z;
        this.f0 = jcbVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = jcbVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? jcbVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? jcbVar.a(1) : 0.0f);
        ImageView imageView = this.U;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || jcbVar.b != 2) && (stargiftattributebackdropArr[1] == null || jcbVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.a0;
        float a3 = jcbVar.a(0);
        byte b = jcbVar.b;
        float X1 = an.X1(false, z2, a3);
        ImageView imageView2 = this.W;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.b0;
        int i3 = -1;
        bqd bqdVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.b0 = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(fqd.d0(553648127, 1, -1));
            } else {
                hrd.s(imageView2, fqd.D5, bqdVar, PorterDuff.Mode.SRC_IN);
                int i4 = fqd.c6;
                f3a d0 = fqd.d0(fqd.u0(i4, bqdVar), 1, -1);
                drd M = hrd.M(i4);
                imageView2.setBackground(d0);
                hrd.j(imageView2, d0, null, M, bqdVar);
            }
        }
        if (this.o0) {
            f = 1.0f;
        } else {
            float X12 = an.X1(false, this.R, jcbVar.a(0));
            TextView textView = this.T;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(an.V1(0.4f, this.R ? 1.0f : 0.4f, jcbVar.a(0)));
            textView.setScaleY(an.V1(0.4f, this.R ? 1.0f : 0.4f, jcbVar.a(0)));
            textView.setVisibility(!this.R ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = fqd.u0(fqd.d5, bqdVar);
        int i5 = 0;
        while (true) {
            nj6VarArr = this.H;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? u0 : i3);
            nj6 nj6Var = nj6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? u0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = fr2.f(this.D0, i6, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            nj6Var.setTextColor(i);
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
                    nj6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = an.M(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(fqd.Z(M2, stargiftattributebackdrop5 == null ? 553648127 : fr2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        nj6 nj6Var2 = nj6VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            u0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        nj6Var2.setTextColor(u0);
        vg0[] vg0VarArr = this.d;
        vg0 vg0Var = vg0VarArr[0];
        jcb jcbVar2 = this.f0;
        vg0Var.setAlpha(Math.max((jcbVar2.b(0) && jcbVar2.b(2)) ? f : Math.max(jcbVar2.a(0), jcbVar2.a(2)), this.f0.a(3)));
        vg0VarArr[1].setAlpha((f - this.D0) * jcbVar.a(1));
        vg0VarArr[2].setAlpha(jcbVar.a(1) * this.D0);
        float f2 = this.S ? 0.9f : f;
        float V1 = an.V1(f2, this.r0, jcbVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(an.V1(f2, this.r0, jcbVar.a(2)));
        frameLayout.setTranslationX(jcbVar.a(2) * this.p0);
        frameLayout.setTranslationY((jcbVar.a(2) * this.q0) + (jcbVar.a(1) * an.M(16.0f)));
        View view = viewArr[2];
        byte b2 = jcbVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.k0 || !this.f0.b(0)) ? 8 : 0;
            r85 r85Var = this.n;
            r85Var.setVisibility(i7);
            r85Var.setAlpha(this.f0.a(0));
            int i8 = jcbVar.a(4) <= 0.0f ? 8 : 0;
            gcb gcbVar = this.Q;
            gcbVar.setVisibility(i8);
            gcbVar.setAlpha(jcbVar.a(4));
            invalidate();
        }
        a = (f - jcbVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.k0) {
        }
        r85 r85Var2 = this.n;
        r85Var2.setVisibility(i7);
        r85Var2.setAlpha(this.f0.a(0));
        if (jcbVar.a(4) <= 0.0f) {
        }
        gcb gcbVar2 = this.Q;
        gcbVar2.setVisibility(i8);
        gcbVar2.setAlpha(jcbVar.a(4));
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
        ddb ddbVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        wcb wcbVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = an.M(80.0f) + an.Y1(this.f0.a(1), an.M(8.0f), an.M(24.0f));
        jcb jcbVar = this.f0;
        float max = ((jcbVar.b(0) && jcbVar.b(2)) || (jcbVar.b(2) && jcbVar.b(3)) || (jcbVar.b(3) && jcbVar.b(0))) ? 1.0f : Math.max(jcbVar.a(0), Math.max(jcbVar.a(2), jcbVar.a(3)));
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
                iArr6[i2] = fr2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        wcb wcbVar2 = this.c;
        if (wcbVar2.s == null && wcbVar2.w == null && wcbVar2.x == null) {
            ddbVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            wcbVar = wcbVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            qcb qcbVar = wcbVar2.s;
            float f10 = wcbVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            ddbVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            wcbVar2.a(canvas2, qcbVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            wcbVar2.a(canvas2, wcbVar2.w, wcbVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            wcbVar2.a(canvas2, wcbVar2.x, wcbVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            wcbVar = wcbVar2;
            ddbVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            jcb jcbVar2 = ddbVar.f0;
            float max2 = (jcbVar2.b(0) && jcbVar2.b(3)) ? 1.0f : Math.max(jcbVar2.a(0), jcbVar2.a(3));
            nn[] nnVarArr = ddbVar.B0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                nnVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                a9b.a(canvas, 0, nnVarArr[0], ddbVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (ddbVar.f0.a(2) > f7) {
                canvas.save();
                nnVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = an.P;
                LinearLayout[] linearLayoutArr = ddbVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = ddbVar.O;
                float x2 = frameLayout.getX() + x;
                vg0 vg0Var = ddbVar.P;
                rectF.set(vg0Var.getX() + x2, vg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), vg0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + vg0Var.getWidth(), vg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + vg0Var.getHeight());
                a9b.c(canvas, nnVarArr[0], ddbVar.getWidth(), f12 * 0.7f, 1.0f, rectF, ddbVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                ye9[] ye9VarArr = ddbVar.M;
                if (i4 > ye9VarArr.length) {
                    break;
                }
                ye9 ye9Var = i4 < ye9VarArr.length ? ye9VarArr[i4] : ddbVar.N;
                int[] iArr10 = iArr2;
                if (fqd.G1(ye9Var.getBackground(), iArr10[Utilities.j(Math.round((((ye9Var.getWidth() / f8) + ye9Var.getX()) / ddbVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    ye9Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = ddbVar.w;
            if (textView != null && ddbVar.x != i5) {
                ddbVar.x = i5;
                textView.setTextColor(i5);
                fqd.G1(textView.getBackground(), i6, false);
            }
            if (wcbVar.s != null || wcbVar.w != null || wcbVar.x != null) {
                ddbVar.H[0].setTextColor(i5);
            }
            if (ddbVar.f0.a(2) > f7) {
                if (ddbVar.H0 == null) {
                    ddbVar.H0 = new iib(i, 12);
                }
                FrameLayout frameLayout2 = ddbVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = ddbVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                ddbVar.H0.g(rectF2);
                ddbVar.H0.d();
                ddbVar.H0.a(canvas2, fqd.q1(ddbVar.f0.a(2), -1));
                ddbVar.invalidate();
            }
        }
        if (ddbVar.f0.a(1) > f7) {
            ddbVar.c(f4, f3, ddbVar.getWidth(), ddbVar.getRealHeight(), canvas2);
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
        tqd tqdVar = this.L;
        nj6[] nj6VarArr = this.H;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) tfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) tfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            nj6VarArr[0].setTextSize(1, 13.0f);
            tqdVar.setVisibility(z6 ? 0 : 8);
            ye9[] ye9VarArr = this.M;
            ye9VarArr[2].setVisibility(0);
            if (z6) {
                ye9 ye9Var = ye9VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750302;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750305;
                }
                ye9Var.a(i3, oo6.M0(i4, null), false);
            }
            CharSequence charSequence = this.l0;
            float f = 1.0f;
            TextView textView = this.T;
            if (charSequence != null) {
                this.R = true;
                textView.setText(charSequence);
                int M = an.M(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(fqd.Z(M, fr2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !hdb.D1(aee.w0, starGift)) {
                this.R = true;
                boolean p = w88.p(starGift);
                il ilVar = il.b;
                if (p && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(ilVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? ilVar : il.a);
                }
                il ilVar2 = resellAmount.a;
                i = 2;
                boolean z8 = false;
                textView.setText(xhb.B1(oo6.V(null, null, 2131749529, xhb.f1(ilVar2 == ilVar, "⭐️ " + ((Object) xhb.P0(resellAmount.q(), 1.0f, ',')), resellAmount.a == ilVar ? 1.3f : 1.13f, null)), ilVar2 == ilVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(fqd.Z(an.M(12.0f), fr2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (hdb.F1(aee.w0, cm3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new zcb(this, (byte) 1));
                    y4h.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.n0 = z;
                m();
                ye9 ye9Var2 = ye9VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                ye9Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    ye9VarArr[i].a(R.drawable.filled_share, oo6.M0(2131750318, null), z9);
                    ye9VarArr[i].setOnClickListener(this.c0);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.d0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        ye9VarArr[i].a(R.drawable.filled_gift_sell_off, oo6.M0(2131750312, null), z10);
                        ye9VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        ye9VarArr[i].a(R.drawable.filled_gift_sell_on, oo6.M0(2131750326, null), z11);
                        ye9VarArr[i].setOnClickListener(onClickListener);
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
            ye9 ye9Var22 = ye9VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            ye9Var22.setAlpha(f);
            if (z) {
            }
            this.k0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            stargiftattributebackdropArr[0] = null;
            nj6VarArr[0].setTextSize(1, 14.0f);
            this.k0 = false;
            tqdVar.setVisibility(8);
        }
        e(i2, stargiftattributebackdropArr[i2]);
        vg0[] vg0VarArr = this.d;
        xhb.n1(vg0VarArr[i2].getImageReceiver(), starGift, q28.p2);
        if (this.S) {
            vg0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (TL_stars.starGiftAttributeModel) tfb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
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
                gcb gcbVar = this.Q;
                return gcbVar.getMeasuredHeight() > 0 ? gcbVar.getMeasuredHeight() : an.M(550.0f);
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
        h75 h75Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        nj6[] nj6VarArr = this.H;
        nj6 nj6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                nj6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    nj6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                nj6Var.setText(spannableStringBuilder2);
                nj6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    nj6VarArr[i].setVisibility(8);
                }
            }
            h75[] h75VarArr = this.J;
            h75Var = h75VarArr[i];
            if (h75Var == null) {
                h75Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                h75VarArr[i].setUser(tLObject);
                h75VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        nj6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            nj6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        nj6Var.setVisibility(8);
        textView.setVisibility(8);
        h75[] h75VarArr2 = this.J;
        h75Var = h75VarArr2[i];
        if (h75Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        tqd tqdVar = this.L;
        tqdVar.setVisibility(0);
        ye9[] ye9VarArr = this.M;
        ye9VarArr[0].setAlpha(1.0f);
        ye9VarArr[0].a(R.drawable.filled_gift_send, oo6.M0(2131750313, null), false);
        ye9VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        ye9 ye9Var = this.N;
        ye9Var.setVisibility(i);
        ye9Var.setOnClickListener(onClickListener2);
        ye9VarArr[1].a(R.drawable.filled_crown_on, oo6.M0(2131750305, null), false);
        ye9VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) ye9VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        ye9VarArr[2].setVisibility(8);
        tqdVar.requestLayout();
    }

    public final void l() {
        nj6[] nj6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        nj6 nj6Var;
        int i;
        nj6[] nj6VarArr2 = this.r;
        if (nj6VarArr2 == null || (nj6VarArr = this.H) == null || (stargiftattributebackdropArr = this.g0) == null) {
            return;
        }
        int u0 = fqd.u0(fqd.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            nj6 nj6Var2 = nj6VarArr2[i2];
            if (nj6Var2 != null && nj6VarArr[i2] != null) {
                nj6Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? u0 : -1);
                nj6 nj6Var3 = nj6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? u0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = fr2.f(this.D0, i3, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                nj6Var3.setTextColor(i);
            }
        }
        if (nj6VarArr.length <= 2 || (nj6Var = nj6VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            u0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        nj6Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.n0;
        ye9[] ye9VarArr = this.M;
        if (z || this.m0) {
            ye9VarArr[0].setAlpha(1.0f);
            ye9VarArr[0].a(R.drawable.filled_gift_send, oo6.M0(2131750313, null), false);
            return;
        }
        ye9VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new gr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) oo6.M0(2131750313, null));
        ye9VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.r0 = an.O(33.33f) / an.O(160.0f);
        float f = -this.b.getLeft();
        nj6[] nj6VarArr = this.r;
        this.p0 = ((((Math.min(nj6VarArr[2].getPaint().measureText(nj6VarArr[2].getText().toString()), nj6VarArr[2].getWidth()) + nj6VarArr[2].getWidth()) / 2.0f) + (nj6VarArr[2].getX() + f)) + an.M(24.0f)) - (an.M(126.67f) / 2.0f);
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

    public void setPreviewAttributes(f9b f9bVar) {
        jcb jcbVar = this.f0;
        if (jcbVar != null && jcbVar.b == 1 && isAttachedToWindow()) {
            an.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            vg0[] vg0VarArr = this.d;
            qi9 x = vg0VarArr[2 - i].getImageReceiver().x();
            qi9 x2 = vg0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = f9bVar.a;
            this.g0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, f9bVar.b, true);
            int i3 = this.C0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = f9bVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            xhb.m1(vg0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.C0 + 1].document, q28.p2);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new adb(this, (byte) 0));
            this.s0.addListener(new bdb(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(c93.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.h0 = new yg0(tfb.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.i0 = new yg0(tfb.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.j0 = new yg0(tfb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.i0.e(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.h0.e();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        vg0[] vg0VarArr = this.d;
        xhb.m1(vg0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, q28.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.j0.e();
        this.g0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.h0.f;
        xhb.m1(vg0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, q28.p2);
        ubb ubbVar = this.t0;
        an.r(ubbVar);
        an.i3(ubbVar, 2500L);
        invalidate();
    }

    public void setResellPrice(hl hlVar) {
        boolean l = hlVar.l();
        il ilVar = hlVar.a;
        this.R = !l;
        nj6[] nj6VarArr = this.H;
        TextView textView = this.T;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).setListener(new bdb(this, (byte) 2)).setListener(new bdb(this, (byte) 1)).start();
            nj6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(c93Var).start();
        } else {
            il ilVar2 = il.b;
            textView.setText(xhb.B1(oo6.V(null, null, 2131749529, xhb.f1(ilVar == ilVar2, "⭐️ " + ((Object) xhb.P0(hlVar.q(), 1.0f, ',')), ilVar == ilVar2 ? 1.3f : 0.9f, null)), ilVar == ilVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.g0[0];
            textView.setBackground(fqd.Z(an.M(12.0f), fr2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            c93 c93Var2 = c93.h;
            duration2.setInterpolator(c93Var2).setListener(new bdb(this, (byte) 0)).start();
            nj6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(c93Var2).start();
        }
        boolean z = this.R;
        ye9[] ye9VarArr = this.M;
        if (z) {
            ye9VarArr[2].a(R.drawable.filled_gift_sell_off, oo6.M0(2131750312, null), true);
        } else {
            ye9VarArr[2].a(R.drawable.filled_gift_sell_on, oo6.M0(2131750326, null), true);
        }
        ye9VarArr[2].setOnClickListener(this.d0);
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
        ye9 ye9Var = this.M[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742544;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742552;
        }
        ye9Var.a(i, oo6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.M[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = nee.r((TLRPC.User) tLObject);
            H = oo6.M0(2131747391, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = xg2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? oo6.H(',', "Subscribers", i) : oo6.M0(2131751313, null) : i > 1 ? oo6.H(',', "Members", i) : oo6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        je0 je0Var = new je0((bqd) null);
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
