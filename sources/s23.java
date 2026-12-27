// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s23 {
    public float A;
    public boolean B;
    public float C;
    public final boolean D;
    public boolean E;
    public View F;
    public final bqd H;
    public boolean a;
    public Paint d;
    public int g;
    public String h;
    public boolean i;
    public ValueAnimator j;
    public float l;
    public StaticLayout m;
    public StaticLayout n;
    public StaticLayout o;
    public StaticLayout p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int w;
    public int x;
    public float z;
    public float b = 1.0f;
    public int c = -1;
    public TextPaint e = new TextPaint(1);
    public final RectF f = new RectF();
    public float k = 1.0f;
    public int u = fqd.dg;
    public int v = fqd.eg;
    public int y = 17;
    public byte G = 0;

    public s23(bqd bqdVar, View view, boolean z) {
        this.F = view;
        this.H = bqdVar;
        this.D = z;
        if (z) {
            Paint paint = new Paint(1);
            this.d = paint;
            paint.setColor(-16777216);
        }
        this.e.setTypeface(an.o());
        this.e.setTextSize(an.M(13.0f));
    }

    public final void a(Canvas canvas) {
        float f;
        boolean z;
        Paint paint;
        byte b = this.G;
        if (b != 1 && b != 2) {
            int i = this.u;
            bqd bqdVar = this.H;
            int u0 = fqd.u0(i, bqdVar);
            int u02 = fqd.u0(this.v, bqdVar);
            if (this.t != u0) {
                this.t = u0;
                this.e.setColor(u0);
            }
            Paint paint2 = this.d;
            if (paint2 != null && this.s != u02) {
                this.s = u02;
                paint2.setColor(u02);
            }
        }
        float f2 = this.k;
        if (f2 == 1.0f) {
            b(canvas);
            return;
        }
        int i2 = this.c;
        if (i2 == 0 || i2 == 1) {
            e(this.r);
            float f3 = (this.r / 2.0f) + this.z;
            float f4 = this.w / 2.0f;
            canvas.save();
            int i3 = this.c;
            float f5 = this.k;
            if (i3 != 0) {
                f5 = 1.0f - f5;
            }
            canvas.scale(f5, f5, f3, f4);
            b(canvas);
            canvas.restore();
            return;
        }
        float f6 = f2 * 2.0f;
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        float M = (this.w - an.M(23.0f)) / 2.0f;
        int i4 = this.r;
        int i5 = this.q;
        float z2 = i4 == i5 ? i4 : jl4.z(1.0f, f6, i5, i4 * f6);
        e(z2);
        if (this.i) {
            float f7 = this.k;
            f = ((f7 <= 0.5f ? c93.g.getInterpolation(f7 * 2.0f) : c93.i.getInterpolation(1.0f - ((f7 - 0.5f) * 2.0f))) * 0.1f) + 1.0f;
        } else {
            f = 1.0f;
        }
        float f8 = this.A;
        RectF rectF = this.f;
        rectF.set(f8, M, z2 + f8 + an.M(11.0f), an.M(23.0f) + M);
        canvas.save();
        canvas.scale(f, f, rectF.centerX(), rectF.centerY());
        if (this.b != 1.0f) {
            canvas.save();
            float f9 = this.b;
            canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            z = true;
        } else {
            z = false;
        }
        if (this.D && (paint = this.d) != null) {
            float f10 = 11.5f * an.p;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
        if (z) {
            canvas.restore();
        }
        canvas.clipRect(rectF);
        boolean z3 = this.B != this.i;
        if (this.p != null) {
            canvas.save();
            float f11 = this.z;
            float M2 = an.M(4.0f) + M;
            int M3 = an.M(13.0f);
            if (!z3) {
                M3 = -M3;
            }
            canvas.translate(f11, jl4.z(1.0f, f6, M3, M2));
            this.e.setAlpha((int) (f6 * 255.0f));
            this.p.draw(canvas);
            canvas.restore();
        } else if (this.m != null) {
            canvas.save();
            float f12 = this.z;
            float M4 = an.M(4.0f) + M;
            int M5 = an.M(13.0f);
            if (!z3) {
                M5 = -M5;
            }
            canvas.translate(f12, jl4.z(1.0f, f6, M5, M4));
            this.e.setAlpha((int) (f6 * 255.0f));
            this.m.draw(canvas);
            canvas.restore();
        }
        if (this.n != null) {
            canvas.save();
            canvas.translate(this.z, ((z3 ? -an.M(13.0f) : an.M(13.0f)) * f6) + an.M(4.0f) + M);
            this.e.setAlpha((int) ((1.0f - f6) * 255.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
        if (this.o != null) {
            canvas.save();
            canvas.translate(this.z, M + an.M(4.0f));
            this.e.setAlpha(q28.d4);
            this.o.draw(canvas);
            canvas.restore();
        }
        this.e.setAlpha(q28.d4);
        canvas.restore();
    }

    public final void b(Canvas canvas) {
        boolean z;
        float M = (this.w - an.M(23.0f)) / 2.0f;
        e(this.r);
        float f = this.A;
        RectF rectF = this.f;
        rectF.set(f, M, this.r + f + an.M(11.0f), an.M(23.0f) + M);
        if (this.d != null && this.D) {
            if (this.b != 1.0f) {
                canvas.save();
                float f2 = this.b;
                canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                z = true;
            } else {
                z = false;
            }
            float f3 = 11.5f * an.p;
            canvas.drawRoundRect(rectF, f3, f3, this.d);
            if (z) {
                canvas.restore();
            }
        }
        if (this.m != null) {
            canvas.save();
            canvas.translate(this.z, M + an.M(4.0f));
            this.m.draw(canvas);
            canvas.restore();
        }
    }

    public final void c(int i, boolean z) {
        View view;
        View view2;
        String p0 = this.a ? an.p0(i, 0) : String.valueOf(i);
        if (TextUtils.equals(p0, this.h)) {
            return;
        }
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (i > 0 && this.E && (view2 = this.F) != null) {
            view2.setVisibility(0);
        }
        boolean z2 = Math.abs(i - this.g) > 99 ? false : z;
        byte b = 1;
        if (!z2) {
            this.g = i;
            this.h = p0;
            if (i == 0) {
                if (!this.E || (view = this.F) == null) {
                    return;
                }
                view.setVisibility(8);
                return;
            }
            this.r = Math.max(an.M(12.0f), (int) Math.ceil(this.e.measureText(p0.toString())));
            StaticLayout staticLayout = new StaticLayout(p0, this.e, this.r, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.m = staticLayout;
            this.l = staticLayout.getLineCount() >= 1 ? this.m.getLineWidth(0) : 0.0f;
            View view3 = this.F;
            if (view3 != null) {
                view3.invalidate();
                return;
            }
            return;
        }
        if (z2) {
            ValueAnimator valueAnimator2 = this.j;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.k = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.j = ofFloat;
            ofFloat.addUpdateListener(new uu1(this, (byte) 19));
            this.j.addListener(new pi2((Object) this, (byte) 6));
            if (this.g <= 0) {
                this.c = 0;
                this.j.setDuration(220L);
                this.j.setInterpolator(new OvershootInterpolator());
            } else if (i == 0) {
                this.c = 1;
                this.j.setDuration(150L);
                this.j.setInterpolator(c93.f);
            } else {
                this.c = 2;
                this.j.setDuration(430L);
                this.j.setInterpolator(c93.f);
            }
            if (this.m != null) {
                String str = this.h;
                if (str.length() == p0.length()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(p0);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(p0);
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        if (str.charAt(i2) == p0.charAt(i2)) {
                            int i3 = i2 + 1;
                            spannableStringBuilder.setSpan(new u23(b), i2, i3, 0);
                            spannableStringBuilder2.setSpan(new u23(b), i2, i3, 0);
                        } else {
                            spannableStringBuilder3.setSpan(new u23(b), i2, i2 + 1, 0);
                        }
                    }
                    int max = Math.max(an.M(12.0f), (int) Math.ceil(this.e.measureText(str.toString())));
                    TextPaint textPaint = this.e;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    this.n = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                    this.o = new StaticLayout(spannableStringBuilder3, this.e, max, alignment, 1.0f, 0.0f, false);
                    this.p = new StaticLayout(spannableStringBuilder2, this.e, max, alignment, 1.0f, 0.0f, false);
                } else {
                    this.n = this.m;
                }
            }
            this.q = this.r;
            this.i = i > this.g;
            this.j.start();
        }
        if (i > 0) {
            this.r = Math.max(an.M(12.0f), (int) Math.ceil(this.e.measureText(p0.toString())));
            StaticLayout staticLayout2 = new StaticLayout(p0, this.e, this.r, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.m = staticLayout2;
            this.l = staticLayout2.getLineCount() >= 1 ? this.m.getLineWidth(0) : 0.0f;
        }
        this.g = i;
        this.h = p0;
        View view4 = this.F;
        if (view4 != null) {
            view4.invalidate();
        }
    }

    public final void d(int i, int i2) {
        if (i != this.w) {
            int i3 = this.g;
            this.g = -1;
            c(i3, this.c == 0);
            this.g = i3;
            this.w = i;
        }
        this.x = i2;
    }

    public final void e(float f) {
        float f2;
        float M = this.D ? an.M(5.5f) : 0.0f;
        int i = this.y;
        if (i == 5) {
            float f3 = this.x - M;
            this.z = f3;
            float f4 = this.C;
            if (f4 != 0.0f) {
                f2 = f3 - Math.max((f / 2.0f) + f4, f);
                this.z = f2;
            } else {
                f2 = f3 - f;
                this.z = f2;
            }
        } else if (i == 3) {
            this.z = M;
            f2 = M;
        } else {
            f2 = (int) ((this.x - f) / 2.0f);
            this.z = f2;
        }
        this.A = f2 - M;
    }
}
