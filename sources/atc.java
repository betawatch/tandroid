// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class atc extends View {
    public final TextPaint H;
    public w2a I;
    public ValueAnimator J;
    public float K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public CharSequence P;
    public int Q;
    public short R;
    public i83 S;
    public float T;
    public int U;
    public boolean V;
    public StaticLayout W;
    public int a;
    public StaticLayout a0;
    public String b;
    public StaticLayout b0;
    public int c;
    public float c0;
    public final TextPaint d;
    public float d0;
    public final Paint e;
    public float e0;
    public final RectF f;
    public float f0;
    public int h;
    public int n;
    public Drawable r;
    public StaticLayout s;
    public Drawable w;
    public StaticLayout x;
    public int y;

    public atc(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new Paint(1);
        this.f = new RectF();
        TextPaint textPaint2 = new TextPaint(1);
        this.H = textPaint2;
        this.K = 1.0f;
        this.Q = j6c.mf;
        this.R = (short) 150;
        this.T = 18.0f;
        this.U = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setTypeface(cm.o());
        le9.p(textPaint2, cm.M(15.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence, boolean z) {
        int i;
        ValueAnimator valueAnimator;
        i83 i83Var;
        if (this.P != charSequence) {
            StaticLayout staticLayout = this.s;
            CharSequence text = staticLayout != null ? staticLayout.getText() : null;
            int i2 = this.y;
            this.P = charSequence;
            this.L = z;
            this.x = this.s;
            this.w = this.r;
            Typeface o = cm.o();
            TextPaint textPaint = this.H;
            textPaint.setTypeface(o);
            this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
            this.r = null;
            this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            setContentDescription(charSequence);
            invalidate();
            this.b0 = null;
            this.a0 = null;
            this.W = null;
            if (this.V && this.w == null && text != null) {
                int min = Math.min(text.length(), charSequence.length());
                i = 0;
                while (i < min && text.charAt(i) == charSequence.charAt(i)) {
                    i++;
                }
                if (i != text.length() && i != charSequence.length()) {
                    while (i > 0 && text.charAt(i - 1) != ' ') {
                        i--;
                    }
                    if (i > 0 && this.x != null) {
                        CharSequence subSequence = charSequence.subSequence(0, i);
                        CharSequence subSequence2 = text.subSequence(i, text.length());
                        CharSequence subSequence3 = charSequence.subSequence(i, charSequence.length());
                        this.c0 = Layout.getDesiredWidth(subSequence, textPaint);
                        this.d0 = i2;
                        int ceil = (int) Math.ceil(this.c0);
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        this.W = new StaticLayout(subSequence, textPaint, ceil, alignment, 1.0f, 0.0f, true);
                        this.a0 = new StaticLayout(subSequence2, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence2, textPaint)), alignment, 1.0f, 0.0f, true);
                        this.b0 = new StaticLayout(subSequence3, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence3, textPaint)), alignment, 1.0f, 0.0f, true);
                    }
                    if (this.x == null || this.w != null) {
                        valueAnimator = this.J;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        this.K = 0.0f;
                        this.f0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat;
                        ofFloat.addUpdateListener(new grb(this, (byte) 18));
                        this.J.setDuration(this.R);
                        i83Var = this.S;
                        if (i83Var != null) {
                            this.J.setInterpolator(i83Var);
                        }
                        this.J.start();
                    }
                    return;
                }
            }
            i = 0;
            if (i > 0) {
                CharSequence subSequence4 = charSequence.subSequence(0, i);
                CharSequence subSequence22 = text.subSequence(i, text.length());
                CharSequence subSequence32 = charSequence.subSequence(i, charSequence.length());
                this.c0 = Layout.getDesiredWidth(subSequence4, textPaint);
                this.d0 = i2;
                int ceil2 = (int) Math.ceil(this.c0);
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                this.W = new StaticLayout(subSequence4, textPaint, ceil2, alignment2, 1.0f, 0.0f, true);
                this.a0 = new StaticLayout(subSequence22, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence22, textPaint)), alignment2, 1.0f, 0.0f, true);
                this.b0 = new StaticLayout(subSequence32, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence32, textPaint)), alignment2, 1.0f, 0.0f, true);
            }
            if (this.x == null) {
            }
            valueAnimator = this.J;
            if (valueAnimator != null) {
            }
            this.K = 0.0f;
            this.f0 = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.J = ofFloat2;
            ofFloat2.addUpdateListener(new grb(this, (byte) 18));
            this.J.setDuration(this.R);
            i83Var = this.S;
            if (i83Var != null) {
            }
            this.J.start();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w2a w2aVar = this.I;
        if (w2aVar != null) {
            w2aVar.setState(getDrawableState());
        }
    }

    public f6c getResourceProvider() {
        return null;
    }

    public float getTopOffset() {
        return 0.0f;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        w2a w2aVar = this.I;
        if (w2aVar != null) {
            w2aVar.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        StaticLayout staticLayout = this.s;
        int u0 = j6c.u0(isEnabled() ? this.Q : j6c.s6, getResourceProvider());
        int i = this.M;
        TextPaint textPaint = this.H;
        if (i != u0) {
            this.M = u0;
            textPaint.setColor(u0);
        }
        int u02 = j6c.u0(j6c.De, getResourceProvider());
        int i2 = this.N;
        TextPaint textPaint2 = this.d;
        if (i2 != u02) {
            this.N = u02;
            textPaint2.setColor(u02);
        }
        int u03 = j6c.u0(j6c.eg, getResourceProvider());
        int i3 = this.O;
        Paint paint = this.e;
        if (i3 != u03) {
            this.O = u03;
            paint.setColor(u03);
        }
        if (getParent() != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() - measuredWidth) / 2;
            if (this.n != j6c.u0(this.Q, getResourceProvider()) || this.I == null) {
                int M = cm.M(60.0f);
                int u04 = j6c.u0(this.Q, getResourceProvider());
                this.n = u04;
                w2a f0 = j6c.f0(M, 0, lq2.o(u04, 26));
                this.I = f0;
                f0.setCallback(this);
            }
            int M2 = getLeft() + measuredWidth2 <= 0 ? measuredWidth2 - cm.M(20.0f) : measuredWidth2;
            int i4 = measuredWidth2 + measuredWidth;
            if (i4 > ((View) getParent()).getMeasuredWidth()) {
                i4 += cm.M(20.0f);
            }
            int i5 = measuredWidth / 2;
            this.I.setBounds(M2, (getMeasuredHeight() / 2) - i5, i4, (getMeasuredHeight() / 2) + i5);
            this.I.draw(canvas);
        }
        if (this.s != null) {
            canvas.save();
            if (this.K != 1.0f) {
                if (this.W != null) {
                    int alpha = textPaint.getAlpha();
                    float U1 = cm.U1(this.d0, this.y, this.K);
                    float measuredWidth3 = ((getMeasuredWidth() - U1) / 2.0f) - (this.h / 2.0f);
                    f = 2.0f;
                    float topOffset = getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2.0f);
                    f2 = 6.0f;
                    float M3 = cm.M(this.T) * (this.L ? 1.0f : -1.0f);
                    canvas.save();
                    canvas.translate(measuredWidth3, topOffset);
                    this.W.draw(canvas);
                    canvas.clipRect(this.c0 - cm.M(1.0f), -cm.M(3.0f), U1 + cm.M(4.0f), cm.M(3.0f) + this.s.getHeight());
                    canvas.save();
                    canvas.translate(this.c0, (-M3) * this.K);
                    float f4 = alpha;
                    textPaint.setAlpha((int) ((1.0f - this.K) * f4));
                    this.a0.draw(canvas);
                    canvas.restore();
                    canvas.translate(this.c0, (1.0f - this.K) * M3);
                    textPaint.setAlpha((int) (f4 * this.K));
                    this.b0.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                } else {
                    f = 2.0f;
                    f2 = 6.0f;
                    if (this.x != null) {
                        int alpha2 = textPaint.getAlpha();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.x.getWidth()) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        canvas.translate(this.w != null ? cm.M(3.0f) + (r8.getIntrinsicWidth() / 2) : 0, (this.L ? -1.0f : 1.0f) * cm.M(this.T) * this.K);
                        Drawable drawable = this.w;
                        if (drawable != null) {
                            f3 = 3.0f;
                            drawable.setBounds((-drawable.getIntrinsicWidth()) - cm.M(6.0f), cm.M(1.0f) + ((this.s.getHeight() - this.w.getIntrinsicHeight()) / 2), -cm.M(6.0f), cm.M(1.0f) + ((this.w.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            Drawable drawable2 = this.w;
                            float f5 = alpha2;
                            float f6 = this.e0;
                            drawable2.setAlpha((int) ((f6 >= 1.0f ? 1.0f - this.K : fr1.v(this.f0, f6, 1.0f, 0.0f)) * f5));
                            this.w.draw(canvas);
                        } else {
                            f3 = 3.0f;
                        }
                        if (this.U != -1 && isEnabled()) {
                            textPaint.setColor(j6c.u0(this.U, getResourceProvider()));
                        }
                        float f7 = alpha2;
                        float f8 = this.e0;
                        textPaint.setAlpha((int) ((f8 >= 1.0f ? 1.0f - this.K : fr1.v(this.f0, f8, 1.0f, 0.0f)) * f7));
                        this.x.draw(canvas);
                        if (this.U != -1) {
                            textPaint.setColor(this.M);
                        }
                        canvas.restore();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.y) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        canvas.translate(this.r != null ? cm.M(f3) + (r8.getIntrinsicWidth() / 2) : 0, (1.0f - this.K) * (this.L ? 1.0f : -1.0f) * cm.M(this.T));
                        Drawable drawable3 = this.r;
                        if (drawable3 != null) {
                            drawable3.setBounds((-drawable3.getIntrinsicWidth()) - cm.M(6.0f), cm.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -cm.M(6.0f), cm.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            this.r.setAlpha((int) (this.K * f7));
                            this.r.draw(canvas);
                        }
                        textPaint.setAlpha((int) (f7 * this.K));
                        this.s.draw(canvas);
                        canvas.restore();
                        textPaint.setAlpha(alpha2);
                    }
                }
                canvas.restore();
            } else {
                f = 2.0f;
                f2 = 6.0f;
            }
            this.U = -1;
            int measuredWidth4 = ((getMeasuredWidth() - this.y) / 2) - (this.h / 2);
            canvas.translate(measuredWidth4 + (this.r != null ? cm.M(3.0f) + (r4.getIntrinsicWidth() / 2) : 0), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
            Drawable drawable4 = this.r;
            if (drawable4 != null) {
                drawable4.setBounds((-drawable4.getIntrinsicWidth()) - cm.M(f2), cm.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -cm.M(f2), cm.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                this.r.setAlpha(v18.d4);
                this.r.draw(canvas);
            }
            this.s.draw(canvas);
            canvas.restore();
        } else {
            f = 2.0f;
            f2 = 6.0f;
        }
        if (this.b == null || staticLayout == null) {
            return;
        }
        int ceil = (int) Math.ceil(staticLayout.getLineWidth(0));
        int M4 = cm.M(f2) + ((((getMeasuredWidth() - ceil) / 2) + ceil) - (this.h / 2));
        float f9 = M4;
        float measuredHeight = (getMeasuredHeight() / 2) - cm.M(10.0f);
        float f10 = M4 + this.h;
        float M5 = cm.M(10.0f) + (getMeasuredHeight() / 2);
        RectF rectF = this.f;
        rectF.set(f9, measuredHeight, f10, M5);
        canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), paint);
        canvas.drawText(this.b, rectF.centerX() - (this.c / f), rectF.top + cm.M(14.5f), textPaint2);
    }

    public void setCounter(int i) {
        if (this.a != i) {
            this.a = i;
            if (i == 0) {
                this.b = null;
                this.h = 0;
            } else {
                this.b = cm.p0(i, 0);
                this.c = (int) Math.ceil(this.d.measureText(r3));
                int max = Math.max(cm.M(20.0f), cm.M(12.0f) + this.c);
                if (this.h != max) {
                    this.h = max;
                }
            }
            invalidate();
        }
    }

    public void setReplaceOutEnd(float f) {
        this.e0 = f;
    }

    public void setRollChangedWords(boolean z) {
        this.V = z;
    }

    public void setText(CharSequence charSequence) {
        Typeface o = cm.o();
        TextPaint textPaint = this.H;
        textPaint.setTypeface(o);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    public void setTextColorKey(int i) {
        ValueAnimator valueAnimator;
        if (this.Q != i && (valueAnimator = this.J) != null && valueAnimator.isRunning() && this.x != null) {
            this.U = this.Q;
        }
        this.Q = i;
        invalidate();
    }

    public void setTextInfo(CharSequence charSequence) {
        TextPaint textPaint = this.H;
        textPaint.setTypeface(null);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y + 1, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        w2a w2aVar = this.I;
        return w2aVar != null ? w2aVar == drawable || super.verifyDrawable(drawable) : super.verifyDrawable(drawable);
    }
}
