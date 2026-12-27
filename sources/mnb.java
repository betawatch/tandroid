// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class mnb extends View implements m28 {
    public int H;
    public ValueAnimator I;
    public aa1 J;
    public float K;
    public ValueAnimator L;
    public RectF a;
    public ef5[] b;
    public float[] c;
    public float[] d;
    public float[] e;
    public float f;
    public ImageReceiver h;
    public Long n;
    public hp r;
    public hp s;
    public CharSequence w;
    public TextPaint x;
    public StaticLayout y;

    public final long a() {
        if (this.b == null) {
            return 0L;
        }
        long j = 0;
        for (int i = 0; i < this.b.length; i++) {
            long f = this.J.f(i);
            ef5 ef5Var = this.b[i];
            if (ef5Var != null && (ef5Var.b || f > 0)) {
                if (f <= 0) {
                    f = ef5Var.d;
                }
                j += f;
            }
        }
        return j;
    }

    public abstract void b();

    public final void c(boolean z) {
        boolean z2;
        ef5[] ef5VarArr = this.b;
        if (ef5VarArr == null) {
            return;
        }
        byte b = 0;
        long j = 0;
        for (int i = 0; i < ef5VarArr.length; i++) {
            long f = this.J.f(i);
            ef5 ef5Var = ef5VarArr[i];
            if (ef5Var != null && (ef5Var.b || f > 0)) {
                if (f <= 0) {
                    f = ef5Var.d;
                }
                j += f;
            }
        }
        this.H = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < ef5VarArr.length; i2++) {
            long f4 = this.J.f(i2);
            ef5 ef5Var2 = ef5VarArr[i2];
            if (ef5Var2 != null && (ef5Var2.b || f4 > 0)) {
                this.H++;
            }
            if (ef5Var2 == null || (!(z2 = ef5Var2.b) && f4 <= 0)) {
                this.d[i2] = 0.0f;
            } else {
                if (f4 <= 0) {
                    f4 = ef5Var2.d;
                }
                float f5 = f4 / j;
                if (f5 < 0.02777f) {
                    f5 = 0.02777f;
                }
                f2 += f5;
                if (f5 > f3 && (z2 || f4 > 0)) {
                    f3 = f5;
                }
                this.d[i2] = f5;
            }
        }
        if (f2 > 1.0f) {
            float f6 = 1.0f / f2;
            for (int i3 = 0; i3 < ef5VarArr.length; i3++) {
                if (ef5VarArr[i3] != null) {
                    float[] fArr = this.d;
                    fArr[i3] = fArr[i3] * f6;
                }
            }
        }
        if (!z) {
            System.arraycopy(this.d, 0, this.c, 0, ef5VarArr.length);
            return;
        }
        System.arraycopy(this.c, 0, this.e, 0, ef5VarArr.length);
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.I.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new lnb(this, ef5VarArr, b));
        this.I.addListener(new xbb(ef5VarArr, (byte) 5));
        this.I.setDuration(450L);
        this.I.setInterpolator(new eg4((byte) 1));
        this.I.start();
    }

    public final long d() {
        long a = a();
        String[] split = an.j0(a, false, false).split(" ");
        if (split.length > 1) {
            this.r.t(a == 0 ? " " : split[0], true, false);
            this.s.t(a != 0 ? split[1] : " ", true, false);
        }
        return a;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        q28.e().b(this, q28.r4);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        q28.e().n(this, q28.r4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        int i3;
        hp hpVar = this.s;
        ImageReceiver imageReceiver = this.h;
        hp hpVar2 = this.r;
        RectF rectF = this.a;
        if (this.b != null) {
            float f5 = 1.0f;
            float f6 = 0.0f;
            if (imageReceiver != null) {
                canvas.save();
                if (isPressed()) {
                    float f7 = this.K;
                    if (f7 != 1.0f) {
                        float min = (Math.min(40.0f, 1000.0f / an.r) / 100.0f) + f7;
                        this.K = min;
                        this.K = Utilities.i(min, 1.0f, 0.0f);
                        invalidate();
                    }
                }
                float z = jl4.z(1.0f, this.K, 0.15f, 0.85f);
                canvas.scale(z, z, imageReceiver.q(), imageReceiver.r());
            }
            int i4 = this.H;
            float f8 = this.f;
            if (i4 > 1) {
                if (f8 > 0.0f) {
                    float f9 = (float) (f8 - 0.04d);
                    this.f = f9;
                    if (f9 < 0.0f) {
                        this.f = 0.0f;
                    }
                }
            } else if (f8 < 1.0f) {
                float f10 = (float) (f8 + 0.04d);
                this.f = f10;
                if (f10 > 1.0f) {
                    this.f = 1.0f;
                }
            }
            boolean z2 = false;
            float f11 = 0.0f;
            int i5 = 0;
            while (true) {
                ef5[] ef5VarArr = this.b;
                int length = ef5VarArr.length;
                i = q28.d4;
                f = 10.0f;
                f2 = f6;
                if (i5 >= length) {
                    break;
                }
                ef5 ef5Var = ef5VarArr[i5];
                if (ef5Var != null) {
                    float f12 = this.c[i5];
                    if (f12 != f2) {
                        if (ef5Var.c) {
                            float z3 = jl4.z(1.0f, this.f, 10.0f, f12 * (-360.0f));
                            if (z3 > f2) {
                                z3 = f2;
                            }
                            ((Paint) ef5Var.e).setColor(fqd.v0(null, ef5Var.a, z2));
                            ((Paint) this.b[i5].e).setAlpha(q28.d4);
                            double width = rectF.width() / 2.0f;
                            i3 = i5;
                            if (Math.abs((float) (z3 * ((3.141592653589793d * width) / 180.0d))) <= 1.0f) {
                                double d = (-90.0f) - (360.0f * f11);
                                canvas.drawPoint(rectF.centerX() + ((float) (Math.cos(Math.toRadians(d)) * width)), rectF.centerY() + ((float) (Math.sin(Math.toRadians(d)) * width)), (Paint) this.b[i3].e);
                            } else {
                                ((Paint) this.b[i3].e).setStyle(Paint.Style.STROKE);
                                canvas.drawArc(rectF, (-90.0f) - (360.0f * f11), z3, false, (Paint) this.b[i3].e);
                            }
                        } else {
                            i3 = i5;
                        }
                        f11 += f12;
                        i5 = i3 + 1;
                        f6 = f2;
                        z2 = false;
                    }
                }
                i3 = i5;
                i5 = i3 + 1;
                f6 = f2;
                z2 = false;
            }
            float f13 = f2;
            int i6 = 0;
            while (true) {
                ef5[] ef5VarArr2 = this.b;
                if (i6 >= ef5VarArr2.length) {
                    break;
                }
                ef5 ef5Var2 = ef5VarArr2[i6];
                if (ef5Var2 != null) {
                    float f14 = this.c[i6];
                    if (f14 != f2) {
                        if (ef5Var2.c) {
                            i2 = i;
                            f3 = f;
                            f4 = f5;
                        } else {
                            float z4 = jl4.z(f5, this.f, f, f14 * (-360.0f));
                            if (z4 > f2) {
                                z4 = f2;
                            }
                            ((Paint) ef5Var2.e).setColor(fqd.v0(null, ef5Var2.a, false));
                            ((Paint) this.b[i6].e).setAlpha(i);
                            double width2 = rectF.width() / 2.0f;
                            f4 = f5;
                            if (Math.abs((float) (z4 * ((width2 * 3.141592653589793d) / 180.0d))) <= f4) {
                                double d2 = (-90.0f) - (f13 * 360.0f);
                                RectF rectF2 = rectF;
                                canvas.drawPoint(rectF.centerX() + ((float) (Math.cos(Math.toRadians(d2)) * width2)), rectF2.centerY() + ((float) (Math.sin(Math.toRadians(d2)) * width2)), (Paint) this.b[i6].e);
                                rectF = rectF2;
                                f3 = 10.0f;
                                i2 = q28.d4;
                            } else {
                                ((Paint) this.b[i6].e).setStyle(Paint.Style.STROKE);
                                Paint paint = (Paint) this.b[i6].e;
                                rectF = rectF;
                                f3 = 10.0f;
                                i2 = q28.d4;
                                canvas.drawArc(rectF, (-90.0f) - (f13 * 360.0f), z4, false, paint);
                            }
                        }
                        f13 += f14;
                        i6++;
                        f = f3;
                        i = i2;
                        f5 = f4;
                    }
                }
                i2 = i;
                f3 = f;
                f4 = f5;
                i6++;
                f = f3;
                i = i2;
                f5 = f4;
            }
            if (imageReceiver != null) {
                imageReceiver.g(canvas);
                canvas.restore();
            }
            if (hpVar2 != null) {
                int i7 = fqd.d5;
                hpVar2.u(fqd.v0(null, i7, false));
                hpVar.u(fqd.v0(null, i7, false));
                if (this.n != null) {
                    float c = hpVar.c() + hpVar2.c() + an.M(4.0f);
                    float width3 = (getWidth() - c) / 2.0f;
                    hpVar2.setBounds(0, an.M(115.0f), (int) (hpVar2.c() + width3), an.M(145.0f));
                    hpVar.setBounds((int) ((width3 + c) - hpVar.c()), an.M(118.0f), getWidth(), an.M(148.0f));
                }
                hpVar2.draw(canvas);
                hpVar.draw(canvas);
            }
            if (this.y != null) {
                canvas.save();
                dd9.m(this.y.getHeight() - an.M(13.0f), 2.0f, an.M(148.0f), an.M(30.0f), canvas);
                this.x.setColor(fqd.v0(null, fqd.d5, false));
                this.y.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        CharSequence charSequence = this.w;
        ImageReceiver imageReceiver = this.h;
        RectF rectF = this.a;
        hp hpVar = this.s;
        hp hpVar2 = this.r;
        Long l = this.n;
        if (l != null) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(166.0f), TLObject.FLAG_30));
            i3 = g09.E(110.0f, View.MeasureSpec.getSize(i), 2);
            rectF.set(an.M(3.0f) + i3, an.M(3.0f), an.M(107.0f) + i3, an.M(107.0f));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(110.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(110.0f), TLObject.FLAG_30));
            rectF.set(an.M(3.0f), an.M(3.0f), an.M(107.0f), an.M(107.0f));
            i3 = 0;
        }
        c93 c93Var = c93.h;
        hpVar2.n(0.18f, 300L, c93Var);
        hpVar2.w(an.M(24.0f));
        hpVar2.x(an.o());
        hpVar.n(0.18f, 300L, c93Var);
        if (l != null) {
            hpVar.w(an.M(16.0f));
            hpVar2.b = 5;
            hpVar.b = 3;
        } else {
            hpVar.w(an.M(13.0f));
            int textSize = (int) hpVar2.a.getTextSize();
            int textSize2 = (int) hpVar.a.getTextSize();
            int M = ((an.M(110.0f) - textSize) - textSize2) / 2;
            int i4 = textSize + M;
            hpVar2.setBounds(0, M, getMeasuredWidth(), i4);
            hpVar.setBounds(0, an.M(2.0f) + i4, getMeasuredWidth(), an.M(2.0f) + i4 + textSize2);
            hpVar2.b = 17;
            hpVar.b = 17;
        }
        if (charSequence != null) {
            TextPaint textPaint = this.x;
            if (textPaint == null) {
                textPaint = new TextPaint(1);
                this.x = textPaint;
            }
            textPaint.setTextSize(an.M(13.0f));
            int size = View.MeasureSpec.getSize(i) - an.M(60.0f);
            TextPaint textPaint2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.y = yib.d(charSequence, textPaint2, false, size, 1);
        }
        if (imageReceiver != null) {
            imageReceiver.h0(an.M(10.0f) + i3, an.M(10.0f), an.M(90.0f), an.M(90.0f));
            imageReceiver.p0(an.M(45.0f));
        }
        d();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Long l;
        ImageReceiver imageReceiver = this.h;
        boolean z = imageReceiver != null && (l = this.n) != null && l.longValue() != Long.MAX_VALUE && motionEvent.getX() > imageReceiver.O0 && motionEvent.getX() <= imageReceiver.v() && motionEvent.getY() > imageReceiver.P0 && motionEvent.getY() <= imageReceiver.w();
        if (motionEvent.getAction() == 0) {
            if (z) {
                setPressed(true);
                return true;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (z && motionEvent.getAction() != 3) {
                an.i3(new ubb((Object) this, (byte) 16), 80L);
            }
            setPressed(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCacheModel(aa1 aa1Var) {
        this.J = aa1Var;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.L) != null) {
                valueAnimator.removeAllListeners();
                this.L.cancel();
            }
            if (z) {
                return;
            }
            float f = this.K;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.L = ofFloat;
                ofFloat.addUpdateListener(new gfa(this, (byte) 27));
                this.L.addListener(new xbb(this, (byte) 6));
                w50.p(2.0f, this.L);
                this.L.setDuration(350L);
                this.L.start();
            }
        }
    }
}
