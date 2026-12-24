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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class ieb extends FrameLayout {
    public final TL_stars.starGiftAttributePattern[] A0;
    public final pn[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final vj6[] H;
    public ojb H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final o75[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final z8c L;
    public final bg9[] M;
    public final bg9 N;
    public final FrameLayout O;
    public final yg0 P;
    public final ldb Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final h8c a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final beb c;
    public final View.OnClickListener c0;
    public final yg0[] d;
    public final View.OnClickListener d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public odb f0;
    public final TL_stars.starGiftAttributeBackdrop[] g0;
    public final FrameLayout.LayoutParams[] h;
    public bh0 h0;
    public bh0 i0;
    public bh0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final x85 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final vj6[] r;
    public float r0;
    public final vj6 s;
    public ValueAnimator s0;
    public final adb t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public ieb(Context context, h8c h8cVar, Runnable runnable, View.OnClickListener onClickListener, qab qabVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new yg0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new vj6[5];
        this.H = new vj6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new o75[5];
        this.f0 = new odb(0, 0);
        this.g0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.t0 = new adb((Object) this, (byte) 5);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i2 = 1;
        this.z0 = new Paint(1);
        int i3 = 2;
        this.A0 = new TL_stars.starGiftAttributePattern[2];
        this.B0 = new pn[2];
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
            pn[] pnVarArr = this.B0;
            f = 28.0f;
            if (i5 >= pnVarArr.length) {
                break;
            }
            pnVarArr[i5] = new pn(cn.M(28.0f), this);
            i5++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = h8cVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            yg0[] yg0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= yg0VarArr.length) {
                break;
            }
            yg0VarArr[i6] = new g35(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i6], mgf.e(-1, -1, j38.D1));
            yg0 yg0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            yg0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        vj6 vj6Var = new vj6(context, null);
        this.s = vj6Var;
        vj6Var.setTextSize(1, 12.0f);
        vj6Var.setGravity(17);
        n9c.X(vj6Var, l8c.A6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new eeb(this, (byte) 0));
        anf.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        anf.a(textView2);
        z8c z8cVar = new z8c((byte) 18, context, this);
        this.L = z8cVar;
        z8cVar.setOrientation(0);
        this.M = new bg9[3];
        int i7 = 0;
        while (true) {
            bg9[] bg9VarArr = this.M;
            if (i7 >= bg9VarArr.length) {
                break;
            }
            bg9VarArr[i7] = new bg9(context);
            if (i7 == 0) {
                i = i2;
                this.M[i7].a(R.drawable.filled_gift_send, xo6.M0(2131750314, null), false);
                this.M[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.M[i7].a(R.drawable.filled_crown_on, xo6.M0(2131750306, null), false);
                this.M[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.M[i7].a(R.drawable.filled_share, xo6.M0(2131750319, null), false);
                this.M[i7].setOnClickListener(onClickListener4);
            }
            this.M[i7].setBackground(l8c.X(0, 285212671, 16, 16));
            anf.b(this.M[i7], 0.075f, 1.5f);
            z8c z8cVar2 = this.L;
            bg9[] bg9VarArr2 = this.M;
            z8cVar2.addView(bg9VarArr2[i7], mgf.q(0, 56, 1.0f, j38.D1, 0, 0, i7 != bg9VarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        bg9 bg9Var = new bg9(context);
        this.N = bg9Var;
        bg9Var.a(R.drawable.filled_card_color, xo6.M0(2131742548, null), false);
        bg9Var.setBackground(l8c.X(0, 285212671, 16, 16));
        anf.b(bg9Var, 0.075f, 1.5f);
        bg9Var.setVisibility(8);
        this.L.addView(bg9Var, i2, mgf.q(0, 56, 1.0f, j38.D1, 0, 0, 11, 0));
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
                this.f[i8].addView(frameLayout, mgf.r(-1, j38.Z1, j38.D1));
                yg0 yg0Var2 = new yg0(context);
                this.P = yg0Var2;
                yg0Var2.setRoundRadius(cn.M(41.0f));
                frameLayout.addView(yg0Var2, mgf.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new vj6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(cn.o());
                this.r[i8].setSingleLine();
                vj6 vj6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                vj6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], mgf.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i8] = new vj6(context, null);
                this.H[i8].setTextColor(l8c.u0(l8c.d5, h8cVar));
                this.H[i8].setTextSize(1, 14.0f);
                n9c.G(this.H[i8], l8c.Rc, h8cVar);
                this.H[i8].setLineSpacing(cn.M(2.0f), 1.0f);
                this.H[i8].setDisablePaddingsOffsetY(true);
                this.H[i8].setSingleLine();
                this.H[i8].setGravity(17);
                this.H[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i8], mgf.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                ldb ldbVar = new ldb(context, h8cVar);
                this.Q = ldbVar;
                this.f[i8].addView(ldbVar, mgf.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = mgf.d(-1, -2.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new vj6(context, null);
                vj6[] vj6VarArr = this.r;
                if (i8 == 3) {
                    vj6VarArr[i8].setTextColor(-1);
                } else {
                    vj6VarArr[i8].setTextColor(l8c.u0(l8c.d5, h8cVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(cn.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], mgf.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, mgf.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, mgf.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i8] = new vj6(context, null);
                    vj6[] vj6VarArr2 = this.H;
                    if (i8 == 3) {
                        vj6VarArr2[i8].setTextColor(l8c.q1(0.75f, -1));
                    } else {
                        vj6VarArr2[i8].setTextColor(l8c.u0(l8c.d5, h8cVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    n9c.G(this.H[i8], l8c.Rc, h8cVar);
                    this.H[i8].setLineSpacing(cn.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i8], mgf.e(-2, -2, 17));
                    this.y.addView(this.T, mgf.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    LinearLayout.LayoutParams t = mgf.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.H[i8] = new vj6(context, null);
                    vj6[] vj6VarArr3 = this.H;
                    if (i8 == 3) {
                        vj6VarArr3[i8].setTextColor(l8c.q1(0.75f, -1));
                    } else {
                        vj6VarArr3[i8].setTextColor(l8c.u0(l8c.d5, h8cVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    n9c.G(this.H[i8], l8c.Rc, h8cVar);
                    this.H[i8].setLineSpacing(cn.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    vj6 vj6Var3 = this.H[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    LinearLayout.LayoutParams t2 = mgf.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(vj6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.g0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = cn.M(f3);
                this.J[i8] = new o75(context);
                this.J[i8].setVisibility(8);
                this.J[i8].setPadding(cn.M(30.0f), cn.M(2.0f), cn.M(30.0f), cn.M(2.0f));
                if (i8 == 0) {
                    this.K = this.J[i8].getTextPaint();
                }
                this.f[i8].addView(this.J[i8], mgf.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.L, mgf.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = mgf.d(-1, -2.0f, j38.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, mgf.d(j38.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        beb bebVar = new beb(context);
        this.c = bebVar;
        addView(bebVar, mgf.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(l8c.I(cn.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        anf.a(imageView);
        addView(imageView, mgf.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new qr3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(l8c.d0(553648127, 1, -1));
        anf.a(imageView2);
        if (qabVar != null) {
            addView(imageView2, mgf.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(qabVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(xo6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(l8c.d0(553648127, 1, -1));
        anf.a(imageView3);
        addView(imageView3, mgf.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        x85 x85Var = new x85(context);
        this.n = x85Var;
        x85Var.b(xo6.M0(2131749617, null), true);
        z85 z85Var = x85Var.a;
        if (z85Var.w == null) {
            ojb ojbVar = new ojb(2, 12);
            z85Var.w = ojbVar;
            ojbVar.h = 5.0f;
        }
        z85Var.g();
        x85Var.setScaleX(1.2f);
        x85Var.setScaleY(1.2f);
        addView(x85Var, mgf.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        x85Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new feb(this, (byte) 1));
        this.F0.addListener(new geb(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(m93.g);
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
                i2 = or2.l(or2.p(or2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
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
            return or2.l(or2.p(or2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = or2.l(or2.p(or2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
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
        return or2.l(or2.p(or2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = or2.f(this.D0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        pn[] pnVarArr = this.B0;
        pnVarArr[1].k(Integer.valueOf(f5));
        gab.a(canvas, 0, pnVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(odb odbVar) {
        View[] viewArr;
        float f;
        vj6[] vj6VarArr;
        float a;
        int i;
        boolean z;
        this.f0 = odbVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = odbVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? odbVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? odbVar.a(1) : 0.0f);
        ImageView imageView = this.U;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || odbVar.b != 2) && (stargiftattributebackdropArr[1] == null || odbVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.a0;
        float a3 = odbVar.a(0);
        byte b = odbVar.b;
        float X1 = cn.X1(false, z2, a3);
        ImageView imageView2 = this.W;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.b0;
        int i3 = -1;
        h8c h8cVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.b0 = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(l8c.d0(553648127, 1, -1));
            } else {
                n9c.s(imageView2, l8c.D5, h8cVar, PorterDuff.Mode.SRC_IN);
                int i4 = l8c.c6;
                l4a d0 = l8c.d0(l8c.u0(i4, h8cVar), 1, -1);
                j9c M = n9c.M(i4);
                imageView2.setBackground(d0);
                n9c.j(imageView2, d0, null, M, h8cVar);
            }
        }
        if (this.o0) {
            f = 1.0f;
        } else {
            float X12 = cn.X1(false, this.R, odbVar.a(0));
            TextView textView = this.T;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(cn.V1(0.4f, this.R ? 1.0f : 0.4f, odbVar.a(0)));
            textView.setScaleY(cn.V1(0.4f, this.R ? 1.0f : 0.4f, odbVar.a(0)));
            textView.setVisibility(!this.R ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = l8c.u0(l8c.d5, h8cVar);
        int i5 = 0;
        while (true) {
            vj6VarArr = this.H;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? u0 : i3);
            vj6 vj6Var = vj6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? u0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = or2.f(this.D0, i6, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            vj6Var.setTextColor(i);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (stargiftattributebackdrop4 != null) {
                z = (cn.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == cn.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, cn.M(18.0f));
                    layoutParamsArr[i5].topMargin = cn.M(184.0f);
                }
            } else {
                z = (cn.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == cn.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, cn.M(3.0f));
                    layoutParamsArr[i5].topMargin = cn.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
            layoutParamsArr2[i5].topMargin = cn.M((i5 == 1 ? 7.33f : stargiftattributebackdropArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    vj6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = cn.M(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(l8c.Z(M2, stargiftattributebackdrop5 == null ? 553648127 : or2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        vj6 vj6Var2 = vj6VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            u0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        vj6Var2.setTextColor(u0);
        yg0[] yg0VarArr = this.d;
        yg0 yg0Var = yg0VarArr[0];
        odb odbVar2 = this.f0;
        yg0Var.setAlpha(Math.max((odbVar2.b(0) && odbVar2.b(2)) ? f : Math.max(odbVar2.a(0), odbVar2.a(2)), this.f0.a(3)));
        yg0VarArr[1].setAlpha((f - this.D0) * odbVar.a(1));
        yg0VarArr[2].setAlpha(odbVar.a(1) * this.D0);
        float f2 = this.S ? 0.9f : f;
        float V1 = cn.V1(f2, this.r0, odbVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(cn.V1(f2, this.r0, odbVar.a(2)));
        frameLayout.setTranslationX(odbVar.a(2) * this.p0);
        frameLayout.setTranslationY((odbVar.a(2) * this.q0) + (odbVar.a(1) * cn.M(16.0f)));
        View view = viewArr[2];
        byte b2 = odbVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.k0 || !this.f0.b(0)) ? 8 : 0;
            x85 x85Var = this.n;
            x85Var.setVisibility(i7);
            x85Var.setAlpha(this.f0.a(0));
            int i8 = odbVar.a(4) <= 0.0f ? 8 : 0;
            ldb ldbVar = this.Q;
            ldbVar.setVisibility(i8);
            ldbVar.setAlpha(odbVar.a(4));
            invalidate();
        }
        a = (f - odbVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.k0) {
        }
        x85 x85Var2 = this.n;
        x85Var2.setVisibility(i7);
        x85Var2.setAlpha(this.f0.a(0));
        if (odbVar.a(4) <= 0.0f) {
        }
        ldb ldbVar2 = this.Q;
        ldbVar2.setVisibility(i8);
        ldbVar2.setAlpha(odbVar.a(4));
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
        ieb iebVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        beb bebVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = cn.M(80.0f) + cn.Y1(this.f0.a(1), cn.M(8.0f), cn.M(24.0f));
        odb odbVar = this.f0;
        float max = ((odbVar.b(0) && odbVar.b(2)) || (odbVar.b(2) && odbVar.b(3)) || (odbVar.b(3) && odbVar.b(0))) ? 1.0f : Math.max(odbVar.a(0), Math.max(odbVar.a(2), odbVar.a(3)));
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
                iArr6[i2] = or2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        beb bebVar2 = this.c;
        if (bebVar2.s == null && bebVar2.w == null && bebVar2.x == null) {
            iebVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            bebVar = bebVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            vdb vdbVar = bebVar2.s;
            float f10 = bebVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            iebVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            bebVar2.a(canvas2, vdbVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            bebVar2.a(canvas2, bebVar2.w, bebVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            bebVar2.a(canvas2, bebVar2.x, bebVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            bebVar = bebVar2;
            iebVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            odb odbVar2 = iebVar.f0;
            float max2 = (odbVar2.b(0) && odbVar2.b(3)) ? 1.0f : Math.max(odbVar2.a(0), odbVar2.a(3));
            pn[] pnVarArr = iebVar.B0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                pnVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                gab.a(canvas, 0, pnVarArr[0], iebVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (iebVar.f0.a(2) > f7) {
                canvas.save();
                pnVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = cn.P;
                LinearLayout[] linearLayoutArr = iebVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = iebVar.O;
                float x2 = frameLayout.getX() + x;
                yg0 yg0Var = iebVar.P;
                rectF.set(yg0Var.getX() + x2, yg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), yg0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + yg0Var.getWidth(), yg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + yg0Var.getHeight());
                gab.c(canvas, pnVarArr[0], iebVar.getWidth(), f12 * 0.7f, 1.0f, rectF, iebVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                bg9[] bg9VarArr = iebVar.M;
                if (i4 > bg9VarArr.length) {
                    break;
                }
                bg9 bg9Var = i4 < bg9VarArr.length ? bg9VarArr[i4] : iebVar.N;
                int[] iArr10 = iArr2;
                if (l8c.G1(bg9Var.getBackground(), iArr10[Utilities.j(Math.round((((bg9Var.getWidth() / f8) + bg9Var.getX()) / iebVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    bg9Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = iebVar.w;
            if (textView != null && iebVar.x != i5) {
                iebVar.x = i5;
                textView.setTextColor(i5);
                l8c.G1(textView.getBackground(), i6, false);
            }
            if (bebVar.s != null || bebVar.w != null || bebVar.x != null) {
                iebVar.H[0].setTextColor(i5);
            }
            if (iebVar.f0.a(2) > f7) {
                if (iebVar.H0 == null) {
                    iebVar.H0 = new ojb(i, 12);
                }
                FrameLayout frameLayout2 = iebVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = iebVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                iebVar.H0.g(rectF2);
                iebVar.H0.d();
                iebVar.H0.a(canvas2, l8c.q1(iebVar.f0.a(2), -1));
                iebVar.invalidate();
            }
        }
        if (iebVar.f0.a(1) > f7) {
            iebVar.c(f4, f3, iebVar.getWidth(), iebVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cn.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, cn.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
        jl resellAmount;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        this.R = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        z8c z8cVar = this.L;
        vj6[] vj6VarArr = this.H;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) ygb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) ygb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            vj6VarArr[0].setTextSize(1, 13.0f);
            z8cVar.setVisibility(z6 ? 0 : 8);
            bg9[] bg9VarArr = this.M;
            bg9VarArr[2].setVisibility(0);
            if (z6) {
                bg9 bg9Var = bg9VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750303;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750306;
                }
                bg9Var.a(i3, xo6.M0(i4, null), false);
            }
            CharSequence charSequence = this.l0;
            float f = 1.0f;
            TextView textView = this.T;
            if (charSequence != null) {
                this.R = true;
                textView.setText(charSequence);
                int M = cn.M(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(l8c.Z(M, or2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !meb.D1(hwc.w0, starGift)) {
                this.R = true;
                boolean p = z98.p(starGift);
                kl klVar = kl.b;
                if (p && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(klVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? klVar : kl.a);
                }
                kl klVar2 = resellAmount.a;
                i = 2;
                boolean z8 = false;
                textView.setText(djb.B1(xo6.V(null, null, 2131749526, djb.f1(klVar2 == klVar, "⭐️ " + ((Object) djb.P0(resellAmount.q(), 1.0f, ',')), resellAmount.a == klVar ? 1.3f : 1.13f, null)), klVar2 == klVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(l8c.Z(cn.M(12.0f), or2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (meb.F1(hwc.w0, km3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new eeb(this, (byte) 1));
                    anf.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.n0 = z;
                m();
                bg9 bg9Var2 = bg9VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                bg9Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    bg9VarArr[i].a(R.drawable.filled_share, xo6.M0(2131750319, null), z9);
                    bg9VarArr[i].setOnClickListener(this.c0);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.d0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        bg9VarArr[i].a(R.drawable.filled_gift_sell_off, xo6.M0(2131750313, null), z10);
                        bg9VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        bg9VarArr[i].a(R.drawable.filled_gift_sell_on, xo6.M0(2131750327, null), z11);
                        bg9VarArr[i].setOnClickListener(onClickListener);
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
            bg9 bg9Var22 = bg9VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            bg9Var22.setAlpha(f);
            if (z) {
            }
            this.k0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            stargiftattributebackdropArr[0] = null;
            vj6VarArr[0].setTextSize(1, 14.0f);
            this.k0 = false;
            z8cVar.setVisibility(8);
        }
        e(i2, stargiftattributebackdropArr[i2]);
        yg0[] yg0VarArr = this.d;
        djb.n1(yg0VarArr[i2].getImageReceiver(), starGift, j38.p2);
        if (this.S) {
            yg0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (TL_stars.starGiftAttributeModel) ygb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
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
            return linearLayoutArr[0].getMeasuredHeight() + cn.M(160.0f) + cn.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + cn.M(160.0f) + cn.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(2)) {
            M = cn.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.f0.d(3)) {
                if (!this.f0.d(4)) {
                    return 0;
                }
                ldb ldbVar = this.Q;
                return ldbVar.getMeasuredHeight() > 0 ? ldbVar.getMeasuredHeight() : cn.M(550.0f);
            }
            M = cn.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        int M = cn.M(160.0f) + cn.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.f0.a(4) * (this.Q.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : cn.M(550.0f))) + (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + cn.M(160.0f) + cn.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f))) + (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + cn.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + cn.M(160.0f) + cn.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f))) + (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        float f = this.D0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        return f > 0.5f ? stargiftattributebackdropArr[2] : stargiftattributebackdropArr[1];
    }

    public yg0 getUpgradeImageView() {
        float f = this.D0;
        yg0[] yg0VarArr = this.d;
        return f > 0.5f ? yg0VarArr[2] : yg0VarArr[1];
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
        o75 o75Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        vj6[] vj6VarArr = this.H;
        vj6 vj6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                vj6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    vj6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                vj6Var.setText(spannableStringBuilder2);
                vj6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    vj6VarArr[i].setVisibility(8);
                }
            }
            o75[] o75VarArr = this.J;
            o75Var = o75VarArr[i];
            if (o75Var == null) {
                o75Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                o75VarArr[i].setUser(tLObject);
                o75VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        vj6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            vj6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        vj6Var.setVisibility(8);
        textView.setVisibility(8);
        o75[] o75VarArr2 = this.J;
        o75Var = o75VarArr2[i];
        if (o75Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        z8c z8cVar = this.L;
        z8cVar.setVisibility(0);
        bg9[] bg9VarArr = this.M;
        bg9VarArr[0].setAlpha(1.0f);
        bg9VarArr[0].a(R.drawable.filled_gift_send, xo6.M0(2131750314, null), false);
        bg9VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        bg9 bg9Var = this.N;
        bg9Var.setVisibility(i);
        bg9Var.setOnClickListener(onClickListener2);
        bg9VarArr[1].a(R.drawable.filled_crown_on, xo6.M0(2131750306, null), false);
        bg9VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) bg9VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        bg9VarArr[2].setVisibility(8);
        z8cVar.requestLayout();
    }

    public final void l() {
        vj6[] vj6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        vj6 vj6Var;
        int i;
        vj6[] vj6VarArr2 = this.r;
        if (vj6VarArr2 == null || (vj6VarArr = this.H) == null || (stargiftattributebackdropArr = this.g0) == null) {
            return;
        }
        int u0 = l8c.u0(l8c.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            vj6 vj6Var2 = vj6VarArr2[i2];
            if (vj6Var2 != null && vj6VarArr[i2] != null) {
                vj6Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? u0 : -1);
                vj6 vj6Var3 = vj6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? u0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? u0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = or2.f(this.D0, i3, stargiftattributebackdrop3 == null ? u0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                vj6Var3.setTextColor(i);
            }
        }
        if (vj6VarArr.length <= 2 || (vj6Var = vj6VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            u0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        vj6Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.n0;
        bg9[] bg9VarArr = this.M;
        if (z || this.m0) {
            bg9VarArr[0].setAlpha(1.0f);
            bg9VarArr[0].a(R.drawable.filled_gift_send, xo6.M0(2131750314, null), false);
            return;
        }
        bg9VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new pr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131750314, null));
        bg9VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.r0 = cn.O(33.33f) / cn.O(160.0f);
        float f = -this.b.getLeft();
        vj6[] vj6VarArr = this.r;
        this.p0 = ((((Math.min(vj6VarArr[2].getPaint().measureText(vj6VarArr[2].getText().toString()), vj6VarArr[2].getWidth()) + vj6VarArr[2].getWidth()) / 2.0f) + (vj6VarArr[2].getX() + f)) + cn.M(24.0f)) - (cn.M(126.67f) / 2.0f);
        this.q0 = (cn.M(124.0f) + (-r0.getTop())) - (cn.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn[] pnVarArr = this.B0;
        pnVarArr[0].a();
        pnVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn[] pnVarArr = this.B0;
        pnVarArr[0].b();
        pnVarArr[1].b();
        cn.r(this.t0);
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

    public void setPreviewAttributes(lab labVar) {
        odb odbVar = this.f0;
        if (odbVar != null && odbVar.b == 1 && isAttachedToWindow()) {
            cn.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            yg0[] yg0VarArr = this.d;
            vj9 x = yg0VarArr[2 - i].getImageReceiver().x();
            vj9 x2 = yg0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = labVar.a;
            this.g0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, labVar.b, true);
            int i3 = this.C0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = labVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            djb.m1(yg0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.C0 + 1].document, j38.p2);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new feb(this, (byte) 0));
            this.s0.addListener(new geb(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(m93.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.h0 = new bh0(ygb.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.i0 = new bh0(ygb.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.j0 = new bh0(ygb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.i0.e(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.h0.e();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        yg0[] yg0VarArr = this.d;
        djb.m1(yg0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, j38.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.j0.e();
        this.g0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.h0.f;
        djb.m1(yg0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, j38.p2);
        adb adbVar = this.t0;
        cn.r(adbVar);
        cn.h3(adbVar, 2500L);
        invalidate();
    }

    public void setResellPrice(jl jlVar) {
        boolean l = jlVar.l();
        kl klVar = jlVar.a;
        this.R = !l;
        vj6[] vj6VarArr = this.H;
        TextView textView = this.T;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).setListener(new geb(this, (byte) 2)).setListener(new geb(this, (byte) 1)).start();
            vj6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(m93Var).start();
        } else {
            kl klVar2 = kl.b;
            textView.setText(djb.B1(xo6.V(null, null, 2131749526, djb.f1(klVar == klVar2, "⭐️ " + ((Object) djb.P0(jlVar.q(), 1.0f, ',')), klVar == klVar2 ? 1.3f : 0.9f, null)), klVar == klVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.g0[0];
            textView.setBackground(l8c.Z(cn.M(12.0f), or2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            m93 m93Var2 = m93.h;
            duration2.setInterpolator(m93Var2).setListener(new geb(this, (byte) 0)).start();
            vj6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(m93Var2).start();
        }
        boolean z = this.R;
        bg9[] bg9VarArr = this.M;
        if (z) {
            bg9VarArr[2].a(R.drawable.filled_gift_sell_off, xo6.M0(2131750313, null), true);
        } else {
            bg9VarArr[2].a(R.drawable.filled_gift_sell_on, xo6.M0(2131750327, null), true);
        }
        bg9VarArr[2].setOnClickListener(this.d0);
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
        bg9 bg9Var = this.M[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742541;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742549;
        }
        bg9Var.a(i, xo6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.M[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = uwc.r((TLRPC.User) tLObject);
            H = xo6.M0(2131747388, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = hh2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? xo6.H(',', "Subscribers", i) : xo6.M0(2131751313, null) : i > 1 ? xo6.H(',', "Members", i) : xo6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        le0 le0Var = new le0((h8c) null);
        le0Var.k(tLObject);
        this.P.g(tLObject, le0Var);
        this.r[2].setText(str);
        this.H[2].setText(H);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
