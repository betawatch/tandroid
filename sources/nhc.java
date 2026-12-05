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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class nhc extends View {
    public final TextPaint E;
    public fg0 F;
    public ValueAnimator G;
    public float H;
    public boolean I;
    public int J;
    public int K;
    public int L;
    public CharSequence M;
    public int N;
    public short O;
    public j63 P;
    public float Q;
    public int R;
    public boolean S;
    public StaticLayout T;
    public StaticLayout U;
    public StaticLayout V;
    public float W;
    public int a;
    public float a0;
    public String b;
    public float b0;
    public int c;
    public float c0;
    public final TextPaint d;
    public final Paint e;
    public final RectF f;
    public int h;
    public int n;
    public Drawable r;
    public StaticLayout s;
    public Drawable w;
    public StaticLayout x;
    public int y;

    public nhc(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new Paint(1);
        this.f = new RectF();
        TextPaint textPaint2 = new TextPaint(1);
        this.E = textPaint2;
        this.H = 1.0f;
        this.N = lvb.sf;
        this.O = (short) 150;
        this.Q = 18.0f;
        this.R = -1;
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setTypeface(pl.o());
        io9.o(textPaint2, pl.M(15.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence, boolean z) {
        int i;
        ValueAnimator valueAnimator;
        j63 j63Var;
        if (this.M != charSequence) {
            StaticLayout staticLayout = this.s;
            CharSequence text = staticLayout != null ? staticLayout.getText() : null;
            int i2 = this.y;
            this.M = charSequence;
            this.I = z;
            this.x = this.s;
            this.w = this.r;
            Typeface o = pl.o();
            TextPaint textPaint = this.E;
            textPaint.setTypeface(o);
            this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
            this.r = null;
            this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            setContentDescription(charSequence);
            invalidate();
            this.V = null;
            this.U = null;
            this.T = null;
            if (this.S && this.w == null && text != null) {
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
                        this.W = Layout.getDesiredWidth(subSequence, textPaint);
                        this.a0 = i2;
                        int ceil = (int) Math.ceil(this.W);
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        this.T = new StaticLayout(subSequence, textPaint, ceil, alignment, 1.0f, 0.0f, true);
                        this.U = new StaticLayout(subSequence2, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence2, textPaint)), alignment, 1.0f, 0.0f, true);
                        this.V = new StaticLayout(subSequence3, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence3, textPaint)), alignment, 1.0f, 0.0f, true);
                    }
                    if (this.x == null || this.w != null) {
                        valueAnimator = this.G;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        this.H = 0.0f;
                        this.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.G = ofFloat;
                        ofFloat.addUpdateListener(new wwb(this, (byte) 12));
                        this.G.setDuration(this.O);
                        j63Var = this.P;
                        if (j63Var != null) {
                            this.G.setInterpolator(j63Var);
                        }
                        this.G.start();
                    }
                    return;
                }
            }
            i = 0;
            if (i > 0) {
                CharSequence subSequence4 = charSequence.subSequence(0, i);
                CharSequence subSequence22 = text.subSequence(i, text.length());
                CharSequence subSequence32 = charSequence.subSequence(i, charSequence.length());
                this.W = Layout.getDesiredWidth(subSequence4, textPaint);
                this.a0 = i2;
                int ceil2 = (int) Math.ceil(this.W);
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                this.T = new StaticLayout(subSequence4, textPaint, ceil2, alignment2, 1.0f, 0.0f, true);
                this.U = new StaticLayout(subSequence22, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence22, textPaint)), alignment2, 1.0f, 0.0f, true);
                this.V = new StaticLayout(subSequence32, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence32, textPaint)), alignment2, 1.0f, 0.0f, true);
            }
            if (this.x == null) {
            }
            valueAnimator = this.G;
            if (valueAnimator != null) {
            }
            this.H = 0.0f;
            this.c0 = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.G = ofFloat2;
            ofFloat2.addUpdateListener(new wwb(this, (byte) 12));
            this.G.setDuration(this.O);
            j63Var = this.P;
            if (j63Var != null) {
            }
            this.G.start();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        fg0 fg0Var = this.F;
        if (fg0Var != null) {
            fg0Var.setState(getDrawableState());
        }
    }

    public hvb getResourceProvider() {
        return null;
    }

    public float getTopOffset() {
        return 0.0f;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        fg0 fg0Var = this.F;
        if (fg0Var != null) {
            fg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        StaticLayout staticLayout = this.s;
        int v0 = lvb.v0(isEnabled() ? this.N : lvb.y6, getResourceProvider());
        int i = this.J;
        TextPaint textPaint = this.E;
        if (i != v0) {
            this.J = v0;
            textPaint.setColor(v0);
        }
        int v02 = lvb.v0(lvb.Je, getResourceProvider());
        int i2 = this.K;
        TextPaint textPaint2 = this.d;
        if (i2 != v02) {
            this.K = v02;
            textPaint2.setColor(v02);
        }
        int v03 = lvb.v0(lvb.kg, getResourceProvider());
        int i3 = this.L;
        Paint paint = this.e;
        if (i3 != v03) {
            this.L = v03;
            paint.setColor(v03);
        }
        if (getParent() != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() - measuredWidth) / 2;
            if (this.n != lvb.v0(this.N, getResourceProvider()) || this.F == null) {
                int M = pl.M(60.0f);
                int v04 = lvb.v0(this.N, getResourceProvider());
                this.n = v04;
                fg0 h0 = lvb.h0(M, 0, mo2.o(v04, 26));
                this.F = h0;
                h0.setCallback(this);
            }
            int M2 = getLeft() + measuredWidth2 <= 0 ? measuredWidth2 - pl.M(20.0f) : measuredWidth2;
            int i4 = measuredWidth2 + measuredWidth;
            if (i4 > ((View) getParent()).getMeasuredWidth()) {
                i4 += pl.M(20.0f);
            }
            int i5 = measuredWidth / 2;
            this.F.setBounds(M2, (getMeasuredHeight() / 2) - i5, i4, (getMeasuredHeight() / 2) + i5);
            this.F.draw(canvas);
        }
        if (this.s != null) {
            canvas.save();
            if (this.H != 1.0f) {
                if (this.T != null) {
                    int alpha = textPaint.getAlpha();
                    float T1 = pl.T1(this.a0, this.y, this.H);
                    float measuredWidth3 = ((getMeasuredWidth() - T1) / 2.0f) - (this.h / 2.0f);
                    f = 2.0f;
                    float topOffset = getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2.0f);
                    f2 = 6.0f;
                    float M3 = pl.M(this.Q) * (this.I ? 1.0f : -1.0f);
                    canvas.save();
                    canvas.translate(measuredWidth3, topOffset);
                    this.T.draw(canvas);
                    canvas.clipRect(this.W - pl.M(1.0f), -pl.M(3.0f), T1 + pl.M(4.0f), pl.M(3.0f) + this.s.getHeight());
                    canvas.save();
                    canvas.translate(this.W, (-M3) * this.H);
                    float f4 = alpha;
                    textPaint.setAlpha((int) ((1.0f - this.H) * f4));
                    this.U.draw(canvas);
                    canvas.restore();
                    canvas.translate(this.W, (1.0f - this.H) * M3);
                    textPaint.setAlpha((int) (f4 * this.H));
                    this.V.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                } else {
                    f = 2.0f;
                    f2 = 6.0f;
                    if (this.x != null) {
                        int alpha2 = textPaint.getAlpha();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.x.getWidth()) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        canvas.translate(this.w != null ? pl.M(3.0f) + (r8.getIntrinsicWidth() / 2) : 0, (this.I ? -1.0f : 1.0f) * pl.M(this.Q) * this.H);
                        Drawable drawable = this.w;
                        if (drawable != null) {
                            f3 = 3.0f;
                            drawable.setBounds((-drawable.getIntrinsicWidth()) - pl.M(6.0f), pl.M(1.0f) + ((this.s.getHeight() - this.w.getIntrinsicHeight()) / 2), -pl.M(6.0f), pl.M(1.0f) + ((this.w.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            Drawable drawable2 = this.w;
                            float f5 = alpha2;
                            float f6 = this.b0;
                            drawable2.setAlpha((int) ((f6 >= 1.0f ? 1.0f - this.H : cq1.w(this.c0, f6, 1.0f, 0.0f)) * f5));
                            this.w.draw(canvas);
                        } else {
                            f3 = 3.0f;
                        }
                        if (this.R != -1 && isEnabled()) {
                            textPaint.setColor(lvb.v0(this.R, getResourceProvider()));
                        }
                        float f7 = alpha2;
                        float f8 = this.b0;
                        textPaint.setAlpha((int) ((f8 >= 1.0f ? 1.0f - this.H : cq1.w(this.c0, f8, 1.0f, 0.0f)) * f7));
                        this.x.draw(canvas);
                        if (this.R != -1) {
                            textPaint.setColor(this.J);
                        }
                        canvas.restore();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.y) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        canvas.translate(this.r != null ? pl.M(f3) + (r8.getIntrinsicWidth() / 2) : 0, (1.0f - this.H) * (this.I ? 1.0f : -1.0f) * pl.M(this.Q));
                        Drawable drawable3 = this.r;
                        if (drawable3 != null) {
                            drawable3.setBounds((-drawable3.getIntrinsicWidth()) - pl.M(6.0f), pl.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -pl.M(6.0f), pl.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            this.r.setAlpha((int) (this.H * f7));
                            this.r.draw(canvas);
                        }
                        textPaint.setAlpha((int) (f7 * this.H));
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
            this.R = -1;
            int measuredWidth4 = ((getMeasuredWidth() - this.y) / 2) - (this.h / 2);
            canvas.translate(measuredWidth4 + (this.r != null ? pl.M(3.0f) + (r4.getIntrinsicWidth() / 2) : 0), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
            Drawable drawable4 = this.r;
            if (drawable4 != null) {
                drawable4.setBounds((-drawable4.getIntrinsicWidth()) - pl.M(f2), pl.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -pl.M(f2), pl.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                this.r.setAlpha(rt7.d4);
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
        int M4 = pl.M(f2) + ((((getMeasuredWidth() - ceil) / 2) + ceil) - (this.h / 2));
        float f9 = M4;
        float measuredHeight = (getMeasuredHeight() / 2) - pl.M(10.0f);
        float f10 = M4 + this.h;
        float M5 = pl.M(10.0f) + (getMeasuredHeight() / 2);
        RectF rectF = this.f;
        rectF.set(f9, measuredHeight, f10, M5);
        canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
        canvas.drawText(this.b, rectF.centerX() - (this.c / f), rectF.top + pl.M(14.5f), textPaint2);
    }

    public void setCounter(int i) {
        if (this.a != i) {
            this.a = i;
            if (i == 0) {
                this.b = null;
                this.h = 0;
            } else {
                this.b = pl.p0(i, 0);
                this.c = (int) Math.ceil(this.d.measureText(r3));
                int max = Math.max(pl.M(20.0f), pl.M(12.0f) + this.c);
                if (this.h != max) {
                    this.h = max;
                }
            }
            invalidate();
        }
    }

    public void setReplaceOutEnd(float f) {
        this.b0 = f;
    }

    public void setRollChangedWords(boolean z) {
        this.S = z;
    }

    public void setText(CharSequence charSequence) {
        Typeface o = pl.o();
        TextPaint textPaint = this.E;
        textPaint.setTypeface(o);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    public void setTextColorKey(int i) {
        ValueAnimator valueAnimator;
        if (this.N != i && (valueAnimator = this.G) != null && valueAnimator.isRunning() && this.x != null) {
            this.R = this.N;
        }
        this.N = i;
        invalidate();
    }

    public void setTextInfo(CharSequence charSequence) {
        TextPaint textPaint = this.E;
        textPaint.setTypeface(null);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y + 1, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        fg0 fg0Var = this.F;
        return fg0Var != null ? fg0Var == drawable || super.verifyDrawable(drawable) : super.verifyDrawable(drawable);
    }
}
