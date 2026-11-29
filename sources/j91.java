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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j91 extends FrameLayout {
    public static final /* synthetic */ int E = 0;
    public final yoa a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final dj4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final /* synthetic */ m91 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j91(m91 m91Var, Context context) {
        super(context);
        this.y = m91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        byte b = 2;
        byte b2 = 1;
        if (m91Var.f0 == 0 && m91Var.e0) {
            yoaVar.setOnLongClickListener(new zt(this, b2));
            yoaVar.setOnClickListener(new g6(this, b));
        }
        int i = brb.i6;
        hg0 f0 = brb.f0(brb.w0(null, i, false), 2, -1);
        wrb M = asb.M(i);
        yoaVar.setBackground(f0);
        asb.j(yoaVar, f0, null, M, null);
        yoaVar.setTextSize(15);
        yoaVar.setTypeface(hm.o());
        yoaVar.setGravity(17);
        asb.W(yoaVar, brb.G6, null);
        addView(yoaVar, dve.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        dj4 dj4Var = new dj4(context, new h91(this, context));
        this.s = dj4Var;
        ((GestureDetector) dj4Var.b).setIsLongpressEnabled(m91Var.f0 == 0);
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
        l91 l91Var = (l91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (l91Var != null) {
            float f7 = l91Var.a;
            f2 = l91Var.b;
            f3 = l91Var.c;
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
        final l91 l91Var2 = new l91();
        l91Var2.a = f;
        l91Var2.b = f2;
        sparseArray2.put(i, l91Var2);
        if (!z2) {
            l91Var2.a = f4;
            l91Var2.b = f5;
            l91Var2.c = f6;
            invalidate();
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(mu3.e);
        final float f10 = f4;
        final float f11 = f;
        final float f12 = f2;
        final float f13 = f6;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e91
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f14 = f10;
                float f15 = f11;
                float A = te4.A(f14, f15, floatValue, f15);
                l91 l91Var3 = l91Var2;
                l91Var3.a = A;
                float f16 = f5;
                float f17 = f12;
                l91Var3.b = te4.A(f16, f17, floatValue, f17);
                float f18 = f13;
                float f19 = f3;
                l91Var3.c = te4.A(f18, f19, floatValue, f19);
                j91.this.invalidate();
            }
        });
        duration.addListener(new i91(this, l91Var2, f10, f5, f13, i, z));
        duration.start();
        sparseArray.put(i, duration);
    }

    public final void b(float f) {
        if (this.n != null) {
            for (int i = 0; i < this.d; i++) {
                k91 k91Var = (k91) this.n.get(i, null);
                if (k91Var != null) {
                    float f2 = k91Var.m;
                    k91Var.l = te4.A(k91Var.n, f2, f, f2);
                    float f3 = k91Var.j;
                    k91Var.i = te4.A(k91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                k91 k91Var = (k91) this.n.get(i3, null);
                if (k91Var != null) {
                    k91Var.m = k91Var.l;
                    int i4 = k91Var.h;
                    k91Var.n = (i4 < i || i4 > i2) ? 0.0f : 1.0f;
                    k91Var.j = k91Var.i;
                    if (i4 == i || i4 == i2) {
                        k91Var.k = 1.0f;
                    } else {
                        k91Var.k = 0.0f;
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
        m91 m91Var;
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
        j91 j91Var = this;
        Canvas canvas2 = canvas;
        m91 m91Var2 = j91Var.y;
        Paint paint3 = m91Var2.x;
        isa isaVar = m91Var2.n0;
        Paint paint4 = m91Var2.r;
        TextPaint textPaint = m91Var2.e;
        Paint paint5 = m91Var2.s;
        TextPaint textPaint2 = m91Var2.d;
        super.onDraw(canvas);
        int i8 = j91Var.e;
        float measuredWidth = j91Var.getMeasuredWidth() / 7.0f;
        float L = hm.L(52.0f);
        int L2 = hm.L(44.0f);
        int i9 = 0;
        while (true) {
            i = i8;
            if (i9 >= Math.ceil((j91Var.e + j91Var.d) / 7.0f)) {
                break;
            }
            float L3 = (L / 2.0f) + (i9 * L) + hm.L(44.0f);
            l91 l91Var = (l91) j91Var.x.get(i9);
            if (l91Var != null) {
                paint5.setColor(brb.w0(null, brb.Uf, false));
                paint5.setAlpha((int) (l91Var.c * 40.8f));
                RectF rectF = hm.P;
                float f10 = L2 / 2.0f;
                i7 = L2;
                rectF.set(l91Var.a - f10, L3 - f10, l91Var.b + f10, L3 + f10);
                float L4 = hm.L(32.0f);
                canvas2.drawRoundRect(rectF, L4, L4, paint5);
            } else {
                i7 = L2;
            }
            i9++;
            i8 = i;
            L2 = i7;
        }
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i11 < j91Var.d) {
            float f11 = (i10 * measuredWidth) + (measuredWidth / 2.0f);
            float L5 = (L / 2.0f) + (i12 * L) + hm.L(44.0f);
            int i13 = i10;
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            SparseArray sparseArray = j91Var.n;
            int i14 = i12;
            k91 k91Var = sparseArray != null ? (k91) sparseArray.get(i11, null) : null;
            int i15 = j91Var.h;
            int i16 = i11 + 1;
            if (currentTimeMillis < (i16 * 86400) + i15 || ((i4 = m91Var2.d0) > 0 && i4 > ((i11 + 2) * 86400) + i15)) {
                m91Var = m91Var2;
                paint = paint5;
                f = L;
                i2 = 0;
                int alpha = textPaint2.getAlpha();
                textPaint2.setAlpha((int) (alpha * 0.3f));
                canvas2.drawText(Integer.toString(i16), f11, hm.L(5.0f) + L5, textPaint2);
                textPaint2.setAlpha(alpha);
            } else {
                if (k91Var == null) {
                    f2 = f11;
                    m91Var = m91Var2;
                    paint = paint5;
                    f = L;
                    f3 = L5;
                } else if (k91Var.g) {
                    if (j91Var.r.get(i11) != null) {
                        float f12 = 0.0f;
                        if (m91Var2.G && !k91Var.f) {
                            k91Var.d = 0.0f;
                            f12 = 0.0f;
                            k91Var.e = Math.max(0.0f, ((j91Var.getY() + L5) / m91Var2.b.getMeasuredHeight()) * 150.0f);
                        }
                        float f13 = k91Var.e;
                        if (f13 > f12) {
                            float f14 = f13 - 16.0f;
                            k91Var.e = f14;
                            if (f14 < f12) {
                                k91Var.e = f12;
                            } else {
                                j91Var.invalidate();
                            }
                        }
                        if (k91Var.e >= f12) {
                            float f15 = k91Var.d;
                            if (f15 != 1.0f) {
                                float f16 = f15 + 0.07272727f;
                                k91Var.d = f16;
                                if (f16 > 1.0f) {
                                    f7 = 1.0f;
                                    k91Var.d = 1.0f;
                                } else {
                                    f7 = 1.0f;
                                    j91Var.invalidate();
                                }
                                f8 = k91Var.d;
                                if (f8 != f7) {
                                    canvas2.save();
                                    float f17 = (0.2f * f8) + 0.8f;
                                    canvas2.scale(f17, f17, f11, L5);
                                }
                                int i17 = i11;
                                int L6 = (int) (hm.L(7.0f) * k91Var.l);
                                if (k91Var.i < 0.01f) {
                                    m91Var = m91Var2;
                                    paint5.setColor(brb.w0(null, brb.d6, false));
                                    paint5.setAlpha((int) (k91Var.i * 255.0f));
                                    canvas2.drawCircle(f11, L5, hm.L(44.0f) / 2.0f, paint5);
                                    paint4.setColor(brb.w0(null, brb.Uf, false));
                                    RectF rectF2 = hm.P;
                                    rectF2.set(f11 - (hm.L(44.0f) / 2.0f), L5 - (hm.L(44.0f) / 2.0f), (hm.L(44.0f) / 2.0f) + f11, (hm.L(44.0f) / 2.0f) + L5);
                                    i6 = i17;
                                    i5 = L6;
                                    f9 = f8;
                                    f = L;
                                    f4 = f11;
                                    f5 = L5;
                                    paint2 = paint5;
                                    canvas2 = canvas;
                                    canvas2.drawArc(rectF2, -90.0f, k91Var.i * 360.0f, false, paint4);
                                } else {
                                    i5 = L6;
                                    m91Var = m91Var2;
                                    paint2 = paint5;
                                    f = L;
                                    i6 = i17;
                                    f5 = L5;
                                    f9 = f8;
                                    f4 = f11;
                                }
                                ((ImageReceiver) j91Var.r.get(i6)).setAlpha(k91Var.d);
                                ((ImageReceiver) j91Var.r.get(i6)).i0(f4 - ((hm.L(44.0f) - i5) / 2.0f), f5 - ((hm.L(44.0f) - i5) / 2.0f), hm.L(44.0f) - i5, hm.L(44.0f) - i5);
                                ((ImageReceiver) j91Var.r.get(i6)).h(canvas2, null);
                                if (j91Var.n.get(i6) != null && ((k91) j91Var.n.get(i6)).a != null && ((k91) j91Var.n.get(i6)).a.t2()) {
                                    float L7 = (hm.L(44.0f) - i5) / 2.0f;
                                    path = m91Var.m0;
                                    path.rewind();
                                    path2 = m91Var.m0;
                                    path2.addCircle(f4, f5, L7, Path.Direction.CW);
                                    canvas2.save();
                                    path3 = m91Var.m0;
                                    canvas2.clipPath(path3);
                                    isaVar.h(co2.p(-1, (int) (82.875f * k91Var.d)));
                                    isaVar.setBounds((int) (f4 - L7), (int) (f5 - L7), (int) (f4 + L7), (int) (L7 + f5));
                                    isaVar.draw(canvas2);
                                    j91Var.invalidate();
                                    canvas2.restore();
                                }
                                paint3.setColor(co2.p(-16777216, (int) (k91Var.d * 80.0f)));
                                canvas2.drawCircle(f4, f5, (hm.L(44.0f) - i5) / 2.0f, paint3);
                                k91Var.f = true;
                                if (f8 != f7) {
                                    canvas2.restore();
                                }
                                f6 = f9;
                            }
                        }
                        f7 = 1.0f;
                        f8 = k91Var.d;
                        if (f8 != f7) {
                        }
                        int i172 = i11;
                        int L62 = (int) (hm.L(7.0f) * k91Var.l);
                        if (k91Var.i < 0.01f) {
                        }
                        ((ImageReceiver) j91Var.r.get(i6)).setAlpha(k91Var.d);
                        ((ImageReceiver) j91Var.r.get(i6)).i0(f4 - ((hm.L(44.0f) - i5) / 2.0f), f5 - ((hm.L(44.0f) - i5) / 2.0f), hm.L(44.0f) - i5, hm.L(44.0f) - i5);
                        ((ImageReceiver) j91Var.r.get(i6)).h(canvas2, null);
                        if (j91Var.n.get(i6) != null) {
                            float L72 = (hm.L(44.0f) - i5) / 2.0f;
                            path = m91Var.m0;
                            path.rewind();
                            path2 = m91Var.m0;
                            path2.addCircle(f4, f5, L72, Path.Direction.CW);
                            canvas2.save();
                            path3 = m91Var.m0;
                            canvas2.clipPath(path3);
                            isaVar.h(co2.p(-1, (int) (82.875f * k91Var.d)));
                            isaVar.setBounds((int) (f4 - L72), (int) (f5 - L72), (int) (f4 + L72), (int) (L72 + f5));
                            isaVar.draw(canvas2);
                            j91Var.invalidate();
                            canvas2.restore();
                        }
                        paint3.setColor(co2.p(-16777216, (int) (k91Var.d * 80.0f)));
                        canvas2.drawCircle(f4, f5, (hm.L(44.0f) - i5) / 2.0f, paint3);
                        k91Var.f = true;
                        if (f8 != f7) {
                        }
                        f6 = f9;
                    } else {
                        f4 = f11;
                        m91Var = m91Var2;
                        paint2 = paint5;
                        f = L;
                        f5 = L5;
                        f6 = 1.0f;
                    }
                    if (f6 != 1.0f) {
                        int alpha2 = textPaint2.getAlpha();
                        textPaint2.setAlpha((int) ((1.0f - f6) * alpha2));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + hm.L(5.0f), textPaint2);
                        textPaint2.setAlpha(alpha2);
                        int alpha3 = textPaint2.getAlpha();
                        textPaint.setAlpha((int) (alpha3 * f6));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + hm.L(5.0f), textPaint);
                        textPaint.setAlpha(alpha3);
                    } else {
                        canvas2.drawText(Integer.toString(i16), f4, f5 + hm.L(5.0f), textPaint);
                    }
                    paint = paint2;
                    i2 = 0;
                } else {
                    f2 = f11;
                    m91Var = m91Var2;
                    Paint paint6 = paint5;
                    f = L;
                    f3 = L5;
                    if (k91Var.i >= 0.01f) {
                        paint = paint6;
                        paint.setColor(brb.w0(null, brb.d6, false));
                        paint.setAlpha((int) (k91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, hm.L(44.0f) / 2.0f, paint);
                        int i18 = brb.Uf;
                        paint4.setColor(brb.w0(null, i18, false));
                        RectF rectF3 = hm.P;
                        rectF3.set(f2 - (hm.L(44.0f) / 2.0f), f3 - (hm.L(44.0f) / 2.0f), (hm.L(44.0f) / 2.0f) + f2, (hm.L(44.0f) / 2.0f) + f3);
                        canvas2.drawArc(rectF3, -90.0f, k91Var.i * 360.0f, false, paint4);
                        int L8 = (int) (hm.L(7.0f) * k91Var.i);
                        i2 = 0;
                        paint.setColor(brb.w0(null, i18, false));
                        paint.setAlpha((int) (k91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, (hm.L(44.0f) - L8) / 2.0f, paint);
                        float f18 = k91Var.i;
                        if (f18 != 1.0f) {
                            int alpha4 = textPaint2.getAlpha();
                            textPaint2.setAlpha((int) ((1.0f - f18) * alpha4));
                            canvas2.drawText(Integer.toString(i16), f2, hm.L(5.0f) + f3, textPaint2);
                            textPaint2.setAlpha(alpha4);
                            int alpha5 = textPaint2.getAlpha();
                            textPaint.setAlpha((int) (alpha5 * f18));
                            canvas2.drawText(Integer.toString(i16), f2, hm.L(5.0f) + f3, textPaint);
                            textPaint.setAlpha(alpha5);
                        } else {
                            canvas2.drawText(Integer.toString(i16), f2, f3 + hm.L(5.0f), textPaint);
                        }
                    } else {
                        paint = paint6;
                    }
                }
                i2 = 0;
                canvas2.drawText(Integer.toString(i16), f2, f3 + hm.L(5.0f), textPaint2);
            }
            i10 = i13 + 1;
            if (i10 >= 7) {
                i3 = i14 + 1;
                i10 = i2;
            } else {
                i3 = i14;
            }
            paint5 = paint;
            m91Var2 = m91Var;
            i11 = i16;
            L = f;
            i12 = i3;
            j91Var = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L((this.f * 52) + 44), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
