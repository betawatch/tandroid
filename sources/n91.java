// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n91 extends FrameLayout {
    public static final /* synthetic */ int H = 0;
    public final kpa a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final lh3 s;
    public final SparseArray w;
    public final SparseArray x;
    public final /* synthetic */ q91 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(q91 q91Var, Context context) {
        super(context);
        this.y = q91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        byte b = 2;
        byte b2 = 1;
        if (q91Var.i0 == 0 && q91Var.h0) {
            kpaVar.setOnLongClickListener(new lu(this, b2));
            kpaVar.setOnClickListener(new i6(this, b));
        }
        int i = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i, false), 2, -1);
        xve M = bwe.M(i);
        kpaVar.setBackground(d0);
        bwe.j(kpaVar, d0, null, M, null);
        kpaVar.setTextSize(15);
        kpaVar.setTypeface(pm.o());
        kpaVar.setGravity(17);
        bwe.W(kpaVar, ave.A6, null);
        addView(kpaVar, g2i.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        lh3 lh3Var = new lh3(context, new r31(this, context, b2));
        this.s = lh3Var;
        ((GestureDetector) lh3Var.b).setIsLongpressEnabled(q91Var.i0 == 0);
    }

    public final void a(int i, int i2, int i3, boolean z, boolean z2) {
        float f;
        float f2;
        final float f3;
        float f4;
        final float f5;
        SparseArray sparseArray = this.w;
        ValueAnimator valueAnimator = (ValueAnimator) sparseArray.get(i);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float measuredWidth = getMeasuredWidth() / 7.0f;
        SparseArray sparseArray2 = this.x;
        p91 p91Var = (p91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (p91Var != null) {
            float f7 = p91Var.a;
            f2 = p91Var.b;
            f3 = p91Var.c;
            f = f7;
        } else {
            f = (measuredWidth / 2.0f) + (i2 * measuredWidth);
            f2 = f;
            f3 = 0.0f;
        }
        if (z) {
            float f8 = measuredWidth / 2.0f;
            f4 = (i2 * measuredWidth) + f8;
            float f9 = (measuredWidth * i3) + f8;
            f6 = 1.0f;
            f5 = f9;
        } else {
            f4 = f;
            f5 = f2;
        }
        final p91 p91Var2 = new p91();
        p91Var2.a = f;
        p91Var2.b = f2;
        sparseArray2.put(i, p91Var2);
        if (!z2) {
            p91Var2.a = f4;
            p91Var2.b = f5;
            p91Var2.c = f6;
            invalidate();
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(dv3.e);
        final float f10 = f4;
        final float f11 = f;
        final float f12 = f2;
        final float f13 = f6;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j91
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f14 = f10;
                float f15 = f11;
                float A = of4.A(f14, f15, floatValue, f15);
                p91 p91Var3 = p91Var2;
                p91Var3.a = A;
                float f16 = f5;
                float f17 = f12;
                p91Var3.b = of4.A(f16, f17, floatValue, f17);
                float f18 = f13;
                float f19 = f3;
                p91Var3.c = of4.A(f18, f19, floatValue, f19);
                n91.this.invalidate();
            }
        });
        duration.addListener(new m91(this, p91Var2, f10, f5, f13, i, z));
        duration.start();
        sparseArray.put(i, duration);
    }

    public final void b(float f) {
        if (this.n != null) {
            for (int i = 0; i < this.d; i++) {
                o91 o91Var = (o91) this.n.get(i, null);
                if (o91Var != null) {
                    float f2 = o91Var.m;
                    o91Var.l = of4.A(o91Var.n, f2, f, f2);
                    float f3 = o91Var.j;
                    o91Var.i = of4.A(o91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                o91 o91Var = (o91) this.n.get(i3, null);
                if (o91Var != null) {
                    o91Var.m = o91Var.l;
                    int i4 = o91Var.h;
                    o91Var.n = (i4 < i || i4 > i2) ? 0.0f : 1.0f;
                    o91Var.j = o91Var.i;
                    if (i4 == i || i4 == i2) {
                        o91Var.k = 1.0f;
                    } else {
                        o91Var.k = 0.0f;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).H();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).J();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        q91 q91Var;
        Paint paint;
        float f;
        int i2;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        Paint paint2;
        float f5;
        float f6;
        float f7;
        float f8;
        int i5;
        int i6;
        float f9;
        Path path;
        Path path2;
        Path path3;
        int i7;
        n91 n91Var = this;
        Canvas canvas2 = canvas;
        q91 q91Var2 = n91Var.y;
        Paint paint3 = q91Var2.x;
        ssa ssaVar = q91Var2.q0;
        Paint paint4 = q91Var2.r;
        TextPaint textPaint = q91Var2.e;
        Paint paint5 = q91Var2.s;
        TextPaint textPaint2 = q91Var2.d;
        super.onDraw(canvas);
        int i8 = n91Var.e;
        float measuredWidth = n91Var.getMeasuredWidth() / 7.0f;
        float M = pm.M(52.0f);
        int M2 = pm.M(44.0f);
        int i9 = 0;
        while (true) {
            i = i8;
            if (i9 >= Math.ceil((n91Var.e + n91Var.d) / 7.0f)) {
                break;
            }
            float M3 = (M / 2.0f) + (i9 * M) + pm.M(44.0f);
            p91 p91Var = (p91) n91Var.x.get(i9);
            if (p91Var != null) {
                paint5.setColor(ave.v0(null, ave.Of, false));
                paint5.setAlpha((int) (p91Var.c * 40.8f));
                RectF rectF = pm.P;
                float f10 = M2 / 2.0f;
                i7 = M2;
                rectF.set(p91Var.a - f10, M3 - f10, p91Var.b + f10, M3 + f10);
                float M4 = pm.M(32.0f);
                canvas2.drawRoundRect(rectF, M4, M4, paint5);
            } else {
                i7 = M2;
            }
            i9++;
            i8 = i;
            M2 = i7;
        }
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i11 < n91Var.d) {
            float f11 = (i10 * measuredWidth) + (measuredWidth / 2.0f);
            float M5 = (M / 2.0f) + (i12 * M) + pm.M(44.0f);
            int i13 = i10;
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            SparseArray sparseArray = n91Var.n;
            int i14 = i12;
            o91 o91Var = sparseArray != null ? (o91) sparseArray.get(i11, null) : null;
            int i15 = n91Var.h;
            int i16 = i11 + 1;
            if (currentTimeMillis < (i16 * 86400) + i15 || ((i4 = q91Var2.g0) > 0 && i4 > ((i11 + 2) * 86400) + i15)) {
                q91Var = q91Var2;
                paint = paint5;
                f = M;
                i2 = 0;
                int alpha = textPaint2.getAlpha();
                textPaint2.setAlpha((int) (alpha * 0.3f));
                canvas2.drawText(Integer.toString(i16), f11, pm.M(5.0f) + M5, textPaint2);
                textPaint2.setAlpha(alpha);
            } else {
                if (o91Var == null) {
                    f2 = f11;
                    q91Var = q91Var2;
                    paint = paint5;
                    f = M;
                    f3 = M5;
                } else if (o91Var.g) {
                    if (n91Var.r.get(i11) != null) {
                        float f12 = 0.0f;
                        if (q91Var2.J && !o91Var.f) {
                            o91Var.d = 0.0f;
                            f12 = 0.0f;
                            o91Var.e = Math.max(0.0f, ((n91Var.getY() + M5) / q91Var2.b.getMeasuredHeight()) * 150.0f);
                        }
                        float f13 = o91Var.e;
                        if (f13 > f12) {
                            float f14 = f13 - 16.0f;
                            o91Var.e = f14;
                            if (f14 < f12) {
                                o91Var.e = f12;
                            } else {
                                n91Var.invalidate();
                            }
                        }
                        if (o91Var.e >= f12) {
                            float f15 = o91Var.d;
                            if (f15 != 1.0f) {
                                float f16 = f15 + 0.07272727f;
                                o91Var.d = f16;
                                if (f16 > 1.0f) {
                                    f7 = 1.0f;
                                    o91Var.d = 1.0f;
                                } else {
                                    f7 = 1.0f;
                                    n91Var.invalidate();
                                }
                                f8 = o91Var.d;
                                if (f8 != f7) {
                                    canvas2.save();
                                    float f17 = (0.2f * f8) + 0.8f;
                                    canvas2.scale(f17, f17, f11, M5);
                                }
                                int i17 = i11;
                                int M6 = (int) (pm.M(7.0f) * o91Var.l);
                                if (o91Var.i < 0.01f) {
                                    q91Var = q91Var2;
                                    paint5.setColor(ave.v0(null, ave.X5, false));
                                    paint5.setAlpha((int) (o91Var.i * 255.0f));
                                    canvas2.drawCircle(f11, M5, pm.M(44.0f) / 2.0f, paint5);
                                    paint4.setColor(ave.v0(null, ave.Of, false));
                                    RectF rectF2 = pm.P;
                                    rectF2.set(f11 - (pm.M(44.0f) / 2.0f), M5 - (pm.M(44.0f) / 2.0f), (pm.M(44.0f) / 2.0f) + f11, (pm.M(44.0f) / 2.0f) + M5);
                                    i6 = i17;
                                    i5 = M6;
                                    f9 = f8;
                                    f = M;
                                    f4 = f11;
                                    f5 = M5;
                                    paint2 = paint5;
                                    canvas2 = canvas;
                                    canvas2.drawArc(rectF2, -90.0f, o91Var.i * 360.0f, false, paint4);
                                } else {
                                    i5 = M6;
                                    q91Var = q91Var2;
                                    paint2 = paint5;
                                    f = M;
                                    i6 = i17;
                                    f5 = M5;
                                    f9 = f8;
                                    f4 = f11;
                                }
                                ((ImageReceiver) n91Var.r.get(i6)).setAlpha(o91Var.d);
                                ((ImageReceiver) n91Var.r.get(i6)).g0(f4 - ((pm.M(44.0f) - i5) / 2.0f), f5 - ((pm.M(44.0f) - i5) / 2.0f), pm.M(44.0f) - i5, pm.M(44.0f) - i5);
                                ((ImageReceiver) n91Var.r.get(i6)).g(canvas2);
                                if (n91Var.n.get(i6) != null && ((o91) n91Var.n.get(i6)).a != null && ((o91) n91Var.n.get(i6)).a.E2()) {
                                    float M7 = (pm.M(44.0f) - i5) / 2.0f;
                                    path = q91Var.p0;
                                    path.rewind();
                                    path2 = q91Var.p0;
                                    path2.addCircle(f4, f5, M7, Path.Direction.CW);
                                    canvas2.save();
                                    path3 = q91Var.p0;
                                    canvas2.clipPath(path3);
                                    ssaVar.h(en2.p(-1, (int) (82.875f * o91Var.d)));
                                    ssaVar.setBounds((int) (f4 - M7), (int) (f5 - M7), (int) (f4 + M7), (int) (M7 + f5));
                                    ssaVar.draw(canvas2);
                                    n91Var.invalidate();
                                    canvas2.restore();
                                }
                                paint3.setColor(en2.p(-16777216, (int) (o91Var.d * 80.0f)));
                                canvas2.drawCircle(f4, f5, (pm.M(44.0f) - i5) / 2.0f, paint3);
                                o91Var.f = true;
                                if (f8 != f7) {
                                    canvas2.restore();
                                }
                                f6 = f9;
                            }
                        }
                        f7 = 1.0f;
                        f8 = o91Var.d;
                        if (f8 != f7) {
                        }
                        int i172 = i11;
                        int M62 = (int) (pm.M(7.0f) * o91Var.l);
                        if (o91Var.i < 0.01f) {
                        }
                        ((ImageReceiver) n91Var.r.get(i6)).setAlpha(o91Var.d);
                        ((ImageReceiver) n91Var.r.get(i6)).g0(f4 - ((pm.M(44.0f) - i5) / 2.0f), f5 - ((pm.M(44.0f) - i5) / 2.0f), pm.M(44.0f) - i5, pm.M(44.0f) - i5);
                        ((ImageReceiver) n91Var.r.get(i6)).g(canvas2);
                        if (n91Var.n.get(i6) != null) {
                            float M72 = (pm.M(44.0f) - i5) / 2.0f;
                            path = q91Var.p0;
                            path.rewind();
                            path2 = q91Var.p0;
                            path2.addCircle(f4, f5, M72, Path.Direction.CW);
                            canvas2.save();
                            path3 = q91Var.p0;
                            canvas2.clipPath(path3);
                            ssaVar.h(en2.p(-1, (int) (82.875f * o91Var.d)));
                            ssaVar.setBounds((int) (f4 - M72), (int) (f5 - M72), (int) (f4 + M72), (int) (M72 + f5));
                            ssaVar.draw(canvas2);
                            n91Var.invalidate();
                            canvas2.restore();
                        }
                        paint3.setColor(en2.p(-16777216, (int) (o91Var.d * 80.0f)));
                        canvas2.drawCircle(f4, f5, (pm.M(44.0f) - i5) / 2.0f, paint3);
                        o91Var.f = true;
                        if (f8 != f7) {
                        }
                        f6 = f9;
                    } else {
                        f4 = f11;
                        q91Var = q91Var2;
                        paint2 = paint5;
                        f = M;
                        f5 = M5;
                        f6 = 1.0f;
                    }
                    if (f6 != 1.0f) {
                        int alpha2 = textPaint2.getAlpha();
                        textPaint2.setAlpha((int) ((1.0f - f6) * alpha2));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + pm.M(5.0f), textPaint2);
                        textPaint2.setAlpha(alpha2);
                        int alpha3 = textPaint2.getAlpha();
                        textPaint.setAlpha((int) (alpha3 * f6));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + pm.M(5.0f), textPaint);
                        textPaint.setAlpha(alpha3);
                    } else {
                        canvas2.drawText(Integer.toString(i16), f4, f5 + pm.M(5.0f), textPaint);
                    }
                    paint = paint2;
                    i2 = 0;
                } else {
                    f2 = f11;
                    q91Var = q91Var2;
                    Paint paint6 = paint5;
                    f = M;
                    f3 = M5;
                    if (o91Var.i >= 0.01f) {
                        paint = paint6;
                        paint.setColor(ave.v0(null, ave.X5, false));
                        paint.setAlpha((int) (o91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, pm.M(44.0f) / 2.0f, paint);
                        int i18 = ave.Of;
                        paint4.setColor(ave.v0(null, i18, false));
                        RectF rectF3 = pm.P;
                        rectF3.set(f2 - (pm.M(44.0f) / 2.0f), f3 - (pm.M(44.0f) / 2.0f), (pm.M(44.0f) / 2.0f) + f2, (pm.M(44.0f) / 2.0f) + f3);
                        canvas2.drawArc(rectF3, -90.0f, o91Var.i * 360.0f, false, paint4);
                        int M8 = (int) (pm.M(7.0f) * o91Var.i);
                        i2 = 0;
                        paint.setColor(ave.v0(null, i18, false));
                        paint.setAlpha((int) (o91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, (pm.M(44.0f) - M8) / 2.0f, paint);
                        float f18 = o91Var.i;
                        if (f18 != 1.0f) {
                            int alpha4 = textPaint2.getAlpha();
                            textPaint2.setAlpha((int) ((1.0f - f18) * alpha4));
                            canvas2.drawText(Integer.toString(i16), f2, pm.M(5.0f) + f3, textPaint2);
                            textPaint2.setAlpha(alpha4);
                            int alpha5 = textPaint2.getAlpha();
                            textPaint.setAlpha((int) (alpha5 * f18));
                            canvas2.drawText(Integer.toString(i16), f2, pm.M(5.0f) + f3, textPaint);
                            textPaint.setAlpha(alpha5);
                        } else {
                            canvas2.drawText(Integer.toString(i16), f2, f3 + pm.M(5.0f), textPaint);
                        }
                    } else {
                        paint = paint6;
                    }
                }
                i2 = 0;
                canvas2.drawText(Integer.toString(i16), f2, f3 + pm.M(5.0f), textPaint2);
            }
            i10 = i13 + 1;
            if (i10 >= 7) {
                i3 = i14 + 1;
                i10 = i2;
            } else {
                i3 = i14;
            }
            paint5 = paint;
            q91Var2 = q91Var;
            i11 = i16;
            M = f;
            i12 = i3;
            n91Var = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M((this.f * 52) + 44), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
