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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class b03 {
    public float A;
    public float B;
    public boolean C;
    public float D;
    public final boolean E;
    public boolean F;
    public View G;
    public final stb I;
    public boolean a;
    public Paint d;
    public boolean g;
    public int h;
    public String i;
    public boolean j;
    public ValueAnimator k;
    public float m;
    public StaticLayout n;
    public StaticLayout o;
    public StaticLayout p;
    public StaticLayout q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int x;
    public int y;
    public float b = 1.0f;
    public int c = -1;
    public TextPaint e = new TextPaint(1);
    public final RectF f = new RectF();
    public float l = 1.0f;
    public int v = wtb.jg;
    public int w = wtb.kg;
    public int z = 17;
    public byte H = 0;

    public b03(View view, boolean z, stb stbVar) {
        this.G = view;
        this.I = stbVar;
        this.E = z;
        if (z) {
            Paint paint = new Paint(1);
            this.d = paint;
            paint.setColor(-16777216);
        }
        this.e.setTypeface(pl.o());
        this.e.setTextSize(pl.M(13.0f));
    }

    public final void a(Canvas canvas) {
        float f;
        boolean z;
        Paint paint;
        byte b = this.H;
        if (b != 1 && b != 2) {
            int i = this.v;
            stb stbVar = this.I;
            int v0 = wtb.v0(i, stbVar);
            int v02 = wtb.v0(this.w, stbVar);
            if (this.u != v0) {
                this.u = v0;
                this.e.setColor(v0);
            }
            Paint paint2 = this.d;
            if (paint2 != null && this.t != v02) {
                this.t = v02;
                paint2.setColor(v02);
            }
        }
        float f2 = this.l;
        if (f2 == 1.0f) {
            b(canvas);
            return;
        }
        int i2 = this.c;
        if (i2 == 0 || i2 == 1) {
            e(this.s);
            float f3 = (this.s / 2.0f) + this.A;
            float f4 = this.x / 2.0f;
            canvas.save();
            int i3 = this.c;
            float f5 = this.l;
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
        float M = (this.x - pl.M(23.0f)) / 2.0f;
        int i4 = this.s;
        int i5 = this.r;
        float z2 = i4 == i5 ? i4 : en4.z(1.0f, f6, i5, i4 * f6);
        e(z2);
        if (this.j) {
            float f7 = this.l;
            f = ((f7 <= 0.5f ? k63.g.getInterpolation(f7 * 2.0f) : k63.i.getInterpolation(1.0f - ((f7 - 0.5f) * 2.0f))) * 0.1f) + 1.0f;
        } else {
            f = 1.0f;
        }
        float f8 = this.B;
        RectF rectF = this.f;
        rectF.set(f8, M, z2 + f8 + pl.M(11.0f), pl.M(23.0f) + M);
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
        if (this.E && (paint = this.d) != null) {
            float f10 = pl.p * 11.5f;
            canvas.drawRoundRect(rectF, f10, f10, paint);
            if (this.g && wtb.b1()) {
                float f11 = 11.5f * pl.p;
                canvas.drawRoundRect(rectF, f11, f11, wtb.h2);
            }
        }
        if (z) {
            canvas.restore();
        }
        canvas.clipRect(rectF);
        boolean z3 = this.C != this.j;
        if (this.q != null) {
            canvas.save();
            float f12 = this.A;
            float M2 = pl.M(4.0f) + M;
            int M3 = pl.M(13.0f);
            if (!z3) {
                M3 = -M3;
            }
            canvas.translate(f12, en4.z(1.0f, f6, M3, M2));
            this.e.setAlpha((int) (f6 * 255.0f));
            this.q.draw(canvas);
            canvas.restore();
        } else if (this.n != null) {
            canvas.save();
            float f13 = this.A;
            float M4 = pl.M(4.0f) + M;
            int M5 = pl.M(13.0f);
            if (!z3) {
                M5 = -M5;
            }
            canvas.translate(f13, en4.z(1.0f, f6, M5, M4));
            this.e.setAlpha((int) (f6 * 255.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
        if (this.o != null) {
            canvas.save();
            canvas.translate(this.A, ((z3 ? -pl.M(13.0f) : pl.M(13.0f)) * f6) + pl.M(4.0f) + M);
            this.e.setAlpha((int) ((1.0f - f6) * 255.0f));
            this.o.draw(canvas);
            canvas.restore();
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(this.A, M + pl.M(4.0f));
            this.e.setAlpha(es7.d4);
            this.p.draw(canvas);
            canvas.restore();
        }
        this.e.setAlpha(es7.d4);
        canvas.restore();
    }

    public final void b(Canvas canvas) {
        boolean z;
        float M = (this.x - pl.M(23.0f)) / 2.0f;
        e(this.s);
        float f = this.B;
        RectF rectF = this.f;
        rectF.set(f, M, this.s + f + pl.M(11.0f), pl.M(23.0f) + M);
        if (this.d != null && this.E) {
            if (this.b != 1.0f) {
                canvas.save();
                float f2 = this.b;
                canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                z = true;
            } else {
                z = false;
            }
            float f3 = pl.p * 11.5f;
            canvas.drawRoundRect(rectF, f3, f3, this.d);
            if (this.g && wtb.b1()) {
                float f4 = 11.5f * pl.p;
                canvas.drawRoundRect(rectF, f4, f4, wtb.h2);
            }
            if (z) {
                canvas.restore();
            }
        }
        if (this.n != null) {
            canvas.save();
            canvas.translate(this.A, M + pl.M(4.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public final void c(int i, boolean z) {
        View view;
        View view2;
        String p0 = this.a ? pl.p0(i, 0) : String.valueOf(i);
        if (TextUtils.equals(p0, this.i)) {
            return;
        }
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (i > 0 && this.F && (view2 = this.G) != null) {
            view2.setVisibility(0);
        }
        boolean z2 = Math.abs(i - this.h) > 99 ? false : z;
        byte b = 1;
        if (!z2) {
            this.h = i;
            this.i = p0;
            if (i == 0) {
                if (!this.F || (view = this.G) == null) {
                    return;
                }
                view.setVisibility(8);
                return;
            }
            this.s = Math.max(pl.M(12.0f), (int) Math.ceil(this.e.measureText(p0.toString())));
            StaticLayout staticLayout = new StaticLayout(p0, this.e, this.s, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.n = staticLayout;
            this.m = staticLayout.getLineCount() >= 1 ? this.n.getLineWidth(0) : 0.0f;
            View view3 = this.G;
            if (view3 != null) {
                view3.invalidate();
                return;
            }
            return;
        }
        if (z2) {
            ValueAnimator valueAnimator2 = this.k;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.k = ofFloat;
            ofFloat.addUpdateListener(new ht1(this, (byte) 18));
            this.k.addListener(new fi2(this, (byte) 3));
            if (this.h <= 0) {
                this.c = 0;
                this.k.setDuration(220L);
                this.k.setInterpolator(new OvershootInterpolator());
            } else if (i == 0) {
                this.c = 1;
                this.k.setDuration(150L);
                this.k.setInterpolator(k63.f);
            } else {
                this.c = 2;
                this.k.setDuration(430L);
                this.k.setInterpolator(k63.f);
            }
            if (this.n != null) {
                String str = this.i;
                if (str.length() == p0.length()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(p0);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(p0);
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        if (str.charAt(i2) == p0.charAt(i2)) {
                            int i3 = i2 + 1;
                            spannableStringBuilder.setSpan(new d03(b), i2, i3, 0);
                            spannableStringBuilder2.setSpan(new d03(b), i2, i3, 0);
                        } else {
                            spannableStringBuilder3.setSpan(new d03(b), i2, i2 + 1, 0);
                        }
                    }
                    int max = Math.max(pl.M(12.0f), (int) Math.ceil(this.e.measureText(str.toString())));
                    TextPaint textPaint = this.e;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    this.o = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                    this.p = new StaticLayout(spannableStringBuilder3, this.e, max, alignment, 1.0f, 0.0f, false);
                    this.q = new StaticLayout(spannableStringBuilder2, this.e, max, alignment, 1.0f, 0.0f, false);
                } else {
                    this.o = this.n;
                }
            }
            this.r = this.s;
            this.j = i > this.h;
            this.k.start();
        }
        if (i > 0) {
            this.s = Math.max(pl.M(12.0f), (int) Math.ceil(this.e.measureText(p0.toString())));
            StaticLayout staticLayout2 = new StaticLayout(p0, this.e, this.s, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.n = staticLayout2;
            this.m = staticLayout2.getLineCount() >= 1 ? this.n.getLineWidth(0) : 0.0f;
        }
        this.h = i;
        this.i = p0;
        View view4 = this.G;
        if (view4 != null) {
            view4.invalidate();
        }
    }

    public final void d(int i, int i2) {
        if (i != this.x) {
            int i3 = this.h;
            this.h = -1;
            c(i3, this.c == 0);
            this.x = i;
        }
        this.y = i2;
    }

    public final void e(float f) {
        float f2;
        float M = this.E ? pl.M(5.5f) : 0.0f;
        int i = this.z;
        if (i == 5) {
            float f3 = this.y - M;
            this.A = f3;
            float f4 = this.D;
            if (f4 != 0.0f) {
                f2 = f3 - Math.max((f / 2.0f) + f4, f);
                this.A = f2;
            } else {
                f2 = f3 - f;
                this.A = f2;
            }
        } else if (i == 3) {
            this.A = M;
            f2 = M;
        } else {
            f2 = (int) ((this.y - f) / 2.0f);
            this.A = f2;
        }
        this.B = f2 - M;
    }
}
