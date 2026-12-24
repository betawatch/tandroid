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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lb1 extends FrameLayout {
    public static final /* synthetic */ int H = 0;
    public final p5b a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final lo4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final /* synthetic */ ob1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb1(ob1 ob1Var, Context context) {
        super(context);
        this.y = ob1Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        byte b = 2;
        byte b2 = 1;
        if (ob1Var.i0 == 0 && ob1Var.h0) {
            p5bVar.setOnLongClickListener(new av(this, b2));
            p5bVar.setOnClickListener(new h6(this, b));
        }
        int i = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i, false), 2, -1);
        j9c M = n9c.M(i);
        p5bVar.setBackground(d0);
        n9c.j(p5bVar, d0, null, M, null);
        p5bVar.setTextSize(15);
        p5bVar.setTypeface(cn.o());
        p5bVar.setGravity(17);
        n9c.W(p5bVar, l8c.A6, null);
        addView(p5bVar, mgf.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        lo4 lo4Var = new lo4(context, new jb1(this, context));
        this.s = lo4Var;
        ((GestureDetector) lo4Var.b).setIsLongpressEnabled(ob1Var.i0 == 0);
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
        nb1 nb1Var = (nb1) sparseArray2.get(i);
        float f6 = 0.0f;
        if (nb1Var != null) {
            float f7 = nb1Var.a;
            f2 = nb1Var.b;
            f3 = nb1Var.c;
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
        final nb1 nb1Var2 = new nb1();
        nb1Var2.a = f;
        nb1Var2.b = f2;
        sparseArray2.put(i, nb1Var2);
        if (!z2) {
            nb1Var2.a = f4;
            nb1Var2.b = f5;
            nb1Var2.c = f6;
            invalidate();
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(zz3.e);
        final float f10 = f4;
        final float f11 = f;
        final float f12 = f2;
        final float f13 = f6;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gb1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f14 = f10;
                float f15 = f11;
                float z3 = rl4.z(f14, f15, floatValue, f15);
                nb1 nb1Var3 = nb1Var2;
                nb1Var3.a = z3;
                float f16 = f5;
                float f17 = f12;
                nb1Var3.b = rl4.z(f16, f17, floatValue, f17);
                float f18 = f13;
                float f19 = f3;
                nb1Var3.c = rl4.z(f18, f19, floatValue, f19);
                lb1.this.invalidate();
            }
        });
        duration.addListener(new kb1(this, nb1Var2, f10, f5, f13, i, z));
        duration.start();
        sparseArray.put(i, duration);
    }

    public final void b(float f) {
        if (this.n != null) {
            for (int i = 0; i < this.d; i++) {
                mb1 mb1Var = (mb1) this.n.get(i, null);
                if (mb1Var != null) {
                    float f2 = mb1Var.m;
                    mb1Var.l = rl4.z(mb1Var.n, f2, f, f2);
                    float f3 = mb1Var.j;
                    mb1Var.i = rl4.z(mb1Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                mb1 mb1Var = (mb1) this.n.get(i3, null);
                if (mb1Var != null) {
                    mb1Var.m = mb1Var.l;
                    int i4 = mb1Var.h;
                    mb1Var.n = (i4 < i || i4 > i2) ? 0.0f : 1.0f;
                    mb1Var.j = mb1Var.i;
                    if (i4 == i || i4 == i2) {
                        mb1Var.k = 1.0f;
                    } else {
                        mb1Var.k = 0.0f;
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
        ob1 ob1Var;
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
        lb1 lb1Var = this;
        Canvas canvas2 = canvas;
        ob1 ob1Var2 = lb1Var.y;
        Paint paint3 = ob1Var2.x;
        y8b y8bVar = ob1Var2.q0;
        Paint paint4 = ob1Var2.r;
        TextPaint textPaint = ob1Var2.e;
        Paint paint5 = ob1Var2.s;
        TextPaint textPaint2 = ob1Var2.d;
        super.onDraw(canvas);
        int i8 = lb1Var.e;
        float measuredWidth = lb1Var.getMeasuredWidth() / 7.0f;
        float M = cn.M(52.0f);
        int M2 = cn.M(44.0f);
        int i9 = 0;
        while (true) {
            i = i8;
            if (i9 >= Math.ceil((lb1Var.e + lb1Var.d) / 7.0f)) {
                break;
            }
            float M3 = (M / 2.0f) + (i9 * M) + cn.M(44.0f);
            nb1 nb1Var = (nb1) lb1Var.x.get(i9);
            if (nb1Var != null) {
                paint5.setColor(l8c.v0(null, l8c.Of, false));
                paint5.setAlpha((int) (nb1Var.c * 40.8f));
                RectF rectF = cn.P;
                float f10 = M2 / 2.0f;
                i7 = M2;
                rectF.set(nb1Var.a - f10, M3 - f10, nb1Var.b + f10, M3 + f10);
                float M4 = cn.M(32.0f);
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
        while (i11 < lb1Var.d) {
            float f11 = (i10 * measuredWidth) + (measuredWidth / 2.0f);
            float M5 = (M / 2.0f) + (i12 * M) + cn.M(44.0f);
            int i13 = i10;
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            SparseArray sparseArray = lb1Var.n;
            int i14 = i12;
            mb1 mb1Var = sparseArray != null ? (mb1) sparseArray.get(i11, null) : null;
            int i15 = lb1Var.h;
            int i16 = i11 + 1;
            if (currentTimeMillis < (i16 * 86400) + i15 || ((i4 = ob1Var2.g0) > 0 && i4 > ((i11 + 2) * 86400) + i15)) {
                ob1Var = ob1Var2;
                paint = paint5;
                f = M;
                i2 = 0;
                int alpha = textPaint2.getAlpha();
                textPaint2.setAlpha((int) (alpha * 0.3f));
                canvas2.drawText(Integer.toString(i16), f11, cn.M(5.0f) + M5, textPaint2);
                textPaint2.setAlpha(alpha);
            } else {
                if (mb1Var == null) {
                    f2 = f11;
                    ob1Var = ob1Var2;
                    paint = paint5;
                    f = M;
                    f3 = M5;
                } else if (mb1Var.g) {
                    if (lb1Var.r.get(i11) != null) {
                        float f12 = 0.0f;
                        if (ob1Var2.J && !mb1Var.f) {
                            mb1Var.d = 0.0f;
                            f12 = 0.0f;
                            mb1Var.e = Math.max(0.0f, ((lb1Var.getY() + M5) / ob1Var2.b.getMeasuredHeight()) * 150.0f);
                        }
                        float f13 = mb1Var.e;
                        if (f13 > f12) {
                            float f14 = f13 - 16.0f;
                            mb1Var.e = f14;
                            if (f14 < f12) {
                                mb1Var.e = f12;
                            } else {
                                lb1Var.invalidate();
                            }
                        }
                        if (mb1Var.e >= f12) {
                            float f15 = mb1Var.d;
                            if (f15 != 1.0f) {
                                float f16 = f15 + 0.07272727f;
                                mb1Var.d = f16;
                                if (f16 > 1.0f) {
                                    f7 = 1.0f;
                                    mb1Var.d = 1.0f;
                                } else {
                                    f7 = 1.0f;
                                    lb1Var.invalidate();
                                }
                                f8 = mb1Var.d;
                                if (f8 != f7) {
                                    canvas2.save();
                                    float f17 = (0.2f * f8) + 0.8f;
                                    canvas2.scale(f17, f17, f11, M5);
                                }
                                int i17 = i11;
                                int M6 = (int) (cn.M(7.0f) * mb1Var.l);
                                if (mb1Var.i < 0.01f) {
                                    ob1Var = ob1Var2;
                                    paint5.setColor(l8c.v0(null, l8c.X5, false));
                                    paint5.setAlpha((int) (mb1Var.i * 255.0f));
                                    canvas2.drawCircle(f11, M5, cn.M(44.0f) / 2.0f, paint5);
                                    paint4.setColor(l8c.v0(null, l8c.Of, false));
                                    RectF rectF2 = cn.P;
                                    rectF2.set(f11 - (cn.M(44.0f) / 2.0f), M5 - (cn.M(44.0f) / 2.0f), (cn.M(44.0f) / 2.0f) + f11, (cn.M(44.0f) / 2.0f) + M5);
                                    i6 = i17;
                                    i5 = M6;
                                    f9 = f8;
                                    f = M;
                                    f4 = f11;
                                    f5 = M5;
                                    paint2 = paint5;
                                    canvas2 = canvas;
                                    canvas2.drawArc(rectF2, -90.0f, mb1Var.i * 360.0f, false, paint4);
                                } else {
                                    i5 = M6;
                                    ob1Var = ob1Var2;
                                    paint2 = paint5;
                                    f = M;
                                    i6 = i17;
                                    f5 = M5;
                                    f9 = f8;
                                    f4 = f11;
                                }
                                ((ImageReceiver) lb1Var.r.get(i6)).setAlpha(mb1Var.d);
                                ((ImageReceiver) lb1Var.r.get(i6)).h0(f4 - ((cn.M(44.0f) - i5) / 2.0f), f5 - ((cn.M(44.0f) - i5) / 2.0f), cn.M(44.0f) - i5, cn.M(44.0f) - i5);
                                ((ImageReceiver) lb1Var.r.get(i6)).g(canvas2);
                                if (lb1Var.n.get(i6) != null && ((mb1) lb1Var.n.get(i6)).a != null && ((mb1) lb1Var.n.get(i6)).a.C2()) {
                                    float M7 = (cn.M(44.0f) - i5) / 2.0f;
                                    path = ob1Var.p0;
                                    path.rewind();
                                    path2 = ob1Var.p0;
                                    path2.addCircle(f4, f5, M7, Path.Direction.CW);
                                    canvas2.save();
                                    path3 = ob1Var.p0;
                                    canvas2.clipPath(path3);
                                    y8bVar.h(or2.p(-1, (int) (82.875f * mb1Var.d)));
                                    y8bVar.setBounds((int) (f4 - M7), (int) (f5 - M7), (int) (f4 + M7), (int) (M7 + f5));
                                    y8bVar.draw(canvas2);
                                    lb1Var.invalidate();
                                    canvas2.restore();
                                }
                                paint3.setColor(or2.p(-16777216, (int) (mb1Var.d * 80.0f)));
                                canvas2.drawCircle(f4, f5, (cn.M(44.0f) - i5) / 2.0f, paint3);
                                mb1Var.f = true;
                                if (f8 != f7) {
                                    canvas2.restore();
                                }
                                f6 = f9;
                            }
                        }
                        f7 = 1.0f;
                        f8 = mb1Var.d;
                        if (f8 != f7) {
                        }
                        int i172 = i11;
                        int M62 = (int) (cn.M(7.0f) * mb1Var.l);
                        if (mb1Var.i < 0.01f) {
                        }
                        ((ImageReceiver) lb1Var.r.get(i6)).setAlpha(mb1Var.d);
                        ((ImageReceiver) lb1Var.r.get(i6)).h0(f4 - ((cn.M(44.0f) - i5) / 2.0f), f5 - ((cn.M(44.0f) - i5) / 2.0f), cn.M(44.0f) - i5, cn.M(44.0f) - i5);
                        ((ImageReceiver) lb1Var.r.get(i6)).g(canvas2);
                        if (lb1Var.n.get(i6) != null) {
                            float M72 = (cn.M(44.0f) - i5) / 2.0f;
                            path = ob1Var.p0;
                            path.rewind();
                            path2 = ob1Var.p0;
                            path2.addCircle(f4, f5, M72, Path.Direction.CW);
                            canvas2.save();
                            path3 = ob1Var.p0;
                            canvas2.clipPath(path3);
                            y8bVar.h(or2.p(-1, (int) (82.875f * mb1Var.d)));
                            y8bVar.setBounds((int) (f4 - M72), (int) (f5 - M72), (int) (f4 + M72), (int) (M72 + f5));
                            y8bVar.draw(canvas2);
                            lb1Var.invalidate();
                            canvas2.restore();
                        }
                        paint3.setColor(or2.p(-16777216, (int) (mb1Var.d * 80.0f)));
                        canvas2.drawCircle(f4, f5, (cn.M(44.0f) - i5) / 2.0f, paint3);
                        mb1Var.f = true;
                        if (f8 != f7) {
                        }
                        f6 = f9;
                    } else {
                        f4 = f11;
                        ob1Var = ob1Var2;
                        paint2 = paint5;
                        f = M;
                        f5 = M5;
                        f6 = 1.0f;
                    }
                    if (f6 != 1.0f) {
                        int alpha2 = textPaint2.getAlpha();
                        textPaint2.setAlpha((int) ((1.0f - f6) * alpha2));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + cn.M(5.0f), textPaint2);
                        textPaint2.setAlpha(alpha2);
                        int alpha3 = textPaint2.getAlpha();
                        textPaint.setAlpha((int) (alpha3 * f6));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + cn.M(5.0f), textPaint);
                        textPaint.setAlpha(alpha3);
                    } else {
                        canvas2.drawText(Integer.toString(i16), f4, f5 + cn.M(5.0f), textPaint);
                    }
                    paint = paint2;
                    i2 = 0;
                } else {
                    f2 = f11;
                    ob1Var = ob1Var2;
                    Paint paint6 = paint5;
                    f = M;
                    f3 = M5;
                    if (mb1Var.i >= 0.01f) {
                        paint = paint6;
                        paint.setColor(l8c.v0(null, l8c.X5, false));
                        paint.setAlpha((int) (mb1Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, cn.M(44.0f) / 2.0f, paint);
                        int i18 = l8c.Of;
                        paint4.setColor(l8c.v0(null, i18, false));
                        RectF rectF3 = cn.P;
                        rectF3.set(f2 - (cn.M(44.0f) / 2.0f), f3 - (cn.M(44.0f) / 2.0f), (cn.M(44.0f) / 2.0f) + f2, (cn.M(44.0f) / 2.0f) + f3);
                        canvas2.drawArc(rectF3, -90.0f, mb1Var.i * 360.0f, false, paint4);
                        int M8 = (int) (cn.M(7.0f) * mb1Var.i);
                        i2 = 0;
                        paint.setColor(l8c.v0(null, i18, false));
                        paint.setAlpha((int) (mb1Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, (cn.M(44.0f) - M8) / 2.0f, paint);
                        float f18 = mb1Var.i;
                        if (f18 != 1.0f) {
                            int alpha4 = textPaint2.getAlpha();
                            textPaint2.setAlpha((int) ((1.0f - f18) * alpha4));
                            canvas2.drawText(Integer.toString(i16), f2, cn.M(5.0f) + f3, textPaint2);
                            textPaint2.setAlpha(alpha4);
                            int alpha5 = textPaint2.getAlpha();
                            textPaint.setAlpha((int) (alpha5 * f18));
                            canvas2.drawText(Integer.toString(i16), f2, cn.M(5.0f) + f3, textPaint);
                            textPaint.setAlpha(alpha5);
                        } else {
                            canvas2.drawText(Integer.toString(i16), f2, f3 + cn.M(5.0f), textPaint);
                        }
                    } else {
                        paint = paint6;
                    }
                }
                i2 = 0;
                canvas2.drawText(Integer.toString(i16), f2, f3 + cn.M(5.0f), textPaint2);
            }
            i10 = i13 + 1;
            if (i10 >= 7) {
                i3 = i14 + 1;
                i10 = i2;
            } else {
                i3 = i14;
            }
            paint5 = paint;
            ob1Var2 = ob1Var;
            i11 = i16;
            M = f;
            i12 = i3;
            lb1Var = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M((this.f * 52) + 44), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
