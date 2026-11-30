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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i81 extends FrameLayout {
    public static final /* synthetic */ int E = 0;
    public final xpa a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final bj4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final /* synthetic */ l81 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(l81 l81Var, Context context) {
        super(context);
        this.y = l81Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        byte b = 2;
        byte b2 = 1;
        if (l81Var.f0 == 0 && l81Var.e0) {
            xpaVar.setOnLongClickListener(new ys(this, b2));
            xpaVar.setOnClickListener(new g6(this, b));
        }
        int i = xrb.i6;
        hf0 f0 = xrb.f0(xrb.w0(null, i, false), 2, -1);
        rsb M = vsb.M(i);
        xpaVar.setBackground(f0);
        vsb.j(xpaVar, f0, null, M, null);
        xpaVar.setTextSize(15);
        xpaVar.setTypeface(hl.o());
        xpaVar.setGravity(17);
        vsb.W(xpaVar, xrb.G6, null);
        addView(xpaVar, rwe.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        bj4 bj4Var = new bj4(context, new g81(this, context));
        this.s = bj4Var;
        ((GestureDetector) bj4Var.b).setIsLongpressEnabled(l81Var.f0 == 0);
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
        k81 k81Var = (k81) sparseArray2.get(i);
        float f6 = 0.0f;
        if (k81Var != null) {
            float f7 = k81Var.a;
            f2 = k81Var.b;
            f3 = k81Var.c;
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
        final k81 k81Var2 = new k81();
        k81Var2.a = f;
        k81Var2.b = f2;
        sparseArray2.put(i, k81Var2);
        if (!z2) {
            k81Var2.a = f4;
            k81Var2.b = f5;
            k81Var2.c = f6;
            invalidate();
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(rt3.e);
        final float f10 = f4;
        final float f11 = f;
        final float f12 = f2;
        final float f13 = f6;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d81
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f14 = f10;
                float f15 = f11;
                float A = se4.A(f14, f15, floatValue, f15);
                k81 k81Var3 = k81Var2;
                k81Var3.a = A;
                float f16 = f5;
                float f17 = f12;
                k81Var3.b = se4.A(f16, f17, floatValue, f17);
                float f18 = f13;
                float f19 = f3;
                k81Var3.c = se4.A(f18, f19, floatValue, f19);
                i81.this.invalidate();
            }
        });
        duration.addListener(new h81(this, k81Var2, f10, f5, f13, i, z));
        duration.start();
        sparseArray.put(i, duration);
    }

    public final void b(float f) {
        if (this.n != null) {
            for (int i = 0; i < this.d; i++) {
                j81 j81Var = (j81) this.n.get(i, null);
                if (j81Var != null) {
                    float f2 = j81Var.m;
                    j81Var.l = se4.A(j81Var.n, f2, f, f2);
                    float f3 = j81Var.j;
                    j81Var.i = se4.A(j81Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                j81 j81Var = (j81) this.n.get(i3, null);
                if (j81Var != null) {
                    j81Var.m = j81Var.l;
                    int i4 = j81Var.h;
                    j81Var.n = (i4 < i || i4 > i2) ? 0.0f : 1.0f;
                    j81Var.j = j81Var.i;
                    if (i4 == i || i4 == i2) {
                        j81Var.k = 1.0f;
                    } else {
                        j81Var.k = 0.0f;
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
                ((ImageReceiver) this.r.valueAt(i)).I();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).K();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        l81 l81Var;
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
        i81 i81Var = this;
        Canvas canvas2 = canvas;
        l81 l81Var2 = i81Var.y;
        Paint paint3 = l81Var2.x;
        hta htaVar = l81Var2.n0;
        Paint paint4 = l81Var2.r;
        TextPaint textPaint = l81Var2.e;
        Paint paint5 = l81Var2.s;
        TextPaint textPaint2 = l81Var2.d;
        super.onDraw(canvas);
        int i8 = i81Var.e;
        float measuredWidth = i81Var.getMeasuredWidth() / 7.0f;
        float M = hl.M(52.0f);
        int M2 = hl.M(44.0f);
        int i9 = 0;
        while (true) {
            i = i8;
            if (i9 >= Math.ceil((i81Var.e + i81Var.d) / 7.0f)) {
                break;
            }
            float M3 = (M / 2.0f) + (i9 * M) + hl.M(44.0f);
            k81 k81Var = (k81) i81Var.x.get(i9);
            if (k81Var != null) {
                paint5.setColor(xrb.w0(null, xrb.Uf, false));
                paint5.setAlpha((int) (k81Var.c * 40.8f));
                RectF rectF = hl.P;
                float f10 = M2 / 2.0f;
                i7 = M2;
                rectF.set(k81Var.a - f10, M3 - f10, k81Var.b + f10, M3 + f10);
                float M4 = hl.M(32.0f);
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
        while (i11 < i81Var.d) {
            float f11 = (i10 * measuredWidth) + (measuredWidth / 2.0f);
            float M5 = (M / 2.0f) + (i12 * M) + hl.M(44.0f);
            int i13 = i10;
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            SparseArray sparseArray = i81Var.n;
            int i14 = i12;
            j81 j81Var = sparseArray != null ? (j81) sparseArray.get(i11, null) : null;
            int i15 = i81Var.h;
            int i16 = i11 + 1;
            if (currentTimeMillis < (i16 * 86400) + i15 || ((i4 = l81Var2.d0) > 0 && i4 > ((i11 + 2) * 86400) + i15)) {
                l81Var = l81Var2;
                paint = paint5;
                f = M;
                i2 = 0;
                int alpha = textPaint2.getAlpha();
                textPaint2.setAlpha((int) (alpha * 0.3f));
                canvas2.drawText(Integer.toString(i16), f11, hl.M(5.0f) + M5, textPaint2);
                textPaint2.setAlpha(alpha);
            } else {
                if (j81Var == null) {
                    f2 = f11;
                    l81Var = l81Var2;
                    paint = paint5;
                    f = M;
                    f3 = M5;
                } else if (j81Var.g) {
                    if (i81Var.r.get(i11) != null) {
                        float f12 = 0.0f;
                        if (l81Var2.G && !j81Var.f) {
                            j81Var.d = 0.0f;
                            f12 = 0.0f;
                            j81Var.e = Math.max(0.0f, ((i81Var.getY() + M5) / l81Var2.b.getMeasuredHeight()) * 150.0f);
                        }
                        float f13 = j81Var.e;
                        if (f13 > f12) {
                            float f14 = f13 - 16.0f;
                            j81Var.e = f14;
                            if (f14 < f12) {
                                j81Var.e = f12;
                            } else {
                                i81Var.invalidate();
                            }
                        }
                        if (j81Var.e >= f12) {
                            float f15 = j81Var.d;
                            if (f15 != 1.0f) {
                                float f16 = f15 + 0.07272727f;
                                j81Var.d = f16;
                                if (f16 > 1.0f) {
                                    f7 = 1.0f;
                                    j81Var.d = 1.0f;
                                } else {
                                    f7 = 1.0f;
                                    i81Var.invalidate();
                                }
                                f8 = j81Var.d;
                                if (f8 != f7) {
                                    canvas2.save();
                                    float f17 = (0.2f * f8) + 0.8f;
                                    canvas2.scale(f17, f17, f11, M5);
                                }
                                int i17 = i11;
                                int M6 = (int) (hl.M(7.0f) * j81Var.l);
                                if (j81Var.i < 0.01f) {
                                    l81Var = l81Var2;
                                    paint5.setColor(xrb.w0(null, xrb.d6, false));
                                    paint5.setAlpha((int) (j81Var.i * 255.0f));
                                    canvas2.drawCircle(f11, M5, hl.M(44.0f) / 2.0f, paint5);
                                    paint4.setColor(xrb.w0(null, xrb.Uf, false));
                                    RectF rectF2 = hl.P;
                                    rectF2.set(f11 - (hl.M(44.0f) / 2.0f), M5 - (hl.M(44.0f) / 2.0f), (hl.M(44.0f) / 2.0f) + f11, (hl.M(44.0f) / 2.0f) + M5);
                                    i6 = i17;
                                    i5 = M6;
                                    f9 = f8;
                                    f = M;
                                    f4 = f11;
                                    f5 = M5;
                                    paint2 = paint5;
                                    canvas2 = canvas;
                                    canvas2.drawArc(rectF2, -90.0f, j81Var.i * 360.0f, false, paint4);
                                } else {
                                    i5 = M6;
                                    l81Var = l81Var2;
                                    paint2 = paint5;
                                    f = M;
                                    i6 = i17;
                                    f5 = M5;
                                    f9 = f8;
                                    f4 = f11;
                                }
                                ((ImageReceiver) i81Var.r.get(i6)).setAlpha(j81Var.d);
                                ((ImageReceiver) i81Var.r.get(i6)).i0(f4 - ((hl.M(44.0f) - i5) / 2.0f), f5 - ((hl.M(44.0f) - i5) / 2.0f), hl.M(44.0f) - i5, hl.M(44.0f) - i5);
                                ((ImageReceiver) i81Var.r.get(i6)).h(canvas2, null);
                                if (i81Var.n.get(i6) != null && ((j81) i81Var.n.get(i6)).a != null && ((j81) i81Var.n.get(i6)).a.t2()) {
                                    float M7 = (hl.M(44.0f) - i5) / 2.0f;
                                    path = l81Var.m0;
                                    path.rewind();
                                    path2 = l81Var.m0;
                                    path2.addCircle(f4, f5, M7, Path.Direction.CW);
                                    canvas2.save();
                                    path3 = l81Var.m0;
                                    canvas2.clipPath(path3);
                                    htaVar.i(fn2.o(-1, (int) (82.875f * j81Var.d)));
                                    htaVar.setBounds((int) (f4 - M7), (int) (f5 - M7), (int) (f4 + M7), (int) (M7 + f5));
                                    htaVar.draw(canvas2);
                                    i81Var.invalidate();
                                    canvas2.restore();
                                }
                                paint3.setColor(fn2.o(-16777216, (int) (j81Var.d * 80.0f)));
                                canvas2.drawCircle(f4, f5, (hl.M(44.0f) - i5) / 2.0f, paint3);
                                j81Var.f = true;
                                if (f8 != f7) {
                                    canvas2.restore();
                                }
                                f6 = f9;
                            }
                        }
                        f7 = 1.0f;
                        f8 = j81Var.d;
                        if (f8 != f7) {
                        }
                        int i172 = i11;
                        int M62 = (int) (hl.M(7.0f) * j81Var.l);
                        if (j81Var.i < 0.01f) {
                        }
                        ((ImageReceiver) i81Var.r.get(i6)).setAlpha(j81Var.d);
                        ((ImageReceiver) i81Var.r.get(i6)).i0(f4 - ((hl.M(44.0f) - i5) / 2.0f), f5 - ((hl.M(44.0f) - i5) / 2.0f), hl.M(44.0f) - i5, hl.M(44.0f) - i5);
                        ((ImageReceiver) i81Var.r.get(i6)).h(canvas2, null);
                        if (i81Var.n.get(i6) != null) {
                            float M72 = (hl.M(44.0f) - i5) / 2.0f;
                            path = l81Var.m0;
                            path.rewind();
                            path2 = l81Var.m0;
                            path2.addCircle(f4, f5, M72, Path.Direction.CW);
                            canvas2.save();
                            path3 = l81Var.m0;
                            canvas2.clipPath(path3);
                            htaVar.i(fn2.o(-1, (int) (82.875f * j81Var.d)));
                            htaVar.setBounds((int) (f4 - M72), (int) (f5 - M72), (int) (f4 + M72), (int) (M72 + f5));
                            htaVar.draw(canvas2);
                            i81Var.invalidate();
                            canvas2.restore();
                        }
                        paint3.setColor(fn2.o(-16777216, (int) (j81Var.d * 80.0f)));
                        canvas2.drawCircle(f4, f5, (hl.M(44.0f) - i5) / 2.0f, paint3);
                        j81Var.f = true;
                        if (f8 != f7) {
                        }
                        f6 = f9;
                    } else {
                        f4 = f11;
                        l81Var = l81Var2;
                        paint2 = paint5;
                        f = M;
                        f5 = M5;
                        f6 = 1.0f;
                    }
                    if (f6 != 1.0f) {
                        int alpha2 = textPaint2.getAlpha();
                        textPaint2.setAlpha((int) ((1.0f - f6) * alpha2));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + hl.M(5.0f), textPaint2);
                        textPaint2.setAlpha(alpha2);
                        int alpha3 = textPaint2.getAlpha();
                        textPaint.setAlpha((int) (alpha3 * f6));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + hl.M(5.0f), textPaint);
                        textPaint.setAlpha(alpha3);
                    } else {
                        canvas2.drawText(Integer.toString(i16), f4, f5 + hl.M(5.0f), textPaint);
                    }
                    paint = paint2;
                    i2 = 0;
                } else {
                    f2 = f11;
                    l81Var = l81Var2;
                    Paint paint6 = paint5;
                    f = M;
                    f3 = M5;
                    if (j81Var.i >= 0.01f) {
                        paint = paint6;
                        paint.setColor(xrb.w0(null, xrb.d6, false));
                        paint.setAlpha((int) (j81Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, hl.M(44.0f) / 2.0f, paint);
                        int i18 = xrb.Uf;
                        paint4.setColor(xrb.w0(null, i18, false));
                        RectF rectF3 = hl.P;
                        rectF3.set(f2 - (hl.M(44.0f) / 2.0f), f3 - (hl.M(44.0f) / 2.0f), (hl.M(44.0f) / 2.0f) + f2, (hl.M(44.0f) / 2.0f) + f3);
                        canvas2.drawArc(rectF3, -90.0f, j81Var.i * 360.0f, false, paint4);
                        int M8 = (int) (hl.M(7.0f) * j81Var.i);
                        i2 = 0;
                        paint.setColor(xrb.w0(null, i18, false));
                        paint.setAlpha((int) (j81Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, (hl.M(44.0f) - M8) / 2.0f, paint);
                        float f18 = j81Var.i;
                        if (f18 != 1.0f) {
                            int alpha4 = textPaint2.getAlpha();
                            textPaint2.setAlpha((int) ((1.0f - f18) * alpha4));
                            canvas2.drawText(Integer.toString(i16), f2, hl.M(5.0f) + f3, textPaint2);
                            textPaint2.setAlpha(alpha4);
                            int alpha5 = textPaint2.getAlpha();
                            textPaint.setAlpha((int) (alpha5 * f18));
                            canvas2.drawText(Integer.toString(i16), f2, hl.M(5.0f) + f3, textPaint);
                            textPaint.setAlpha(alpha5);
                        } else {
                            canvas2.drawText(Integer.toString(i16), f2, f3 + hl.M(5.0f), textPaint);
                        }
                    } else {
                        paint = paint6;
                    }
                }
                i2 = 0;
                canvas2.drawText(Integer.toString(i16), f2, f3 + hl.M(5.0f), textPaint2);
            }
            i10 = i13 + 1;
            if (i10 >= 7) {
                i3 = i14 + 1;
                i10 = i2;
            } else {
                i3 = i14;
            }
            paint5 = paint;
            l81Var2 = l81Var;
            i11 = i16;
            M = f;
            i12 = i3;
            i81Var = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M((this.f * 52) + 44), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
