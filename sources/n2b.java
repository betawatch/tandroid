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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class n2b extends View implements fq7 {
    public int H;
    public ValueAnimator I;
    public f81 J;
    public float K;
    public ValueAnimator L;
    public RectF a;
    public o65[] b;
    public float[] c;
    public float[] d;
    public float[] e;
    public float f;
    public ImageReceiver h;
    public Long n;
    public wo r;
    public wo s;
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
            o65 o65Var = this.b[i];
            if (o65Var != null && (o65Var.b || f > 0)) {
                if (f <= 0) {
                    f = o65Var.d;
                }
                j += f;
            }
        }
        return j;
    }

    public abstract void b();

    public final void c(boolean z) {
        boolean z2;
        o65[] o65VarArr = this.b;
        if (o65VarArr == null) {
            return;
        }
        byte b = 0;
        long j = 0;
        for (int i = 0; i < o65VarArr.length; i++) {
            long f = this.J.f(i);
            o65 o65Var = o65VarArr[i];
            if (o65Var != null && (o65Var.b || f > 0)) {
                if (f <= 0) {
                    f = o65Var.d;
                }
                j += f;
            }
        }
        this.H = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < o65VarArr.length; i2++) {
            long f4 = this.J.f(i2);
            o65 o65Var2 = o65VarArr[i2];
            if (o65Var2 != null && (o65Var2.b || f4 > 0)) {
                this.H++;
            }
            if (o65Var2 == null || (!(z2 = o65Var2.b) && f4 <= 0)) {
                this.d[i2] = 0.0f;
            } else {
                if (f4 <= 0) {
                    f4 = o65Var2.d;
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
            for (int i3 = 0; i3 < o65VarArr.length; i3++) {
                if (o65VarArr[i3] != null) {
                    float[] fArr = this.d;
                    fArr[i3] = fArr[i3] * f6;
                }
            }
        }
        if (!z) {
            System.arraycopy(this.d, 0, this.c, 0, o65VarArr.length);
            return;
        }
        System.arraycopy(this.c, 0, this.e, 0, o65VarArr.length);
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.I.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new m2b(this, o65VarArr, b));
        this.I.addListener(new qna(o65VarArr, (byte) 6));
        this.I.setDuration(450L);
        this.I.setInterpolator(new x84((byte) 1));
        this.I.start();
    }

    public final long d() {
        long a = a();
        String[] split = pm.j0(a, false, false).split(" ");
        if (split.length > 1) {
            this.r.t(a == 0 ? " " : split[0], true, false);
            this.s.t(a != 0 ? split[1] : " ", true, false);
        }
        return a;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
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
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        jq7.e().n(this, jq7.r4);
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
        wo woVar = this.s;
        ImageReceiver imageReceiver = this.h;
        wo woVar2 = this.r;
        RectF rectF = this.a;
        if (this.b != null) {
            float f5 = 1.0f;
            float f6 = 0.0f;
            if (imageReceiver != null) {
                canvas.save();
                if (isPressed()) {
                    float f7 = this.K;
                    if (f7 != 1.0f) {
                        float min = (Math.min(40.0f, 1000.0f / pm.r) / 100.0f) + f7;
                        this.K = min;
                        this.K = Utilities.i(min, 1.0f, 0.0f);
                        invalidate();
                    }
                }
                float A = vd4.A(1.0f, this.K, 0.15f, 0.85f);
                canvas.scale(A, A, imageReceiver.q(), imageReceiver.r());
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
            boolean z = false;
            float f11 = 0.0f;
            int i5 = 0;
            while (true) {
                o65[] o65VarArr = this.b;
                int length = o65VarArr.length;
                i = jq7.d4;
                f = 10.0f;
                f2 = f6;
                if (i5 >= length) {
                    break;
                }
                o65 o65Var = o65VarArr[i5];
                if (o65Var != null) {
                    float f12 = this.c[i5];
                    if (f12 != f2) {
                        if (o65Var.c) {
                            float A2 = vd4.A(1.0f, this.f, 10.0f, f12 * (-360.0f));
                            if (A2 > f2) {
                                A2 = f2;
                            }
                            ((Paint) o65Var.e).setColor(eve.v0(null, o65Var.a, z));
                            ((Paint) this.b[i5].e).setAlpha(jq7.d4);
                            double width = rectF.width() / 2.0f;
                            i3 = i5;
                            if (Math.abs((float) (A2 * ((3.141592653589793d * width) / 180.0d))) <= 1.0f) {
                                double d = (-90.0f) - (360.0f * f11);
                                canvas.drawPoint(rectF.centerX() + ((float) (Math.cos(Math.toRadians(d)) * width)), rectF.centerY() + ((float) (Math.sin(Math.toRadians(d)) * width)), (Paint) this.b[i3].e);
                            } else {
                                ((Paint) this.b[i3].e).setStyle(Paint.Style.STROKE);
                                canvas.drawArc(rectF, (-90.0f) - (360.0f * f11), A2, false, (Paint) this.b[i3].e);
                            }
                        } else {
                            i3 = i5;
                        }
                        f11 += f12;
                        i5 = i3 + 1;
                        f6 = f2;
                        z = false;
                    }
                }
                i3 = i5;
                i5 = i3 + 1;
                f6 = f2;
                z = false;
            }
            float f13 = f2;
            int i6 = 0;
            while (true) {
                o65[] o65VarArr2 = this.b;
                if (i6 >= o65VarArr2.length) {
                    break;
                }
                o65 o65Var2 = o65VarArr2[i6];
                if (o65Var2 != null) {
                    float f14 = this.c[i6];
                    if (f14 != f2) {
                        if (o65Var2.c) {
                            i2 = i;
                            f3 = f;
                            f4 = f5;
                        } else {
                            float A3 = vd4.A(f5, this.f, f, f14 * (-360.0f));
                            if (A3 > f2) {
                                A3 = f2;
                            }
                            ((Paint) o65Var2.e).setColor(eve.v0(null, o65Var2.a, false));
                            ((Paint) this.b[i6].e).setAlpha(i);
                            double width2 = rectF.width() / 2.0f;
                            f4 = f5;
                            if (Math.abs((float) (A3 * ((width2 * 3.141592653589793d) / 180.0d))) <= f4) {
                                double d2 = (-90.0f) - (f13 * 360.0f);
                                RectF rectF2 = rectF;
                                canvas.drawPoint(rectF.centerX() + ((float) (Math.cos(Math.toRadians(d2)) * width2)), rectF2.centerY() + ((float) (Math.sin(Math.toRadians(d2)) * width2)), (Paint) this.b[i6].e);
                                rectF = rectF2;
                                f3 = 10.0f;
                                i2 = jq7.d4;
                            } else {
                                ((Paint) this.b[i6].e).setStyle(Paint.Style.STROKE);
                                Paint paint = (Paint) this.b[i6].e;
                                rectF = rectF;
                                f3 = 10.0f;
                                i2 = jq7.d4;
                                canvas.drawArc(rectF, (-90.0f) - (f13 * 360.0f), A3, false, paint);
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
            if (woVar2 != null) {
                int i7 = eve.d5;
                woVar2.u(eve.v0(null, i7, false));
                woVar.u(eve.v0(null, i7, false));
                if (this.n != null) {
                    float c = woVar.c() + woVar2.c() + pm.M(4.0f);
                    float width3 = (getWidth() - c) / 2.0f;
                    woVar2.setBounds(0, pm.M(115.0f), (int) (woVar2.c() + width3), pm.M(145.0f));
                    woVar.setBounds((int) ((width3 + c) - woVar.c()), pm.M(118.0f), getWidth(), pm.M(148.0f));
                }
                woVar2.draw(canvas);
                woVar.draw(canvas);
            }
            if (this.y != null) {
                canvas.save();
                dja.q(this.y.getHeight() - pm.M(13.0f), 2.0f, pm.M(148.0f), pm.M(30.0f), canvas);
                this.x.setColor(eve.v0(null, eve.d5, false));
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
        wo woVar = this.s;
        wo woVar2 = this.r;
        Long l = this.n;
        if (l != null) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(166.0f), TLObject.FLAG_30));
            i3 = qm8.E(110.0f, View.MeasureSpec.getSize(i), 2);
            rectF.set(pm.M(3.0f) + i3, pm.M(3.0f), pm.M(107.0f) + i3, pm.M(107.0f));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(110.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(110.0f), TLObject.FLAG_30));
            rectF.set(pm.M(3.0f), pm.M(3.0f), pm.M(107.0f), pm.M(107.0f));
            i3 = 0;
        }
        q33 q33Var = q33.h;
        woVar2.n(0.18f, 300L, q33Var);
        woVar2.w(pm.M(24.0f));
        woVar2.x(pm.o());
        woVar.n(0.18f, 300L, q33Var);
        if (l != null) {
            woVar.w(pm.M(16.0f));
            woVar2.b = 5;
            woVar.b = 3;
        } else {
            woVar.w(pm.M(13.0f));
            int textSize = (int) woVar2.a.getTextSize();
            int textSize2 = (int) woVar.a.getTextSize();
            int M = ((pm.M(110.0f) - textSize) - textSize2) / 2;
            int i4 = textSize + M;
            woVar2.setBounds(0, M, getMeasuredWidth(), i4);
            woVar.setBounds(0, pm.M(2.0f) + i4, getMeasuredWidth(), pm.M(2.0f) + i4 + textSize2);
            woVar2.b = 17;
            woVar.b = 17;
        }
        if (charSequence != null) {
            TextPaint textPaint = this.x;
            if (textPaint == null) {
                textPaint = new TextPaint(1);
                this.x = textPaint;
            }
            textPaint.setTextSize(pm.M(13.0f));
            int size = View.MeasureSpec.getSize(i) - pm.M(60.0f);
            TextPaint textPaint2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.y = pya.d(charSequence, textPaint2, false, size, 1);
        }
        if (imageReceiver != null) {
            imageReceiver.g0(pm.M(10.0f) + i3, pm.M(10.0f), pm.M(90.0f), pm.M(90.0f));
            imageReceiver.o0(pm.M(45.0f));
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
                pm.i3(new kqa(this, (byte) 17), 80L);
            }
            setPressed(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCacheModel(f81 f81Var) {
        this.J = f81Var;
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
                ofFloat.addUpdateListener(new vx9(this, (byte) 27));
                this.L.addListener(new qna(this, (byte) 7));
                b50.p(2.0f, this.L);
                this.L.setDuration(350L);
                this.L.start();
            }
        }
    }
}
