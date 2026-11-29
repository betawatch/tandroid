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
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ei5 extends View {
    public float A0;
    public final v51 B0;
    public final Rect C0;
    public final RectF D0;
    public float E;
    public final RectF E0;
    public float F;
    protected final Path F0;
    public final Paint G;
    public float G0;
    public CharSequence H;
    public float H0;
    public final io I;
    public float I0;
    public boolean J;
    public float J0;
    public final TextPaint K;
    public boolean K0;
    public Layout.Alignment L;
    public boolean L0;
    public StaticLayout M;
    public boolean M0;
    public dn N;
    private Path N0;
    public float O;
    public float O0;
    public float P;
    public Paint P0;
    public float Q;
    public Paint Q0;
    public final k86 R;
    public LinearGradient R0;
    public float S;
    public Matrix S0;
    public float T;
    public LinearGradient T0;
    public boolean U;
    public long U0;
    public boolean V;
    public final RectF V0;
    public boolean W;
    public o86 W0;
    public byte a;
    public final mn a0;
    public float b;
    public hg0 b0;
    public float c;
    public Paint c0;
    public long d;
    public Drawable d0;
    public boolean e;
    public float e0;
    public final boolean f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public boolean i0;
    public float j0;
    public float k0;
    public int l0;
    public jm0 m0;
    public Drawable n;
    public final float n0;
    public final float o0;
    public final float p0;
    public final float q0;
    public boolean r;
    public Runnable r0;
    public boolean s;
    public View s0;
    public float t0;
    public float u0;
    public float v0;
    public float w;
    public float w0;
    public final RectF x;
    public final int[] x0;
    public float y;
    public final uh y0;
    public ValueAnimator z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ei5(Context context, int i) {
        super(context);
        this.b = 0.5f;
        this.c = 0.0f;
        this.d = 3500L;
        this.e = true;
        this.f = true;
        this.h = -1;
        this.s = true;
        this.w = hm.L(8.0f);
        this.x = new RectF(hm.L(11.0f), hm.L(6.0f), hm.L(11.0f), hm.L(7.0f));
        this.y = hm.L(2.0f);
        this.E = hm.L(7.0f);
        this.F = hm.L(6.0f);
        Paint paint = new Paint(1);
        this.G = paint;
        TextPaint textPaint = new TextPaint(1);
        this.K = textPaint;
        this.L = Layout.Alignment.ALIGN_NORMAL;
        this.R = new k86();
        this.U = true;
        this.V = true;
        r53 r53Var = r53.h;
        this.a0 = new mn(350L, this, r53Var);
        this.f0 = hm.L(2.0f);
        this.n0 = hm.N(4.0f);
        this.o0 = hm.N(4.0f);
        this.p0 = hm.N(5.0f);
        this.q0 = hm.N(2.0f);
        this.t0 = Float.NaN;
        this.x0 = new int[2];
        this.y0 = new uh(this, (byte) 4);
        this.A0 = 1.0f;
        this.B0 = new v51(this, 2.0f, 5.0f);
        this.C0 = new Rect();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.F0 = new Path();
        this.L0 = true;
        this.V0 = new RectF();
        this.a = i;
        paint.setColor(-433575896);
        paint.setPathEffect(new CornerPathEffect(this.w));
        io ioVar = new io(true, true, false);
        this.I = ioVar;
        ioVar.n(0.4f, 320L, r53Var);
        ioVar.setCallback(this);
        v(14.0f);
        ioVar.u(-1);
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
            f2 = h(hm.m1(charSequence.subSequence(length, charSequence.length())), textPaint);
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
                float h2 = h(hm.m1(charSequence.subSequence(length, charSequence.length())), textPaint);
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
                return TextUtils.concat(hm.m1(charSequence.subSequence(0, i4)), "\n", hm.m1(charSequence.subSequence(i4, charSequence.length())));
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
        bbc[] bbcVarArr = (bbc[]) spanned.getSpans(0, charSequence.length(), bbc.class);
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
        if (bbcVarArr == null || bbcVarArr.length == 0) {
            return textPaint3.measureText(charSequence2.toString()) + i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < bbcVarArr.length; i4++) {
            int spanStart = spanned.getSpanStart(bbcVarArr[i4]);
            int spanEnd = spanned.getSpanEnd(bbcVarArr[i4]);
            int max = Math.max(i3, spanStart);
            if (max - i3 > 0) {
                f += textPaint3.measureText(spanned, i3, max);
            }
            i3 = Math.max(max, spanEnd);
            if (i3 - max > 0) {
                Typeface typeface = textPaint3.getTypeface();
                textPaint3.setTypeface(bbcVarArr[i4].a);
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

    public void c(Canvas canvas, float f) {
        jm0 jm0Var = this.m0;
        if (jm0Var != null) {
            jm0Var.setAlpha(Math.max(1, (int) (f * 255.0f)));
            this.m0.draw(canvas);
            d(canvas);
            return;
        }
        int i = this.l0;
        Paint paint = this.G;
        if (i != 0) {
            paint.setShadowLayer(this.j0, 0.0f, this.k0, brb.p1(f, i));
        }
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawPath(this.F0, paint);
        paint.setAlpha(alpha);
        d(canvas);
    }

    public final void d(Canvas canvas) {
        if (this.M0) {
            int L = hm.L(64.0f);
            float v = mk9.v(this.I0 * 4.0f, L << 1, ((System.currentTimeMillis() - this.U0) % 4000) / 4000.0f, -L);
            this.S0.reset();
            this.S0.postTranslate(this.D0.left + v, 0.0f);
            this.R0.setLocalMatrix(this.S0);
            this.T0.setLocalMatrix(this.S0);
            canvas.drawPath(this.F0, this.P0);
            canvas.drawPath(this.N0, this.Q0);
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
        ei5 ei5Var;
        RectF rectF3;
        float f4;
        float f5;
        float f6;
        Canvas canvas2;
        float f7;
        int paddingBottom;
        if (this.J && this.M == null) {
            return;
        }
        float d = this.a0.d(this.W && !this.L0);
        if (this.L0) {
            this.L0 = false;
            invalidate();
        }
        if (d <= 0.0f) {
            jm0 jm0Var = this.m0;
            if (jm0Var != null) {
                jm0Var.setAlpha(0);
                return;
            }
            return;
        }
        boolean z = this.J;
        io ioVar = this.I;
        float c = z ? this.P : ioVar.c();
        float f8 = this.J ? this.Q : ioVar.e;
        if (this.r) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_close_tooltip).mutate();
                this.n = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
            }
            c += this.y + this.n.getIntrinsicWidth();
            f8 = Math.max(this.n.getIntrinsicHeight(), f8);
        }
        if (this.d0 != null) {
            c += this.g0 + this.f0;
            f8 = Math.max(this.h0, f8);
        }
        float f9 = c;
        RectF rectF4 = this.x;
        float f10 = rectF4.left + f9 + rectF4.right;
        float f11 = rectF4.top + f8 + rectF4.bottom;
        boolean z2 = this.K0;
        RectF rectF5 = this.D0;
        if (!z2 || Math.abs(f10 - this.I0) > 0.1f || Math.abs(f11 - this.J0) > 0.1f) {
            Path path = this.F0;
            this.I0 = f10;
            this.J0 = f11;
            rectF = rectF4;
            e(path, f10, f11, 0.0f, rectF5, this.C0);
            if (this.m0 == null) {
                rectF2 = rectF5;
                f = f10;
                f2 = f11;
                f3 = f9;
            } else {
                int round = Math.round(this.F);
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
                jm0 jm0Var2 = this.m0;
                float f12 = z3 ? this.H0 : this.G0;
                float f13 = round;
                f = f10;
                im0 im0Var = jm0Var2.S;
                int i = im0Var.n;
                f2 = f11;
                float f14 = this.n0;
                f3 = f9;
                float f15 = this.o0;
                if (i != b || im0Var.o != f12 || im0Var.p != f13 || im0Var.q != f14 || im0Var.r != f15) {
                    im0Var.n = b;
                    im0Var.o = f12;
                    im0Var.p = f13;
                    im0Var.q = f14;
                    im0Var.r = f15;
                    im0Var.a();
                    jm0Var2.o();
                    jm0Var2.invalidateSelf();
                }
                this.m0.setBounds(round2, round3, round4, round5);
            }
            if (this.M0) {
                rectF3 = rectF2;
                f4 = f2;
                e(this.N0, f, f4, this.O0, this.E0, null);
                ei5Var = this;
            } else {
                ei5Var = this;
                rectF3 = rectF2;
                f4 = f2;
            }
        } else {
            ei5Var = this;
            rectF = rectF4;
            f4 = f11;
            rectF3 = rectF5;
            f3 = f9;
        }
        float f16 = ei5Var.f ? d : 1.0f;
        canvas.save();
        if (d < 1.0f && ei5Var.e) {
            float R1 = hm.R1(0.75f, 1.0f, d);
            canvas.scale(R1, R1, ei5Var.G0, ei5Var.H0);
        }
        float a = ei5Var.B0.a(0.025f);
        if (a != 1.0f) {
            canvas.scale(a, a, ei5Var.G0, ei5Var.H0);
        }
        if (ei5Var.A0 != 1.0f) {
            byte b2 = ei5Var.a;
            if (b2 == 3) {
                paddingBottom = ei5Var.getPaddingBottom();
            } else if (b2 == 1) {
                paddingBottom = ei5Var.getPaddingTop();
            } else {
                canvas.translate((ei5Var.A0 - 1.0f) * Math.max(b2 == 0 ? ei5Var.getPaddingLeft() : ei5Var.getPaddingRight(), hm.L(24.0f)) * (ei5Var.a != 0 ? 1 : -1), 0.0f);
            }
            canvas.translate(0.0f, (ei5Var.A0 - 1.0f) * Math.max(paddingBottom, hm.L(24.0f)) * (ei5Var.a != 1 ? 1 : -1));
        }
        RectF rectF6 = hm.P;
        rectF6.set(rectF3);
        float f17 = -ei5Var.F;
        rectF6.inset(f17, f17);
        ei5Var.c(canvas, f16);
        hg0 hg0Var = ei5Var.b0;
        if (hg0Var != null) {
            hg0Var.setAlpha((int) (f16 * 255.0f));
            ei5Var.b0.setBounds(ei5Var.C0);
            ei5Var.b0.draw(canvas);
        }
        float f18 = ((rectF3.top + rectF.top) + (rectF3.bottom - rectF.bottom)) / 2.0f;
        Drawable drawable = ei5Var.d0;
        if (drawable != null) {
            if (ei5Var.i0) {
                float f19 = (rectF.left / 2.0f) + 0.0f + rectF3.left;
                float f20 = ei5Var.e0 + f18;
                float f21 = ei5Var.h0 / 2.0f;
                f5 = 255.0f;
                drawable.setBounds((int) f19, (int) (f20 - f21), (int) (f19 + ei5Var.g0), (int) (f21 + f20));
                f7 = ei5Var.g0 + ei5Var.f0 + 0.0f;
            } else {
                f5 = 255.0f;
                float f22 = (0.0f + rectF3.right) - (rectF.right / 2.0f);
                float f23 = ei5Var.e0 + f18;
                float f24 = ei5Var.h0 / 2.0f;
                drawable.setBounds((int) (f22 - ei5Var.g0), (int) (f23 - f24), (int) f22, (int) (f24 + f23));
                f7 = 0.0f;
            }
            ei5Var.d0.setAlpha((int) (f16 * f5));
            ei5Var.d0.draw(canvas);
            f6 = f7;
        } else {
            f5 = 255.0f;
            f6 = 0.0f;
        }
        if (ei5Var.J) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, ei5Var.getWidth(), Math.max(ei5Var.getHeight(), f4), (int) (f16 * f5), 31);
            float f25 = ((f6 + rectF3.left) + rectF.left) - ei5Var.O;
            ei5Var.S = f25;
            float f26 = f18 - (ei5Var.Q / 2.0f);
            ei5Var.T = f26;
            canvas2.translate(f25, f26);
            if (ei5Var.R.g(canvas2)) {
                ei5Var.invalidate();
            }
            ei5Var.M.draw(canvas2);
            hn.drawAnimatedEmojis(canvas2, ei5Var.M, ei5Var.N, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2.restore();
        } else {
            canvas2 = canvas;
            CharSequence charSequence = ei5Var.H;
            if (charSequence != null) {
                ioVar.t(charSequence, ei5Var.W, true);
                ei5Var.H = null;
            }
            float f27 = rectF3.left;
            float f28 = rectF.left;
            float f29 = ei5Var.Q / 2.0f;
            ioVar.setBounds((int) (f6 + f27 + f28), (int) (f18 - f29), (int) (f27 + f28 + f3), (int) (f29 + f18));
            ioVar.C = (int) (f16 * f5);
            ioVar.draw(canvas2);
        }
        if (ei5Var.r) {
            if (ei5Var.n == null) {
                Drawable mutate2 = ei5Var.getContext().getResources().getDrawable(R.drawable.msg_mini_close_tooltip).mutate();
                ei5Var.n = mutate2;
                mutate2.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
            }
            ei5Var.n.setAlpha((int) (f16 * f5));
            ei5Var.n.setBounds((int) ((rectF3.right - (rectF.right * 0.66f)) - r1.getIntrinsicWidth()), (int) (rectF3.centerY() - (ei5Var.n.getIntrinsicHeight() / 2.0f)), (int) (rectF3.right - (rectF.right * 0.66f)), (int) ((ei5Var.n.getIntrinsicHeight() / 2.0f) + rectF3.centerY()));
            ei5Var.n.draw(canvas2);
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
            float i = Utilities.i(hm.U1(this.b, getPaddingLeft(), getMeasuredWidth() - getPaddingRight()) + this.c, getMeasuredWidth() - getPaddingRight(), getPaddingLeft());
            float min2 = Math.min(Math.max(getPaddingLeft(), i - f5) + f, getMeasuredWidth() - getPaddingRight());
            float f7 = min2 - f;
            float f8 = this.E;
            float i2 = Utilities.i(i, (min2 - min) - f8, f7 + min + f8);
            if (this.a == 1) {
                rectF.set(f7, getPaddingTop() + this.F, min2, getPaddingTop() + this.F + f2);
            } else {
                rectF.set(f7, ((getMeasuredHeight() - this.F) - getPaddingBottom()) - f2, min2, (getMeasuredHeight() - this.F) - getPaddingBottom());
            }
            f4 = i2;
        } else {
            float i3 = Utilities.i(hm.U1(this.b, getPaddingTop(), getMeasuredHeight() - getPaddingBottom()) + this.c, getMeasuredHeight() - getPaddingBottom(), getPaddingTop());
            float min3 = Math.min(Math.max(getPaddingTop(), i3 - f6) + f2, getMeasuredHeight() - getPaddingBottom());
            float f9 = min3 - f2;
            float f10 = this.E;
            f4 = Utilities.i(i3, (min3 - min) - f10, f9 + min + f10);
            if (this.a == 0) {
                rectF.set(getPaddingLeft() + this.F, f9, getPaddingLeft() + this.F + f, min3);
            } else {
                rectF.set(((getMeasuredWidth() - getPaddingRight()) - this.F) - f, f9, (getMeasuredWidth() - getPaddingRight()) - this.F, min3);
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
        RectF rectF2 = this.V0;
        if (z) {
            path.moveTo(f12, rectF.bottom);
        } else {
            float f13 = rectF.bottom;
            float f14 = min * 2.0f;
            rectF2.set(f12, f13 - f14, f14 + f12, f13);
            path.arcTo(rectF2, 90.0f, 90.0f);
        }
        if (this.a == 0) {
            path.lineTo(rectF.left, this.E + f4 + hm.L(2.0f));
            path.lineTo(rectF.left, this.E + f4);
            path.lineTo(rectF.left - this.F, hm.L(1.0f) + f4);
            float f15 = rectF.left - this.F;
            this.G0 = f15;
            this.H0 = f4;
            path.lineTo(f15, f4 - hm.L(1.0f));
            path.lineTo(rectF.left, f4 - this.E);
            path.lineTo(rectF.left, (f4 - this.E) - hm.L(2.0f));
            if (rect != null) {
                rect.left = (int) (rect.left - this.F);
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
            path.lineTo((f4 - this.E) - hm.L(2.0f), rectF.top);
            path.lineTo(f4 - this.E, rectF.top);
            path.lineTo(f4 - hm.L(1.0f), rectF.top - this.F);
            this.G0 = f4;
            this.H0 = rectF.top - this.F;
            path.lineTo(hm.L(1.0f) + f4, rectF.top - this.F);
            path.lineTo(this.E + f4, rectF.top);
            path.lineTo(this.E + f4 + hm.L(2.0f), rectF.top);
            if (rect != null) {
                rect.top = (int) (rect.top - this.F);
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
            path.lineTo(rectF.right, (f4 - this.E) - hm.L(2.0f));
            path.lineTo(rectF.right, f4 - this.E);
            path.lineTo(rectF.right + this.F, f4 - hm.L(1.0f));
            float f22 = rectF.right + this.F;
            this.G0 = f22;
            this.H0 = f4;
            path.lineTo(f22, hm.L(1.0f) + f4);
            path.lineTo(rectF.right, this.E + f4);
            path.lineTo(rectF.right, this.E + f4 + hm.L(2.0f));
            if (rect != null) {
                rect.right = (int) (rect.right + this.F);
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
            path.lineTo(this.E + f4 + hm.L(2.0f), rectF.bottom);
            path.lineTo(this.E + f4, rectF.bottom);
            path.lineTo(hm.L(1.0f) + f4, rectF.bottom + this.F);
            this.G0 = f4;
            this.H0 = rectF.bottom + this.F;
            path.lineTo(f4 - hm.L(1.0f), rectF.bottom + this.F);
            path.lineTo(f4 - this.E, rectF.bottom);
            path.lineTo((f4 - this.E) - hm.L(2.0f), rectF.bottom);
            if (rect != null) {
                rect.bottom = (int) (rect.bottom + this.F);
            }
        }
        path.close();
        this.K0 = true;
    }

    public final void f(boolean z) {
        hm.r(this.y0);
        Runnable runnable = this.r0;
        if (runnable != null) {
            hm.r(runnable);
        }
        this.W = false;
        mn mnVar = this.a0;
        if (!z) {
            mnVar.getClass();
            mnVar.e(false, 0.0f);
        }
        invalidate();
        Runnable runnable2 = this.r0;
        if (runnable2 != null) {
            hm.d3(runnable2, (long) (mnVar.c * mnVar.g));
        }
        this.R.e(true);
    }

    public final void g(int i, CharSequence charSequence) {
        this.M = new StaticLayout(charSequence, this.K, i, this.L, 1.0f, 0.0f, false);
        float f = i;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < this.M.getLineCount(); i2++) {
            f = Math.min(f, this.M.getLineLeft(i2));
            f2 = Math.max(f2, this.M.getLineRight(i2));
        }
        this.P = Math.max(0.0f, f2 - f);
        this.Q = this.M.getHeight();
        this.O = f;
        this.N = hn.update(0, this, this.N, this.M);
    }

    public View getAnchorView() {
        return this.s0;
    }

    public CharSequence getText() {
        CharSequence charSequence = this.H;
        if (charSequence != null) {
            return charSequence;
        }
        if (!this.J) {
            return this.I.i;
        }
        StaticLayout staticLayout = this.M;
        if (staticLayout != null) {
            return staticLayout.getText();
        }
        return null;
    }

    public TextPaint getTextPaint() {
        return this.J ? this.K : this.I.a;
    }

    public final void i(int i) {
        Paint paint = this.G;
        if (paint.getColor() != i) {
            paint.setColor(i);
            invalidate();
        }
    }

    public final void j(boolean z) {
        this.r = z;
        if (this.J) {
            return;
        }
        this.x.set(hm.L(11.0f), hm.L(6.0f), hm.L(this.r ? 15.0f : 11.0f), hm.L(7.0f));
    }

    public final void k(int i) {
        this.M0 = true;
        this.U0 = System.currentTimeMillis();
        this.N0 = new Path();
        this.O0 = hm.N(0.66f) / 2.0f;
        this.P0 = new Paint(1);
        this.Q0 = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, hm.L(64.0f), 0.0f, new int[]{brb.p1(0.0f, i), brb.p1(1.0f, i), brb.p1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.T0 = linearGradient;
        this.Q0.setShader(linearGradient);
        this.R0 = new LinearGradient(0.0f, 0.0f, hm.L(64.0f), 0.0f, new int[]{brb.p1(0.0f, i), brb.p1(0.5f, i), brb.p1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.S0 = new Matrix();
        this.P0.setShader(this.R0);
        this.Q0.setStyle(Paint.Style.STROKE);
        this.Q0.setStrokeJoin(Paint.Join.ROUND);
        this.Q0.setStrokeCap(Paint.Cap.ROUND);
        this.Q0.setStrokeWidth(hm.N(0.66f));
    }

    public final void l(lm0 lm0Var) {
        om0 om0Var = new om0(null);
        om0Var.e = new w00((byte) 10);
        om0Var.f(872415231, 872415231);
        om0Var.e(452984831, 452984831);
        om0Var.d(808661811, 805306368);
        om0Var.n = hm.N(6.0f);
        om0Var.r = 0.0f;
        om0Var.f = 1.0f;
        om0Var.h = 1.0f;
        jm0 c = lm0Var.c(this, om0Var, false);
        this.m0 = c;
        c.setCallback(this);
        this.m0.s(this.w + this.q0);
        this.m0.v((int) this.p0);
        jm0 jm0Var = this.m0;
        jm0Var.S.g = 1.0f;
        jm0Var.o();
        jm0 jm0Var2 = this.m0;
        if (!jm0Var2.R) {
            jm0Var2.R = true;
            jm0Var2.Q = null;
            jm0Var2.invalidateSelf();
        }
        this.m0.setAlpha(0);
        this.K0 = false;
        invalidate();
    }

    public final void m(Drawable drawable) {
        Drawable drawable2 = this.d0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.d0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            Drawable drawable3 = this.d0;
            if (drawable3 instanceof q49) {
                this.d = Math.max(this.d, ((q49) drawable3).m());
            }
            this.g0 = this.d0.getIntrinsicWidth();
            this.h0 = this.d0.getIntrinsicHeight();
            this.i0 = true;
        }
    }

    public final void n(float f, float f2, float f3, float f4) {
        this.x.set(hm.N(f), hm.N(f2), hm.N(f3), hm.N(f4));
    }

    public final void o(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - hm.L(f2)) >= 1.0f) {
            this.K0 = false;
            invalidate();
        }
        this.b = f;
        this.c = hm.L(f2);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hn.release(this, this.N);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.W) {
            z();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.K0 = false;
        int textMaxWidth = getTextMaxWidth();
        io ioVar = this.I;
        ioVar.N = textMaxWidth;
        boolean z = this.J;
        CharSequence charSequence = this.H;
        if (z) {
            if (charSequence == null) {
                StaticLayout staticLayout = this.M;
                if (staticLayout == null) {
                    return;
                } else {
                    charSequence = staticLayout.getText();
                }
            }
            StaticLayout staticLayout2 = this.M;
            if (staticLayout2 == null || staticLayout2.getWidth() != textMaxWidth) {
                g(textMaxWidth, charSequence);
            }
        } else if (charSequence != null) {
            ioVar.t(charSequence, false, true);
        }
        this.H = null;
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
        if ((this.U || hasOnClickListeners()) && this.W) {
            if (this.M != null) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                StaticLayout staticLayout = this.M;
                if (staticLayout != null) {
                    int i = (int) (x - this.S);
                    int i2 = (int) (y - this.T);
                    int lineForVertical = staticLayout.getLineForVertical(i2);
                    float f = i;
                    int offsetForHorizontal = this.M.getOffsetForHorizontal(lineForVertical, f);
                    float lineLeft = this.M.getLineLeft(lineForVertical);
                    if (lineLeft <= f && this.M.getLineWidth(lineForVertical) + lineLeft >= f && i2 >= 0 && i2 <= this.M.getHeight()) {
                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(this.M.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                        if (clickableSpanArr.length != 0 && !hm.A1()) {
                            clickableSpan = clickableSpanArr[0];
                            uh uhVar = this.y0;
                            k86 k86Var = this.R;
                            if (clickableSpan == null && motionEvent.getAction() == 0) {
                                o86 o86Var = new o86(clickableSpan, null, motionEvent.getX(), motionEvent.getY(), 0);
                                this.W0 = o86Var;
                                k86Var.a(o86Var, null);
                                SpannableString spannableString = new SpannableString(this.M.getText());
                                int spanStart = spannableString.getSpanStart(this.W0.i);
                                int spanEnd = spannableString.getSpanEnd(this.W0.i);
                                d86 b = this.W0.b();
                                b.d(this.M, spanStart, 0.0f);
                                this.M.getSelectionPath(spanStart, spanEnd, b);
                                invalidate();
                                hm.d3(new qn3(this, o86Var, clickableSpan, (byte) 17), ViewConfiguration.getLongPressTimeout());
                                hm.r(uhVar);
                                return true;
                            }
                            if (motionEvent.getAction() == 1) {
                                k86Var.e(true);
                                invalidate();
                                hm.r(uhVar);
                                long j = this.d;
                                if (j > 0) {
                                    hm.d3(uhVar, j);
                                }
                                o86 o86Var2 = this.W0;
                                if (o86Var2 != null && (characterStyle = o86Var2.i) == clickableSpan) {
                                    if (characterStyle != null) {
                                        ((ClickableSpan) characterStyle).onClick(this);
                                    }
                                    this.W0 = null;
                                    return true;
                                }
                                this.W0 = null;
                            }
                            if (motionEvent.getAction() == 3) {
                                k86Var.e(true);
                                invalidate();
                                hm.r(uhVar);
                                long j2 = this.d;
                                if (j2 > 0) {
                                    hm.d3(uhVar, j2);
                                }
                                this.W0 = null;
                            }
                        }
                    }
                }
                clickableSpan = null;
                uh uhVar2 = this.y0;
                k86 k86Var2 = this.R;
                if (clickableSpan == null) {
                }
                if (motionEvent.getAction() == 1) {
                }
                if (motionEvent.getAction() == 3) {
                }
            }
            if (this.W0 == null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int action = motionEvent.getAction();
                v51 v51Var = this.B0;
                if (action == 0) {
                    if (this.D0.contains(motionEvent.getX() - 0.0f, motionEvent.getY() - 0.0f)) {
                        v51Var.c(true);
                        hg0 hg0Var = this.b0;
                        if (hg0Var != null) {
                            hg0Var.setHotspot(x2, y2);
                            this.b0.setState(new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled});
                            return true;
                        }
                    }
                }
                if (motionEvent.getAction() == 1) {
                    if (hasOnClickListeners()) {
                        performClick();
                    } else if (this.U) {
                        f(true);
                    }
                    v51Var.c(false);
                    hg0 hg0Var2 = this.b0;
                    if (hg0Var2 != null) {
                        hg0Var2.setState(new int[0]);
                        return true;
                    }
                } else if (motionEvent.getAction() == 3) {
                    v51Var.c(false);
                    hg0 hg0Var3 = this.b0;
                    if (hg0Var3 != null) {
                        hg0Var3.setState(new int[0]);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void p(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - f2) >= 1.0f) {
            this.K0 = false;
            invalidate();
        }
        this.b = f;
        this.c = f2;
    }

    public final void q(boolean z) {
        this.J = z;
        RectF rectF = this.x;
        if (z) {
            rectF.set(hm.L(15.0f), hm.L(8.0f), hm.L(15.0f), hm.L(8.0f));
            this.y = hm.L(6.0f);
        } else {
            rectF.set(hm.L(11.0f), hm.L(6.0f), hm.L(this.r ? 15.0f : 11.0f), hm.L(7.0f));
            this.y = hm.L(2.0f);
        }
    }

    public final void r(float f) {
        float L = hm.L(f);
        this.w = L;
        jm0 jm0Var = this.m0;
        if (jm0Var != null) {
            jm0Var.s(L + this.q0);
        }
        this.G.setPathEffect(this.s ? new CornerPathEffect(this.w) : null);
        Paint paint = this.c0;
        if (paint != null) {
            paint.setPathEffect(this.s ? new CornerPathEffect(this.w) : null);
        }
    }

    public final void s() {
        this.s = false;
        this.G.setPathEffect(null);
    }

    public final void t(float f, float f2, int i) {
        this.j0 = f;
        this.k0 = f2;
        this.l0 = i;
        this.G.setShadowLayer(f, 0.0f, f2, i);
    }

    public final void u(CharSequence charSequence) {
        if (getMeasuredWidth() < 0) {
            this.H = charSequence;
        } else if (this.J) {
            g(getTextMaxWidth(), charSequence);
        } else {
            this.I.t(charSequence, false, true);
        }
    }

    public final void v(float f) {
        this.I.w(hm.N(f));
        this.K.setTextSize(hm.N(f));
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || drawable == this.b0 || drawable == this.d0 || drawable == this.m0 || super.verifyDrawable(drawable);
    }

    public final void w() {
        if (this.W && this.V) {
            ValueAnimator valueAnimator = this.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.z0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z0 = ofFloat;
            ofFloat.addUpdateListener(new ah4(this, (byte) 12));
            this.z0.addListener(new zb5(this, (byte) 3));
            this.z0.setInterpolator(r53.k);
            this.z0.setDuration(300L);
            this.z0.start();
        }
        hm.g2(getText());
        this.W = true;
        invalidate();
        uh uhVar = this.y0;
        hm.r(uhVar);
        long j = this.d;
        if (j > 0) {
            hm.d3(uhVar, j);
        }
        Runnable runnable = this.r0;
        if (runnable != null) {
            hm.r(runnable);
        }
    }

    public final void x(float f, float f2, boolean z) {
        this.s0 = null;
        this.t0 = f;
        this.u0 = f2;
        z();
        if (this.W) {
            return;
        }
        w();
        if (z) {
            return;
        }
        this.a0.a(true);
    }

    public final void y(View view, boolean z) {
        boolean z2 = this.W && this.s0 == view;
        this.s0 = view;
        this.t0 = Float.NaN;
        z();
        if (z2) {
            return;
        }
        w();
        if (z) {
            return;
        }
        this.a0.a(true);
    }

    public final void z() {
        float f;
        float f2;
        if (getParent() instanceof View) {
            if (this.s0 == null && Float.isNaN(this.t0)) {
                return;
            }
            if (!isLaidOut()) {
                post(new uh(this, (byte) 5));
                return;
            }
            View view = this.s0;
            if (view != null) {
                int[] iArr = this.x0;
                view.getLocationInWindow(iArr);
                float f3 = iArr[0];
                float f4 = iArr[1];
                ((View) getParent()).getLocationInWindow(iArr);
                float f5 = f3 - iArr[0];
                float f6 = f4 - iArr[1];
                int width = this.s0.getWidth();
                int height = this.s0.getHeight();
                float f7 = f5 + this.w0;
                byte b = this.a;
                if (b != 0) {
                    float f8 = this.v0;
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
                    f = this.v0 + f7 + width;
                }
                f2 = f6 + (height / 2.0f);
            } else {
                f = this.t0;
                f2 = this.u0;
            }
            byte b2 = this.a;
            if (b2 == 0) {
                setTranslationX(f - (getPaddingLeft() + getLeft()));
                p(0.0f, (f2 - getTop()) - getPaddingTop());
            } else if (b2 == 1) {
                setTranslationY(f2 - (getPaddingTop() + getTop()));
                p(0.0f, (f - getLeft()) - getPaddingLeft());
            } else if (b2 != 2) {
                setTranslationY(f2 - ((getHeight() + getTop()) - getPaddingBottom()));
                p(0.0f, (f - getLeft()) - getPaddingLeft());
            } else {
                setTranslationX(f - ((getWidth() + getLeft()) - getPaddingRight()));
                p(0.0f, (f2 - getTop()) - getPaddingTop());
            }
        }
    }
}
