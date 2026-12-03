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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h91 extends FrameLayout {
    public static final /* synthetic */ int E = 0;
    public final ura a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final oz3 s;
    public final SparseArray w;
    public final SparseArray x;
    public final /* synthetic */ k91 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h91(k91 k91Var, Context context) {
        super(context);
        this.y = k91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        ura uraVar = new ura(context);
        this.a = uraVar;
        byte b = 2;
        byte b2 = 1;
        if (k91Var.f0 == 0 && k91Var.e0) {
            uraVar.setOnLongClickListener(new mt(this, b2));
            uraVar.setOnClickListener(new g6(this, b));
        }
        int i = wtb.i6;
        fg0 f0 = wtb.f0(wtb.w0(null, i, false), 2, -1);
        qub M = uub.M(i);
        uraVar.setBackground(f0);
        uub.j(uraVar, f0, null, M, null);
        uraVar.setTextSize(15);
        uraVar.setTypeface(pl.o());
        uraVar.setGravity(17);
        uub.W(uraVar, wtb.G6, null);
        addView(uraVar, sye.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        oz3 oz3Var = new oz3(context, new f91(this, context));
        this.s = oz3Var;
        ((GestureDetector) oz3Var.b).setIsLongpressEnabled(k91Var.f0 == 0);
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
        j91 j91Var = (j91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (j91Var != null) {
            float f7 = j91Var.a;
            f2 = j91Var.b;
            f3 = j91Var.c;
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
        final j91 j91Var2 = new j91();
        j91Var2.a = f;
        j91Var2.b = f2;
        sparseArray2.put(i, j91Var2);
        if (!z2) {
            j91Var2.a = f4;
            j91Var2.b = f5;
            j91Var2.c = f6;
            invalidate();
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(gv3.e);
        final float f10 = f4;
        final float f11 = f;
        final float f12 = f2;
        final float f13 = f6;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c91
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f14 = f10;
                float f15 = f11;
                float z3 = en4.z(f14, f15, floatValue, f15);
                j91 j91Var3 = j91Var2;
                j91Var3.a = z3;
                float f16 = f5;
                float f17 = f12;
                j91Var3.b = en4.z(f16, f17, floatValue, f17);
                float f18 = f13;
                float f19 = f3;
                j91Var3.c = en4.z(f18, f19, floatValue, f19);
                h91.this.invalidate();
            }
        });
        duration.addListener(new g91(this, j91Var2, f10, f5, f13, i, z));
        duration.start();
        sparseArray.put(i, duration);
    }

    public final void b(float f) {
        if (this.n != null) {
            for (int i = 0; i < this.d; i++) {
                i91 i91Var = (i91) this.n.get(i, null);
                if (i91Var != null) {
                    float f2 = i91Var.m;
                    i91Var.l = en4.z(i91Var.n, f2, f, f2);
                    float f3 = i91Var.j;
                    i91Var.i = en4.z(i91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                i91 i91Var = (i91) this.n.get(i3, null);
                if (i91Var != null) {
                    i91Var.m = i91Var.l;
                    int i4 = i91Var.h;
                    i91Var.n = (i4 < i || i4 > i2) ? 0.0f : 1.0f;
                    i91Var.j = i91Var.i;
                    if (i4 == i || i4 == i2) {
                        i91Var.k = 1.0f;
                    } else {
                        i91Var.k = 0.0f;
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
        k91 k91Var;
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
        h91 h91Var = this;
        Canvas canvas2 = canvas;
        k91 k91Var2 = h91Var.y;
        Paint paint3 = k91Var2.x;
        fva fvaVar = k91Var2.n0;
        Paint paint4 = k91Var2.r;
        TextPaint textPaint = k91Var2.e;
        Paint paint5 = k91Var2.s;
        TextPaint textPaint2 = k91Var2.d;
        super.onDraw(canvas);
        int i8 = h91Var.e;
        float measuredWidth = h91Var.getMeasuredWidth() / 7.0f;
        float M = pl.M(52.0f);
        int M2 = pl.M(44.0f);
        int i9 = 0;
        while (true) {
            i = i8;
            if (i9 >= Math.ceil((h91Var.e + h91Var.d) / 7.0f)) {
                break;
            }
            float M3 = (M / 2.0f) + (i9 * M) + pl.M(44.0f);
            j91 j91Var = (j91) h91Var.x.get(i9);
            if (j91Var != null) {
                paint5.setColor(wtb.w0(null, wtb.Uf, false));
                paint5.setAlpha((int) (j91Var.c * 40.8f));
                RectF rectF = pl.P;
                float f10 = M2 / 2.0f;
                i7 = M2;
                rectF.set(j91Var.a - f10, M3 - f10, j91Var.b + f10, M3 + f10);
                float M4 = pl.M(32.0f);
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
        while (i11 < h91Var.d) {
            float f11 = (i10 * measuredWidth) + (measuredWidth / 2.0f);
            float M5 = (M / 2.0f) + (i12 * M) + pl.M(44.0f);
            int i13 = i10;
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            SparseArray sparseArray = h91Var.n;
            int i14 = i12;
            i91 i91Var = sparseArray != null ? (i91) sparseArray.get(i11, null) : null;
            int i15 = h91Var.h;
            int i16 = i11 + 1;
            if (currentTimeMillis < (i16 * 86400) + i15 || ((i4 = k91Var2.d0) > 0 && i4 > ((i11 + 2) * 86400) + i15)) {
                k91Var = k91Var2;
                paint = paint5;
                f = M;
                i2 = 0;
                int alpha = textPaint2.getAlpha();
                textPaint2.setAlpha((int) (alpha * 0.3f));
                canvas2.drawText(Integer.toString(i16), f11, pl.M(5.0f) + M5, textPaint2);
                textPaint2.setAlpha(alpha);
            } else {
                if (i91Var == null) {
                    f2 = f11;
                    k91Var = k91Var2;
                    paint = paint5;
                    f = M;
                    f3 = M5;
                } else if (i91Var.g) {
                    if (h91Var.r.get(i11) != null) {
                        float f12 = 0.0f;
                        if (k91Var2.G && !i91Var.f) {
                            i91Var.d = 0.0f;
                            f12 = 0.0f;
                            i91Var.e = Math.max(0.0f, ((h91Var.getY() + M5) / k91Var2.b.getMeasuredHeight()) * 150.0f);
                        }
                        float f13 = i91Var.e;
                        if (f13 > f12) {
                            float f14 = f13 - 16.0f;
                            i91Var.e = f14;
                            if (f14 < f12) {
                                i91Var.e = f12;
                            } else {
                                h91Var.invalidate();
                            }
                        }
                        if (i91Var.e >= f12) {
                            float f15 = i91Var.d;
                            if (f15 != 1.0f) {
                                float f16 = f15 + 0.07272727f;
                                i91Var.d = f16;
                                if (f16 > 1.0f) {
                                    f7 = 1.0f;
                                    i91Var.d = 1.0f;
                                } else {
                                    f7 = 1.0f;
                                    h91Var.invalidate();
                                }
                                f8 = i91Var.d;
                                if (f8 != f7) {
                                    canvas2.save();
                                    float f17 = (0.2f * f8) + 0.8f;
                                    canvas2.scale(f17, f17, f11, M5);
                                }
                                int i17 = i11;
                                int M6 = (int) (pl.M(7.0f) * i91Var.l);
                                if (i91Var.i < 0.01f) {
                                    k91Var = k91Var2;
                                    paint5.setColor(wtb.w0(null, wtb.d6, false));
                                    paint5.setAlpha((int) (i91Var.i * 255.0f));
                                    canvas2.drawCircle(f11, M5, pl.M(44.0f) / 2.0f, paint5);
                                    paint4.setColor(wtb.w0(null, wtb.Uf, false));
                                    RectF rectF2 = pl.P;
                                    rectF2.set(f11 - (pl.M(44.0f) / 2.0f), M5 - (pl.M(44.0f) / 2.0f), (pl.M(44.0f) / 2.0f) + f11, (pl.M(44.0f) / 2.0f) + M5);
                                    i6 = i17;
                                    i5 = M6;
                                    f9 = f8;
                                    f = M;
                                    f4 = f11;
                                    f5 = M5;
                                    paint2 = paint5;
                                    canvas2 = canvas;
                                    canvas2.drawArc(rectF2, -90.0f, i91Var.i * 360.0f, false, paint4);
                                } else {
                                    i5 = M6;
                                    k91Var = k91Var2;
                                    paint2 = paint5;
                                    f = M;
                                    i6 = i17;
                                    f5 = M5;
                                    f9 = f8;
                                    f4 = f11;
                                }
                                ((ImageReceiver) h91Var.r.get(i6)).setAlpha(i91Var.d);
                                ((ImageReceiver) h91Var.r.get(i6)).i0(f4 - ((pl.M(44.0f) - i5) / 2.0f), f5 - ((pl.M(44.0f) - i5) / 2.0f), pl.M(44.0f) - i5, pl.M(44.0f) - i5);
                                ((ImageReceiver) h91Var.r.get(i6)).h(canvas2, null);
                                if (h91Var.n.get(i6) != null && ((i91) h91Var.n.get(i6)).a != null && ((i91) h91Var.n.get(i6)).a.u2()) {
                                    float M7 = (pl.M(44.0f) - i5) / 2.0f;
                                    path = k91Var.m0;
                                    path.rewind();
                                    path2 = k91Var.m0;
                                    path2.addCircle(f4, f5, M7, Path.Direction.CW);
                                    canvas2.save();
                                    path3 = k91Var.m0;
                                    canvas2.clipPath(path3);
                                    fvaVar.i(mo2.o(-1, (int) (82.875f * i91Var.d)));
                                    fvaVar.setBounds((int) (f4 - M7), (int) (f5 - M7), (int) (f4 + M7), (int) (M7 + f5));
                                    fvaVar.draw(canvas2);
                                    h91Var.invalidate();
                                    canvas2.restore();
                                }
                                paint3.setColor(mo2.o(-16777216, (int) (i91Var.d * 80.0f)));
                                canvas2.drawCircle(f4, f5, (pl.M(44.0f) - i5) / 2.0f, paint3);
                                i91Var.f = true;
                                if (f8 != f7) {
                                    canvas2.restore();
                                }
                                f6 = f9;
                            }
                        }
                        f7 = 1.0f;
                        f8 = i91Var.d;
                        if (f8 != f7) {
                        }
                        int i172 = i11;
                        int M62 = (int) (pl.M(7.0f) * i91Var.l);
                        if (i91Var.i < 0.01f) {
                        }
                        ((ImageReceiver) h91Var.r.get(i6)).setAlpha(i91Var.d);
                        ((ImageReceiver) h91Var.r.get(i6)).i0(f4 - ((pl.M(44.0f) - i5) / 2.0f), f5 - ((pl.M(44.0f) - i5) / 2.0f), pl.M(44.0f) - i5, pl.M(44.0f) - i5);
                        ((ImageReceiver) h91Var.r.get(i6)).h(canvas2, null);
                        if (h91Var.n.get(i6) != null) {
                            float M72 = (pl.M(44.0f) - i5) / 2.0f;
                            path = k91Var.m0;
                            path.rewind();
                            path2 = k91Var.m0;
                            path2.addCircle(f4, f5, M72, Path.Direction.CW);
                            canvas2.save();
                            path3 = k91Var.m0;
                            canvas2.clipPath(path3);
                            fvaVar.i(mo2.o(-1, (int) (82.875f * i91Var.d)));
                            fvaVar.setBounds((int) (f4 - M72), (int) (f5 - M72), (int) (f4 + M72), (int) (M72 + f5));
                            fvaVar.draw(canvas2);
                            h91Var.invalidate();
                            canvas2.restore();
                        }
                        paint3.setColor(mo2.o(-16777216, (int) (i91Var.d * 80.0f)));
                        canvas2.drawCircle(f4, f5, (pl.M(44.0f) - i5) / 2.0f, paint3);
                        i91Var.f = true;
                        if (f8 != f7) {
                        }
                        f6 = f9;
                    } else {
                        f4 = f11;
                        k91Var = k91Var2;
                        paint2 = paint5;
                        f = M;
                        f5 = M5;
                        f6 = 1.0f;
                    }
                    if (f6 != 1.0f) {
                        int alpha2 = textPaint2.getAlpha();
                        textPaint2.setAlpha((int) ((1.0f - f6) * alpha2));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + pl.M(5.0f), textPaint2);
                        textPaint2.setAlpha(alpha2);
                        int alpha3 = textPaint2.getAlpha();
                        textPaint.setAlpha((int) (alpha3 * f6));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + pl.M(5.0f), textPaint);
                        textPaint.setAlpha(alpha3);
                    } else {
                        canvas2.drawText(Integer.toString(i16), f4, f5 + pl.M(5.0f), textPaint);
                    }
                    paint = paint2;
                    i2 = 0;
                } else {
                    f2 = f11;
                    k91Var = k91Var2;
                    Paint paint6 = paint5;
                    f = M;
                    f3 = M5;
                    if (i91Var.i >= 0.01f) {
                        paint = paint6;
                        paint.setColor(wtb.w0(null, wtb.d6, false));
                        paint.setAlpha((int) (i91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, pl.M(44.0f) / 2.0f, paint);
                        int i18 = wtb.Uf;
                        paint4.setColor(wtb.w0(null, i18, false));
                        RectF rectF3 = pl.P;
                        rectF3.set(f2 - (pl.M(44.0f) / 2.0f), f3 - (pl.M(44.0f) / 2.0f), (pl.M(44.0f) / 2.0f) + f2, (pl.M(44.0f) / 2.0f) + f3);
                        canvas2.drawArc(rectF3, -90.0f, i91Var.i * 360.0f, false, paint4);
                        int M8 = (int) (pl.M(7.0f) * i91Var.i);
                        i2 = 0;
                        paint.setColor(wtb.w0(null, i18, false));
                        paint.setAlpha((int) (i91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, (pl.M(44.0f) - M8) / 2.0f, paint);
                        float f18 = i91Var.i;
                        if (f18 != 1.0f) {
                            int alpha4 = textPaint2.getAlpha();
                            textPaint2.setAlpha((int) ((1.0f - f18) * alpha4));
                            canvas2.drawText(Integer.toString(i16), f2, pl.M(5.0f) + f3, textPaint2);
                            textPaint2.setAlpha(alpha4);
                            int alpha5 = textPaint2.getAlpha();
                            textPaint.setAlpha((int) (alpha5 * f18));
                            canvas2.drawText(Integer.toString(i16), f2, pl.M(5.0f) + f3, textPaint);
                            textPaint.setAlpha(alpha5);
                        } else {
                            canvas2.drawText(Integer.toString(i16), f2, f3 + pl.M(5.0f), textPaint);
                        }
                    } else {
                        paint = paint6;
                    }
                }
                i2 = 0;
                canvas2.drawText(Integer.toString(i16), f2, f3 + pl.M(5.0f), textPaint2);
            }
            i10 = i13 + 1;
            if (i10 >= 7) {
                i3 = i14 + 1;
                i10 = i2;
            } else {
                i3 = i14;
            }
            paint5 = paint;
            k91Var2 = k91Var;
            i11 = i16;
            M = f;
            i12 = i3;
            h91Var = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M((this.f * 52) + 44), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
