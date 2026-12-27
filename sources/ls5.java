// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ls5 extends View {
    public final int[] A0;
    public final oi B0;
    public ValueAnimator C0;
    public float D0;
    public final o71 E0;
    public final Rect F0;
    public final RectF G0;
    public float H;
    public final RectF H0;
    public float I;
    protected final Path I0;
    public final Paint J;
    public float J0;
    public CharSequence K;
    public float K0;
    public final hp L;
    public float L0;
    public boolean M;
    public float M0;
    public final TextPaint N;
    public boolean N0;
    public Layout.Alignment O;
    public boolean O0;
    public StaticLayout P;
    public boolean P0;
    public wn Q;
    private Path Q0;
    public float R;
    public float R0;
    public float S;
    public Paint S0;
    public float T;
    public Paint T0;
    public final kj6 U;
    public LinearGradient U0;
    public float V;
    public Matrix V0;
    public float W;
    public LinearGradient W0;
    public long X0;
    public f08 Y0;
    public RenderNode Z0;
    public byte a;
    public boolean a0;
    public float a1;
    public float b;
    public boolean b0;
    public final int[] b1;
    public float c;
    public boolean c0;
    public final int[] c1;
    public long d;
    public final go d0;
    public Paint d1;
    public boolean e;
    public f3a e0;
    public Paint e1;
    public final boolean f;
    public Paint f0;
    public Paint f1;
    public Drawable g0;
    public Paint g1;
    public int h;
    public float h0;
    public Paint h1;
    public int i0;
    private final Path i1;
    public int j0;
    public float j1;
    public int k0;
    public float k1;
    public boolean l0;
    public float l1;
    public float m0;
    public final RectF m1;
    public Drawable n;
    public float n0;
    public oj6 n1;
    public int o0;
    public eo0 p0;
    public final float q0;
    public boolean r;
    public final float r0;
    public boolean s;
    public final float s0;
    public final float t0;
    public Runnable u0;
    public View v0;
    public float w;
    public float w0;
    public final RectF x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ls5(Context context, int i) {
        super(context);
        this.b = 0.5f;
        this.c = 0.0f;
        this.d = 3500L;
        this.e = true;
        this.f = true;
        this.h = -1;
        this.s = true;
        this.w = an.M(8.0f);
        this.x = new RectF(an.M(11.0f), an.M(6.0f), an.M(11.0f), an.M(7.0f));
        this.y = an.M(2.0f);
        this.H = an.M(7.0f);
        this.I = an.M(6.0f);
        Paint paint = new Paint(1);
        this.J = paint;
        TextPaint textPaint = new TextPaint(1);
        this.N = textPaint;
        this.O = Layout.Alignment.ALIGN_NORMAL;
        this.U = new kj6();
        this.a0 = true;
        this.b0 = true;
        c93 c93Var = c93.h;
        this.d0 = new go(350L, this, c93Var);
        this.i0 = an.M(2.0f);
        this.q0 = an.O(4.0f);
        this.r0 = an.O(4.0f);
        this.s0 = an.O(5.0f);
        this.t0 = an.O(2.0f);
        this.w0 = Float.NaN;
        this.A0 = new int[2];
        this.B0 = new oi(this, (byte) 4);
        this.D0 = 1.0f;
        this.E0 = new o71(this, 2.0f, 5.0f);
        this.F0 = new Rect();
        this.G0 = new RectF();
        this.H0 = new RectF();
        this.I0 = new Path();
        this.O0 = true;
        this.a1 = -1.0f;
        this.b1 = new int[2];
        this.c1 = new int[2];
        this.i1 = new Path();
        this.k1 = an.O(2.5f);
        this.l1 = an.O(4.0f);
        this.m1 = new RectF();
        this.a = i;
        paint.setColor(-433575896);
        paint.setPathEffect(new CornerPathEffect(this.w));
        hp hpVar = new hp(true, true, false);
        this.L = hpVar;
        hpVar.n(0.4f, 320L, c93Var);
        hpVar.setCallback(this);
        x(14.0f);
        hpVar.u(-1);
        textPaint.setColor(-1);
    }

    public static int a(CharSequence charSequence, TextPaint textPaint) {
        if (TextUtils.indexOf(charSequence, '\n') >= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int length = charSequence.length() / 2;
        float f = 0.0f;
        int i = 0;
        int i2 = -1;
        float f2 = 0.0f;
        float f3 = Float.MAX_VALUE;
        float f4 = 0.0f;
        while (i < 10) {
            while (length > 0 && length < charSequence.length() && charSequence.charAt(length) != ' ') {
                length += i2;
            }
            f4 = h(charSequence.subSequence(0, length), textPaint);
            f2 = h(an.q1(charSequence.subSequence(length, charSequence.length())), textPaint);
            if (f4 != f || f2 != f3) {
                if (f4 < f2) {
                    length++;
                    i2 = 1;
                } else {
                    length--;
                    i2 = -1;
                }
                if (length <= 0 || length >= charSequence.length()) {
                    break;
                }
                i++;
                f = f4;
                f3 = f2;
            } else {
                break;
            }
        }
        return (int) Math.ceil(Math.max(f4, f2));
    }

    public static CharSequence b(CharSequence charSequence, TextPaint textPaint) {
        int i;
        if (TextUtils.indexOf(charSequence, '\n') < 0) {
            int length = charSequence.length() / 2;
            float f = Float.MAX_VALUE;
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            float f2 = 0.0f;
            float f3 = Float.MAX_VALUE;
            while (i2 < 10) {
                while (length > 0 && length < charSequence.length() && charSequence.charAt(length) != ' ') {
                    length += i3;
                }
                float h = h(charSequence.subSequence(0, length), textPaint);
                float h2 = h(an.q1(charSequence.subSequence(length, charSequence.length())), textPaint);
                if (length > 0 && length < charSequence.length() && Math.max(h, h2) < f) {
                    f = Math.max(h, h2);
                    i4 = length;
                }
                if (h != f2 || h2 != f3) {
                    if (h < h2) {
                        length++;
                        i = 1;
                    } else {
                        length--;
                        i = -1;
                    }
                    if (length <= 0 || length >= charSequence.length()) {
                        break;
                    }
                    i2++;
                    f2 = h;
                    i3 = i;
                    f3 = h2;
                } else {
                    break;
                }
            }
            if (i4 >= 0) {
                return TextUtils.concat(an.q1(charSequence.subSequence(0, i4)), "\n", an.q1(charSequence.subSequence(i4, charSequence.length())));
            }
        }
        return charSequence;
    }

    private int getTextMaxWidth() {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        RectF rectF = this.x;
        int i = measuredWidth - ((int) (rectF.left + rectF.right));
        int i2 = this.h;
        if (i2 > 0) {
            i = Math.min(i2, i);
        }
        return Math.max(0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static float h(CharSequence charSequence, TextPaint textPaint) {
        float f = 0.0f;
        if (charSequence == null) {
            return 0.0f;
        }
        if (!(charSequence instanceof Spanned)) {
            return textPaint.measureText(charSequence.toString());
        }
        Spanned spanned = (Spanned) charSequence;
        wae[] waeVarArr = (wae[]) spanned.getSpans(0, charSequence.length(), wae.class);
        ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) spanned.getSpans(0, charSequence.length(), ReplacementSpan.class);
        int i = 0;
        int i2 = 0;
        while (i < replacementSpanArr.length) {
            ReplacementSpan replacementSpan = replacementSpanArr[i];
            TextPaint textPaint2 = textPaint;
            i2 = (int) (Math.max(0.0f, replacementSpan.getSize(textPaint2, r10, r11, r12, textPaint.getFontMetricsInt()) - textPaint2.measureText(spanned, spanned.getSpanStart(replacementSpan), spanned.getSpanEnd(replacementSpan))) + i2);
            i++;
            textPaint = textPaint2;
            charSequence = charSequence;
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint3 = textPaint;
        if (waeVarArr == null || waeVarArr.length == 0) {
            return textPaint3.measureText(charSequence2.toString()) + i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < waeVarArr.length; i4++) {
            int spanStart = spanned.getSpanStart(waeVarArr[i4]);
            int spanEnd = spanned.getSpanEnd(waeVarArr[i4]);
            int max = Math.max(i3, spanStart);
            if (max - i3 > 0) {
                f += textPaint3.measureText(spanned, i3, max);
            }
            i3 = Math.max(max, spanEnd);
            if (i3 - max > 0) {
                Typeface typeface = textPaint3.getTypeface();
                textPaint3.setTypeface(waeVarArr[i4].a);
                float measureText = textPaint3.measureText(spanned, max, i3) + f;
                textPaint3.setTypeface(typeface);
                f = measureText;
            }
        }
        int max2 = Math.max(i3, charSequence2.length());
        if (max2 - i3 > 0) {
            f += textPaint3.measureText(spanned, i3, max2);
        }
        return f + i2;
    }

    public final void A(View view, boolean z) {
        boolean z2 = this.c0 && this.v0 == view;
        this.v0 = view;
        this.w0 = Float.NaN;
        B();
        if (z2) {
            return;
        }
        y();
        if (z) {
            return;
        }
        this.d0.a(true);
    }

    public final void B() {
        float f;
        float f2;
        if (getParent() instanceof View) {
            if (this.v0 == null && Float.isNaN(this.w0)) {
                return;
            }
            if (!isLaidOut()) {
                post(new oi(this, (byte) 5));
                return;
            }
            View view = this.v0;
            if (view != null) {
                int[] iArr = this.A0;
                view.getLocationInWindow(iArr);
                float f3 = iArr[0];
                float f4 = iArr[1];
                ((View) getParent()).getLocationInWindow(iArr);
                float f5 = f3 - iArr[0];
                float f6 = f4 - iArr[1];
                int width = this.v0.getWidth();
                int height = this.v0.getHeight();
                float f7 = f5 + this.z0;
                byte b = this.a;
                if (b != 0) {
                    float f8 = this.y0;
                    if (b == 1) {
                        f = (width / 2.0f) + f7;
                        f2 = f6 + height + f8;
                    } else if (b != 2) {
                        f = (width / 2.0f) + f7;
                        f2 = f6 - f8;
                    } else {
                        f = f7 - f8;
                    }
                } else {
                    f = this.y0 + f7 + width;
                }
                f2 = f6 + (height / 2.0f);
            } else {
                f = this.w0;
                f2 = this.x0;
            }
            byte b2 = this.a;
            if (b2 == 0) {
                setTranslationX(f - (getPaddingLeft() + getLeft()));
                q(0.0f, (f2 - getTop()) - getPaddingTop());
            } else if (b2 == 1) {
                setTranslationY(f2 - (getPaddingTop() + getTop()));
                q(0.0f, (f - getLeft()) - getPaddingLeft());
            } else if (b2 != 2) {
                setTranslationY(f2 - ((getHeight() + getTop()) - getPaddingBottom()));
                q(0.0f, (f - getLeft()) - getPaddingLeft());
            } else {
                setTranslationX(f - ((getWidth() + getLeft()) - getPaddingRight()));
                q(0.0f, (f2 - getTop()) - getPaddingTop());
            }
        }
    }

    public void c(Canvas canvas, float f) {
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        int i4;
        if (this.Y0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && this.Y0.getWidth() > 0 && getWidth() > 0) {
            Rect rect = this.F0;
            if (!rect.isEmpty()) {
                float O = an.O(12.0f);
                RenderNode renderNode = this.Z0;
                if (renderNode == null) {
                    renderNode = new RenderNode("hintFrosted");
                    this.Z0 = renderNode;
                }
                if (this.a1 != O) {
                    this.a1 = O;
                    renderNode.setRenderEffect(RenderEffect.createBlurEffect(O, O, Shader.TileMode.CLAMP));
                }
                int i5 = ((int) (O * 2.0f)) + 1;
                int i6 = rect.left - i5;
                int i7 = rect.top - i5;
                int i8 = i5 << 1;
                int width = rect.width() + i8;
                int height = rect.height() + i8;
                this.Y0.getLocationInWindow(this.b1);
                getLocationInWindow(this.c1);
                this.Z0.setPosition(0, 0, width, height);
                RecordingCanvas beginRecording = this.Z0.beginRecording(width, height);
                beginRecording.drawColor(fqd.v0(null, fqd.X5, false));
                beginRecording.translate((r12[0] - r6[0]) - i6, (r12[1] - r6[1]) - i7);
                this.Y0.draw(beginRecording);
                this.Z0.endRecording();
                if (this.d1 == null) {
                    this.d1 = new Paint(1);
                    Paint paint = new Paint();
                    this.e1 = paint;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    this.f1 = new Paint(1);
                    Paint paint2 = new Paint(1);
                    this.g1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.h1 = new Paint(1);
                }
                Path path = this.i1;
                path.rewind();
                float f5 = this.w;
                Path.Direction direction = Path.Direction.CW;
                RectF rectF = this.G0;
                path.addRoundRect(rectF, f5, f5, direction);
                byte b = this.a;
                if (b == 1) {
                    f2 = rectF.top;
                    f3 = -1.0f;
                } else {
                    if (b != 3) {
                        i3 = height;
                        i4 = i6;
                        i2 = i7;
                        i = width;
                        f4 = 255.0f;
                        this.h1.setPathEffect(null);
                        this.h1.setColor(16777216);
                        this.h1.setShadowLayer(an.O(8.0f), 0.0f, an.O(4.0f), fqd.q1(f, 520093696));
                        canvas.drawPath(this.i1, this.h1);
                        this.d1.setPathEffect(null);
                        this.d1.setColor(-16777216);
                        this.d1.setAlpha((int) (f * f4));
                        int i9 = i4;
                        float f6 = i9;
                        int i10 = i2;
                        float f7 = i10;
                        float f8 = i9 + i;
                        float f9 = i10 + i3;
                        int saveLayer = canvas.saveLayer(f6, f7, f8, f9, null);
                        canvas.drawPath(this.i1, this.d1);
                        canvas.saveLayer(f6, f7, f8, f9, this.e1);
                        canvas.translate(f6, f7);
                        canvas.drawRenderNode(this.Z0);
                        canvas.restoreToCount(saveLayer);
                        this.f1.setPathEffect(null);
                        this.f1.setColor(fqd.q1(f, TLObject.FLAG_31));
                        canvas.drawPath(this.i1, this.f1);
                        this.g1.setStrokeWidth(an.O(0.66f) * 2.0f);
                        this.g1.setColor(fqd.q1(f, 536870911));
                        canvas.save();
                        canvas.clipPath(this.i1);
                        canvas.drawPath(this.i1, this.g1);
                        canvas.restore();
                        d(canvas);
                        return;
                    }
                    f2 = rectF.bottom;
                    f3 = 1.0f;
                }
                float f10 = this.J0;
                float f11 = this.I;
                float f12 = (f3 * f11) + f2;
                f4 = 255.0f;
                float f13 = this.H;
                float f14 = f10 - f13;
                float f15 = f10 + f13;
                i = width;
                float f16 = f3;
                i2 = i7;
                float hypot = (float) Math.hypot(f13, f11);
                float f17 = this.H / hypot;
                float f18 = this.I / hypot;
                float f19 = hypot / 2.0f;
                float min = Math.min(this.l1, f19);
                float min2 = Math.min(this.k1, f19);
                Path path2 = new Path();
                i3 = height;
                float f20 = f14 - min;
                path2.moveTo(f20, f2);
                float f21 = f17 * min;
                i4 = i6;
                float f22 = f18 * f16;
                float f23 = (f22 * min) + f2;
                path2.quadTo(f14, f2, f14 + f21, f23);
                float f24 = f17 * min2;
                float f25 = f12 - (f22 * min2);
                path2.lineTo(f10 - f24, f25);
                path2.quadTo(f10, f12, f24 + f10, f25);
                path2.lineTo(f15 - f21, f23);
                float f26 = min + f15;
                path2.quadTo(f15, f2, f26, f2);
                path2.lineTo(f26, f2 - (an.O(2.0f) * f16));
                path2.lineTo(f20, f2 - (an.O(2.0f) * f16));
                path2.close();
                path.op(path2, Path.Op.UNION);
                this.h1.setPathEffect(null);
                this.h1.setColor(16777216);
                this.h1.setShadowLayer(an.O(8.0f), 0.0f, an.O(4.0f), fqd.q1(f, 520093696));
                canvas.drawPath(this.i1, this.h1);
                this.d1.setPathEffect(null);
                this.d1.setColor(-16777216);
                this.d1.setAlpha((int) (f * f4));
                int i92 = i4;
                float f62 = i92;
                int i102 = i2;
                float f72 = i102;
                float f82 = i92 + i;
                float f92 = i102 + i3;
                int saveLayer2 = canvas.saveLayer(f62, f72, f82, f92, null);
                canvas.drawPath(this.i1, this.d1);
                canvas.saveLayer(f62, f72, f82, f92, this.e1);
                canvas.translate(f62, f72);
                canvas.drawRenderNode(this.Z0);
                canvas.restoreToCount(saveLayer2);
                this.f1.setPathEffect(null);
                this.f1.setColor(fqd.q1(f, TLObject.FLAG_31));
                canvas.drawPath(this.i1, this.f1);
                this.g1.setStrokeWidth(an.O(0.66f) * 2.0f);
                this.g1.setColor(fqd.q1(f, 536870911));
                canvas.save();
                canvas.clipPath(this.i1);
                canvas.drawPath(this.i1, this.g1);
                canvas.restore();
                d(canvas);
                return;
            }
        }
        eo0 eo0Var = this.p0;
        if (eo0Var != null) {
            eo0Var.setAlpha(Math.max(1, (int) (f * 255.0f)));
            this.p0.draw(canvas);
            d(canvas);
            return;
        }
        int i11 = this.o0;
        Paint paint3 = this.J;
        if (i11 != 0) {
            paint3.setShadowLayer(this.m0, 0.0f, this.n0, fqd.q1(f, i11));
        }
        int alpha = paint3.getAlpha();
        paint3.setAlpha((int) (alpha * f));
        canvas.drawPath(this.I0, paint3);
        paint3.setAlpha(alpha);
        d(canvas);
    }

    public final void d(Canvas canvas) {
        if (this.P0) {
            int M = an.M(64.0f);
            float f = uwb.f(this.L0 * 4.0f, M << 1, ((System.currentTimeMillis() - this.X0) % 4000) / 4000.0f, -M);
            this.V0.reset();
            this.V0.postTranslate(this.G0.left + f, 0.0f);
            this.U0.setLocalMatrix(this.V0);
            this.W0.setLocalMatrix(this.V0);
            canvas.drawPath(this.I0, this.S0);
            canvas.drawPath(this.Q0, this.T0);
            invalidate();
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        RectF rectF;
        RectF rectF2;
        float f;
        float f2;
        float f3;
        ls5 ls5Var;
        RectF rectF3;
        float f4;
        float f5;
        float f6;
        Canvas canvas2;
        float f7;
        int paddingBottom;
        if (this.M && this.P == null) {
            return;
        }
        float e = this.d0.e(this.c0 && !this.O0);
        if (this.O0) {
            this.O0 = false;
            invalidate();
        }
        if (e <= 0.0f) {
            eo0 eo0Var = this.p0;
            if (eo0Var != null) {
                eo0Var.setAlpha(0);
                return;
            }
            return;
        }
        boolean z = this.M;
        hp hpVar = this.L;
        float c = z ? this.S : hpVar.c();
        float f8 = this.M ? this.T : hpVar.e;
        if (this.r) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_close_tooltip).mutate();
                this.n = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
            }
            c += this.y + this.n.getIntrinsicWidth();
            f8 = Math.max(this.n.getIntrinsicHeight(), f8);
        }
        if (this.g0 != null) {
            c += this.j0 + this.i0;
            f8 = Math.max(this.k0, f8);
        }
        float f9 = c;
        RectF rectF4 = this.x;
        float f10 = rectF4.left + f9 + rectF4.right;
        float f11 = rectF4.top + f8 + rectF4.bottom;
        boolean z2 = this.N0;
        RectF rectF5 = this.G0;
        if (!z2 || Math.abs(f10 - this.L0) > 0.1f || Math.abs(f11 - this.M0) > 0.1f) {
            Path path = this.I0;
            this.L0 = f10;
            this.M0 = f11;
            rectF = rectF4;
            e(path, f10, f11, 0.0f, rectF5, this.F0);
            if (this.p0 == null) {
                rectF2 = rectF5;
                f = f10;
                f2 = f11;
                f3 = f9;
            } else {
                int round = Math.round(this.I);
                int round2 = Math.round(rectF5.left);
                int round3 = Math.round(rectF5.top);
                int round4 = Math.round(rectF5.right);
                int round5 = Math.round(rectF5.bottom);
                byte b = this.a;
                rectF2 = rectF5;
                if (b == 0) {
                    round2 -= round;
                } else if (b == 1) {
                    round3 -= round;
                } else if (b != 2) {
                    round5 += round;
                } else {
                    round4 += round;
                }
                boolean z3 = b == 0 || b == 2;
                eo0 eo0Var2 = this.p0;
                float f12 = z3 ? this.K0 : this.J0;
                float f13 = round;
                f = f10;
                do0 do0Var = eo0Var2.V;
                int i = do0Var.n;
                f2 = f11;
                float f14 = this.q0;
                f3 = f9;
                float f15 = this.r0;
                if (i != b || do0Var.o != f12 || do0Var.p != f13 || do0Var.q != f14 || do0Var.r != f15) {
                    do0Var.n = b;
                    do0Var.o = f12;
                    do0Var.p = f13;
                    do0Var.q = f14;
                    do0Var.r = f15;
                    do0Var.a();
                    eo0Var2.o();
                    eo0Var2.invalidateSelf();
                }
                this.p0.setBounds(round2, round3, round4, round5);
            }
            if (this.P0) {
                rectF3 = rectF2;
                f4 = f2;
                e(this.Q0, f, f4, this.R0, this.H0, null);
                ls5Var = this;
            } else {
                ls5Var = this;
                rectF3 = rectF2;
                f4 = f2;
            }
        } else {
            ls5Var = this;
            rectF = rectF4;
            f4 = f11;
            rectF3 = rectF5;
            f3 = f9;
        }
        float f16 = ls5Var.f ? e : 1.0f;
        canvas.save();
        if (e < 1.0f && ls5Var.e) {
            float V1 = an.V1(0.75f, 1.0f, e);
            canvas.scale(V1, V1, ls5Var.J0, ls5Var.K0);
        }
        float a = ls5Var.E0.a(0.025f);
        if (a != 1.0f) {
            canvas.scale(a, a, ls5Var.J0, ls5Var.K0);
        }
        if (ls5Var.D0 != 1.0f) {
            byte b2 = ls5Var.a;
            if (b2 == 3) {
                paddingBottom = ls5Var.getPaddingBottom();
            } else if (b2 == 1) {
                paddingBottom = ls5Var.getPaddingTop();
            } else {
                canvas.translate((ls5Var.D0 - 1.0f) * Math.max(b2 == 0 ? ls5Var.getPaddingLeft() : ls5Var.getPaddingRight(), an.M(24.0f)) * (ls5Var.a != 0 ? 1 : -1), 0.0f);
            }
            canvas.translate(0.0f, (ls5Var.D0 - 1.0f) * Math.max(paddingBottom, an.M(24.0f)) * (ls5Var.a != 1 ? 1 : -1));
        }
        RectF rectF6 = an.P;
        rectF6.set(rectF3);
        float f17 = -ls5Var.I;
        rectF6.inset(f17, f17);
        ls5Var.c(canvas, f16);
        f3a f3aVar = ls5Var.e0;
        if (f3aVar != null) {
            f3aVar.setAlpha((int) (f16 * 255.0f));
            ls5Var.e0.setBounds(ls5Var.F0);
            ls5Var.e0.draw(canvas);
        }
        float f18 = ((rectF3.top + rectF.top) + (rectF3.bottom - rectF.bottom)) / 2.0f;
        Drawable drawable = ls5Var.g0;
        if (drawable != null) {
            if (ls5Var.l0) {
                float f19 = (rectF.left / 2.0f) + 0.0f + rectF3.left;
                float f20 = ls5Var.h0 + f18;
                float f21 = ls5Var.k0 / 2.0f;
                f5 = 255.0f;
                drawable.setBounds((int) f19, (int) (f20 - f21), (int) (f19 + ls5Var.j0), (int) (f21 + f20));
                f7 = ls5Var.j0 + ls5Var.i0 + 0.0f;
            } else {
                f5 = 255.0f;
                float f22 = (0.0f + rectF3.right) - (rectF.right / 2.0f);
                float f23 = ls5Var.h0 + f18;
                float f24 = ls5Var.k0 / 2.0f;
                drawable.setBounds((int) (f22 - ls5Var.j0), (int) (f23 - f24), (int) f22, (int) (f24 + f23));
                f7 = 0.0f;
            }
            ls5Var.g0.setAlpha((int) (f16 * f5));
            ls5Var.g0.draw(canvas);
            f6 = f7;
        } else {
            f5 = 255.0f;
            f6 = 0.0f;
        }
        if (ls5Var.M) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, ls5Var.getWidth(), Math.max(ls5Var.getHeight(), f4), (int) (f16 * f5), 31);
            float f25 = ((f6 + rectF3.left) + rectF.left) - ls5Var.R;
            ls5Var.V = f25;
            float f26 = f18 - (ls5Var.T / 2.0f);
            ls5Var.W = f26;
            canvas2.translate(f25, f26);
            if (ls5Var.U.g(canvas2)) {
                ls5Var.invalidate();
            }
            ls5Var.P.draw(canvas2);
            ao.drawAnimatedEmojis(canvas2, ls5Var.P, ls5Var.Q, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2.restore();
        } else {
            canvas2 = canvas;
            CharSequence charSequence = ls5Var.K;
            if (charSequence != null) {
                hpVar.t(charSequence, ls5Var.c0, true);
                ls5Var.K = null;
            }
            float f27 = rectF3.left;
            float f28 = rectF.left;
            float f29 = ls5Var.T / 2.0f;
            hpVar.setBounds((int) (f6 + f27 + f28), (int) (f18 - f29), (int) (f27 + f28 + f3), (int) (f29 + f18));
            hpVar.C = (int) (f16 * f5);
            hpVar.draw(canvas2);
        }
        if (ls5Var.r) {
            if (ls5Var.n == null) {
                Drawable mutate2 = ls5Var.getContext().getResources().getDrawable(R.drawable.msg_mini_close_tooltip).mutate();
                ls5Var.n = mutate2;
                mutate2.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
            }
            ls5Var.n.setAlpha((int) (f16 * f5));
            ls5Var.n.setBounds((int) ((rectF3.right - (rectF.right * 0.66f)) - r1.getIntrinsicWidth()), (int) (rectF3.centerY() - (ls5Var.n.getIntrinsicHeight() / 2.0f)), (int) (rectF3.right - (rectF.right * 0.66f)), (int) ((ls5Var.n.getIntrinsicHeight() / 2.0f) + rectF3.centerY()));
            ls5Var.n.draw(canvas2);
        }
        canvas2.restore();
    }

    public final void e(Path path, float f, float f2, float f3, RectF rectF, Rect rect) {
        float f4;
        float f5 = f / 2.0f;
        float f6 = f2 / 2.0f;
        float min = Math.min(this.w, Math.min(f5, f6));
        byte b = this.a;
        if (b == 1 || b == 3) {
            float i = Utilities.i(an.Y1(this.b, getPaddingLeft(), getMeasuredWidth() - getPaddingRight()) + this.c, getMeasuredWidth() - getPaddingRight(), getPaddingLeft());
            float min2 = Math.min(Math.max(getPaddingLeft(), i - f5) + f, getMeasuredWidth() - getPaddingRight());
            float f7 = min2 - f;
            float f8 = this.H;
            float i2 = Utilities.i(i, (min2 - min) - f8, f7 + min + f8);
            if (this.a == 1) {
                rectF.set(f7, getPaddingTop() + this.I, min2, getPaddingTop() + this.I + f2);
            } else {
                rectF.set(f7, ((getMeasuredHeight() - this.I) - getPaddingBottom()) - f2, min2, (getMeasuredHeight() - this.I) - getPaddingBottom());
            }
            f4 = i2;
        } else {
            float i3 = Utilities.i(an.Y1(this.b, getPaddingTop(), getMeasuredHeight() - getPaddingBottom()) + this.c, getMeasuredHeight() - getPaddingBottom(), getPaddingTop());
            float min3 = Math.min(Math.max(getPaddingTop(), i3 - f6) + f2, getMeasuredHeight() - getPaddingBottom());
            float f9 = min3 - f2;
            float f10 = this.H;
            f4 = Utilities.i(i3, (min3 - min) - f10, f9 + min + f10);
            if (this.a == 0) {
                rectF.set(getPaddingLeft() + this.I, f9, getPaddingLeft() + this.I + f, min3);
            } else {
                rectF.set(((getMeasuredWidth() - getPaddingRight()) - this.I) - f, f9, (getMeasuredWidth() - getPaddingRight()) - this.I, min3);
            }
        }
        float f11 = -f3;
        rectF.inset(f11, f11);
        if (rect != null) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
        path.rewind();
        boolean z = this.s;
        float f12 = rectF.left;
        RectF rectF2 = this.m1;
        if (z) {
            path.moveTo(f12, rectF.bottom);
        } else {
            float f13 = rectF.bottom;
            float f14 = min * 2.0f;
            rectF2.set(f12, f13 - f14, f14 + f12, f13);
            path.arcTo(rectF2, 90.0f, 90.0f);
        }
        if (this.a == 0) {
            path.lineTo(rectF.left, this.H + f4 + an.M(2.0f));
            path.lineTo(rectF.left, this.H + f4);
            path.lineTo(rectF.left - this.I, an.M(1.0f) + f4);
            float f15 = rectF.left - this.I;
            this.J0 = f15;
            this.K0 = f4;
            path.lineTo(f15, f4 - an.M(1.0f));
            path.lineTo(rectF.left, f4 - this.H);
            path.lineTo(rectF.left, (f4 - this.H) - an.M(2.0f));
            if (rect != null) {
                rect.left = (int) (rect.left - this.I);
            }
        }
        boolean z2 = this.s;
        float f16 = rectF.left;
        if (z2) {
            path.lineTo(f16, rectF.top);
        } else {
            float f17 = rectF.top;
            float f18 = min * 2.0f;
            rectF2.set(f16, f17, f16 + f18, f18 + f17);
            path.arcTo(rectF2, 180.0f, 90.0f);
        }
        if (this.a == 1) {
            path.lineTo((f4 - this.H) - an.M(2.0f), rectF.top);
            path.lineTo(f4 - this.H, rectF.top);
            path.lineTo(f4 - an.M(1.0f), rectF.top - this.I);
            this.J0 = f4;
            this.K0 = rectF.top - this.I;
            path.lineTo(an.M(1.0f) + f4, rectF.top - this.I);
            path.lineTo(this.H + f4, rectF.top);
            path.lineTo(this.H + f4 + an.M(2.0f), rectF.top);
            if (rect != null) {
                rect.top = (int) (rect.top - this.I);
            }
        }
        boolean z3 = this.s;
        float f19 = rectF.right;
        if (z3) {
            path.lineTo(f19, rectF.top);
        } else {
            float f20 = min * 2.0f;
            float f21 = rectF.top;
            rectF2.set(f19 - f20, f21, f19, f20 + f21);
            path.arcTo(rectF2, 270.0f, 90.0f);
        }
        if (this.a == 2) {
            path.lineTo(rectF.right, (f4 - this.H) - an.M(2.0f));
            path.lineTo(rectF.right, f4 - this.H);
            path.lineTo(rectF.right + this.I, f4 - an.M(1.0f));
            float f22 = rectF.right + this.I;
            this.J0 = f22;
            this.K0 = f4;
            path.lineTo(f22, an.M(1.0f) + f4);
            path.lineTo(rectF.right, this.H + f4);
            path.lineTo(rectF.right, this.H + f4 + an.M(2.0f));
            if (rect != null) {
                rect.right = (int) (rect.right + this.I);
            }
        }
        boolean z4 = this.s;
        float f23 = rectF.right;
        if (z4) {
            path.lineTo(f23, rectF.bottom);
        } else {
            float f24 = min * 2.0f;
            float f25 = rectF.bottom;
            rectF2.set(f23 - f24, f25 - f24, f23, f25);
            path.arcTo(rectF2, 0.0f, 90.0f);
        }
        if (this.a == 3) {
            path.lineTo(this.H + f4 + an.M(2.0f), rectF.bottom);
            path.lineTo(this.H + f4, rectF.bottom);
            path.lineTo(an.M(1.0f) + f4, rectF.bottom + this.I);
            this.J0 = f4;
            this.K0 = rectF.bottom + this.I;
            path.lineTo(f4 - an.M(1.0f), rectF.bottom + this.I);
            path.lineTo(f4 - this.H, rectF.bottom);
            path.lineTo((f4 - this.H) - an.M(2.0f), rectF.bottom);
            if (rect != null) {
                rect.bottom = (int) (rect.bottom + this.I);
            }
        }
        path.close();
        this.N0 = true;
    }

    public final void f(boolean z) {
        an.r(this.B0);
        Runnable runnable = this.u0;
        if (runnable != null) {
            an.r(runnable);
        }
        this.c0 = false;
        go goVar = this.d0;
        if (!z) {
            goVar.getClass();
            goVar.f(false, 0.0f);
        }
        invalidate();
        Runnable runnable2 = this.u0;
        if (runnable2 != null) {
            an.i3(runnable2, (long) (goVar.c * goVar.g));
        }
        this.U.e(true);
    }

    public final void g(int i, CharSequence charSequence) {
        float f;
        float f2 = this.j1;
        TextPaint textPaint = this.N;
        if (f2 > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            f = this.j1 - (fontMetrics.descent - fontMetrics.ascent);
        } else {
            f = 0.0f;
        }
        this.P = new StaticLayout(charSequence, textPaint, i, this.O, 1.0f, f, false);
        float f3 = i;
        float f4 = 0.0f;
        for (int i2 = 0; i2 < this.P.getLineCount(); i2++) {
            f3 = Math.min(f3, this.P.getLineLeft(i2));
            f4 = Math.max(f4, this.P.getLineRight(i2));
        }
        this.S = Math.max(0.0f, f4 - f3);
        this.T = this.P.getHeight();
        this.R = f3;
        this.Q = ao.update(0, this, this.Q, this.P);
    }

    public View getAnchorView() {
        return this.v0;
    }

    public CharSequence getText() {
        CharSequence charSequence = this.K;
        if (charSequence != null) {
            return charSequence;
        }
        if (!this.M) {
            return this.L.i;
        }
        StaticLayout staticLayout = this.P;
        if (staticLayout != null) {
            return staticLayout.getText();
        }
        return null;
    }

    public TextPaint getTextPaint() {
        return this.M ? this.N : this.L.a;
    }

    public final void i(int i) {
        Paint paint = this.J;
        if (paint.getColor() != i) {
            paint.setColor(i);
            invalidate();
        }
    }

    public final void j(boolean z) {
        this.r = z;
        if (this.M) {
            return;
        }
        this.x.set(an.M(11.0f), an.M(6.0f), an.M(this.r ? 15.0f : 11.0f), an.M(7.0f));
    }

    public final void k(int i) {
        this.P0 = true;
        this.X0 = System.currentTimeMillis();
        this.Q0 = new Path();
        this.R0 = an.O(0.66f) / 2.0f;
        this.S0 = new Paint(1);
        this.T0 = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, an.M(64.0f), 0.0f, new int[]{fqd.q1(0.0f, i), fqd.q1(1.0f, i), fqd.q1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.W0 = linearGradient;
        this.T0.setShader(linearGradient);
        this.U0 = new LinearGradient(0.0f, 0.0f, an.M(64.0f), 0.0f, new int[]{fqd.q1(0.0f, i), fqd.q1(0.5f, i), fqd.q1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.V0 = new Matrix();
        this.S0.setShader(this.U0);
        this.T0.setStyle(Paint.Style.STROKE);
        this.T0.setStrokeJoin(Paint.Join.ROUND);
        this.T0.setStrokeCap(Paint.Cap.ROUND);
        this.T0.setStrokeWidth(an.O(0.66f));
    }

    public final void l(go0 go0Var, jo0 jo0Var) {
        if (jo0Var == null) {
            jo0Var = new jo0(null);
            jo0Var.e = new yz((byte) 13);
            jo0Var.f(872415231, 872415231);
            jo0Var.e(452984831, 452984831);
            jo0Var.d(808661811, 805306368);
            jo0Var.n = an.O(6.0f);
            jo0Var.r = 0.0f;
            jo0Var.f = 1.0f;
            jo0Var.h = 1.0f;
        }
        eo0 c = go0Var.c(this, jo0Var, false);
        this.p0 = c;
        c.setCallback(this);
        this.p0.s(this.w + this.t0);
        this.p0.v((int) this.s0);
        eo0 eo0Var = this.p0;
        eo0Var.V.g = 1.0f;
        eo0Var.o();
        eo0 eo0Var2 = this.p0;
        if (!eo0Var2.U) {
            eo0Var2.U = true;
            eo0Var2.T = null;
            eo0Var2.invalidateSelf();
        }
        this.p0.setAlpha(0);
        this.N0 = false;
        invalidate();
    }

    public final void m() {
        qi9 qi9Var = new qi9(R.raw.fire_on, an.M(34.0f), an.M(34.0f));
        qi9Var.start();
        n(qi9Var);
    }

    public final void n(Drawable drawable) {
        Drawable drawable2 = this.g0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.g0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            Drawable drawable3 = this.g0;
            if (drawable3 instanceof qi9) {
                this.d = Math.max(this.d, ((qi9) drawable3).n());
            }
            this.j0 = this.g0.getIntrinsicWidth();
            this.k0 = this.g0.getIntrinsicHeight();
            this.l0 = true;
        }
    }

    public final void o(float f, float f2, float f3, float f4) {
        this.x.set(an.O(f), an.O(f2), an.O(f3), an.O(f4));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ao.release(this, this.Q);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.c0) {
            B();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.N0 = false;
        int textMaxWidth = getTextMaxWidth();
        hp hpVar = this.L;
        hpVar.N = textMaxWidth;
        boolean z = this.M;
        CharSequence charSequence = this.K;
        if (z) {
            if (charSequence == null) {
                StaticLayout staticLayout = this.P;
                if (staticLayout == null) {
                    return;
                } else {
                    charSequence = staticLayout.getText();
                }
            }
            StaticLayout staticLayout2 = this.P;
            if (staticLayout2 == null || staticLayout2.getWidth() != textMaxWidth) {
                g(textMaxWidth, charSequence);
            }
        } else if (charSequence != null) {
            hpVar.t(charSequence, false, true);
        }
        this.K = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ClickableSpan clickableSpan;
        CharacterStyle characterStyle;
        if ((this.a0 || hasOnClickListeners()) && this.c0) {
            if (this.P != null) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                StaticLayout staticLayout = this.P;
                if (staticLayout != null) {
                    int i = (int) (x - this.V);
                    int i2 = (int) (y - this.W);
                    int lineForVertical = staticLayout.getLineForVertical(i2);
                    float f = i;
                    int offsetForHorizontal = this.P.getOffsetForHorizontal(lineForVertical, f);
                    float lineLeft = this.P.getLineLeft(lineForVertical);
                    if (lineLeft <= f && this.P.getLineWidth(lineForVertical) + lineLeft >= f && i2 >= 0 && i2 <= this.P.getHeight()) {
                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(this.P.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                        if (clickableSpanArr.length != 0 && !an.E1()) {
                            clickableSpan = clickableSpanArr[0];
                            oi oiVar = this.B0;
                            kj6 kj6Var = this.U;
                            if (clickableSpan == null && motionEvent.getAction() == 0) {
                                oj6 oj6Var = new oj6(clickableSpan, null, motionEvent.getX(), motionEvent.getY(), 0);
                                this.n1 = oj6Var;
                                kj6Var.a(oj6Var, null);
                                SpannableString spannableString = new SpannableString(this.P.getText());
                                int spanStart = spannableString.getSpanStart(this.n1.i);
                                int spanEnd = spannableString.getSpanEnd(this.n1.i);
                                dj6 b = this.n1.b();
                                b.d(this.P, spanStart, 0.0f);
                                this.P.getSelectionPath(spanStart, spanEnd, b);
                                invalidate();
                                an.i3(new wt3(this, oj6Var, clickableSpan, (byte) 15), ViewConfiguration.getLongPressTimeout());
                                an.r(oiVar);
                                return true;
                            }
                            if (motionEvent.getAction() == 1) {
                                kj6Var.e(true);
                                invalidate();
                                an.r(oiVar);
                                long j = this.d;
                                if (j > 0) {
                                    an.i3(oiVar, j);
                                }
                                oj6 oj6Var2 = this.n1;
                                if (oj6Var2 != null && (characterStyle = oj6Var2.i) == clickableSpan) {
                                    if (characterStyle != null) {
                                        ((ClickableSpan) characterStyle).onClick(this);
                                    }
                                    this.n1 = null;
                                    return true;
                                }
                                this.n1 = null;
                            }
                            if (motionEvent.getAction() == 3) {
                                kj6Var.e(true);
                                invalidate();
                                an.r(oiVar);
                                long j2 = this.d;
                                if (j2 > 0) {
                                    an.i3(oiVar, j2);
                                }
                                this.n1 = null;
                            }
                        }
                    }
                }
                clickableSpan = null;
                oi oiVar2 = this.B0;
                kj6 kj6Var2 = this.U;
                if (clickableSpan == null) {
                }
                if (motionEvent.getAction() == 1) {
                }
                if (motionEvent.getAction() == 3) {
                }
            }
            if (this.n1 == null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int action = motionEvent.getAction();
                o71 o71Var = this.E0;
                if (action == 0) {
                    if (this.G0.contains(motionEvent.getX() - 0.0f, motionEvent.getY() - 0.0f)) {
                        o71Var.c(true);
                        f3a f3aVar = this.e0;
                        if (f3aVar != null) {
                            f3aVar.setHotspot(x2, y2);
                            this.e0.setState(new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled});
                            return true;
                        }
                    }
                }
                if (motionEvent.getAction() == 1) {
                    if (hasOnClickListeners()) {
                        performClick();
                    } else if (this.a0) {
                        f(true);
                    }
                    o71Var.c(false);
                    f3a f3aVar2 = this.e0;
                    if (f3aVar2 != null) {
                        f3aVar2.setState(new int[0]);
                        return true;
                    }
                } else if (motionEvent.getAction() == 3) {
                    o71Var.c(false);
                    f3a f3aVar3 = this.e0;
                    if (f3aVar3 != null) {
                        f3aVar3.setState(new int[0]);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void p(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - an.M(f2)) >= 1.0f) {
            this.N0 = false;
            invalidate();
        }
        this.b = f;
        this.c = an.M(f2);
    }

    public void q(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - f2) >= 1.0f) {
            this.N0 = false;
            invalidate();
        }
        this.b = f;
        this.c = f2;
    }

    public final void r(boolean z) {
        this.M = z;
        RectF rectF = this.x;
        if (z) {
            rectF.set(an.M(15.0f), an.M(8.0f), an.M(15.0f), an.M(8.0f));
            this.y = an.M(6.0f);
        } else {
            rectF.set(an.M(11.0f), an.M(6.0f), an.M(this.r ? 15.0f : 11.0f), an.M(7.0f));
            this.y = an.M(2.0f);
        }
    }

    public final void s(float f) {
        float M = an.M(f);
        this.w = M;
        eo0 eo0Var = this.p0;
        if (eo0Var != null) {
            eo0Var.s(M + this.t0);
        }
        this.J.setPathEffect(this.s ? new CornerPathEffect(this.w) : null);
        Paint paint = this.f0;
        if (paint != null) {
            paint.setPathEffect(this.s ? new CornerPathEffect(this.w) : null);
        }
    }

    public final void t() {
        this.s = false;
        this.J.setPathEffect(null);
    }

    public final void u(float f, float f2, int i) {
        this.m0 = f;
        this.n0 = f2;
        this.o0 = i;
        this.J.setShadowLayer(f, 0.0f, f2, i);
    }

    public final void v(CharSequence charSequence) {
        if (getMeasuredWidth() < 0) {
            this.K = charSequence;
        } else if (this.M) {
            g(getTextMaxWidth(), charSequence);
        } else {
            this.L.t(charSequence, false, true);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || drawable == this.e0 || drawable == this.g0 || drawable == this.p0 || super.verifyDrawable(drawable);
    }

    public final void w(String str, boolean z) {
        if (getMeasuredWidth() < 0) {
            this.K = str;
        } else {
            this.L.t(str, !oo6.a0 && z, true);
        }
    }

    public final void x(float f) {
        this.L.w(an.O(f));
        this.N.setTextSize(an.O(f));
    }

    public final void y() {
        if (this.c0 && this.b0) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.C0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.C0 = ofFloat;
            ofFloat.addUpdateListener(new fh4((Object) this, (byte) 23));
            this.C0.addListener(new io4((Object) this, (byte) 13));
            this.C0.setInterpolator(c93.k);
            this.C0.setDuration(300L);
            this.C0.start();
        }
        an.k2(getText());
        this.c0 = true;
        invalidate();
        oi oiVar = this.B0;
        an.r(oiVar);
        long j = this.d;
        if (j > 0) {
            an.i3(oiVar, j);
        }
        Runnable runnable = this.u0;
        if (runnable != null) {
            an.r(runnable);
        }
    }

    public final void z(float f, float f2, boolean z) {
        this.v0 = null;
        this.w0 = f;
        this.x0 = f2;
        B();
        if (this.c0) {
            return;
        }
        y();
        if (z) {
            return;
        }
        this.d0.a(true);
    }
}
