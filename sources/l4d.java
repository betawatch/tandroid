// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l4d extends View {
    public k4d a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public t3c e;
    public boolean f;
    public rua h;
    public final io n;
    public final /* synthetic */ n4d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4d(n4d n4dVar, Context context) {
        super(context);
        this.r = n4dVar;
        this.c = new RectF();
        this.n = new io(360L, this, k93.h);
    }

    @Override // android.view.View
    public int getId() {
        return this.a.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CharSequence charSequence;
        int i9;
        t3c t3cVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        n4d n4dVar = this.r;
        TextPaint textPaint2 = n4dVar.d;
        TextPaint textPaint3 = n4dVar.e;
        Paint paint = n4dVar.f;
        z6c z6cVar = n4dVar.n0;
        TextPaint textPaint4 = n4dVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new rua(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = n4d.x0;
        }
        int i16 = n4dVar.Q;
        int i17 = n4dVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = n4dVar.l0;
        }
        if (i14 == i) {
            int i18 = n4dVar.U;
            f = 0.0f;
            i3 = n4dVar.V;
            i4 = d7c.N9;
            i5 = d7c.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = n4dVar.V;
            i3 = n4dVar.U;
            i4 = d7c.O9;
            i5 = d7c.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (n4dVar.I == 9) {
            textPaint4.setColor(d7c.u0(i2, z6cVar));
        } else if ((n4dVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(mr2.f(n4dVar.O, d7c.u0(i3, z6cVar), d7c.u0(i6, z6cVar)));
        } else {
            textPaint4.setColor(d7c.u0(i6, z6cVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (n4dVar.n) {
                float M = cn.M(20.0f);
                int i21 = n4d.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = n4d.x0;
                    i8 = cn.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    k4d k4dVar = this.a;
                    i9 = 2;
                    CharSequence m = s24.m(k4dVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    k4dVar.b = m;
                    this.d = m;
                    t3c t3cVar2 = this.e;
                    if (t3cVar2 != null) {
                        co.release(t3cVar2.j, t3cVar2.k);
                    }
                    t3c t3cVar3 = new t3c(this.d, textPaint4.getTextSize() / cn.p, textPaint4.getTypeface());
                    t3cVar3.q(this);
                    this.e = t3cVar3;
                }
                t3cVar = this.e;
                if (t3cVar == null) {
                    t3cVar.p = cn.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    t3cVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
                    canvas2 = canvas;
                } else {
                    int i26 = i9;
                    textPaint = textPaint4;
                    i10 = i26;
                    i11 = measuredWidth;
                    i12 = i17;
                    canvas2 = canvas;
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    if (n4dVar.n) {
                        textPaint2.setColor(d7c.u0(n4dVar.a0, z6cVar));
                        if (d7c.e1(i20) && d7c.e1(i19)) {
                            int u0 = d7c.u0(i20, z6cVar);
                            if ((n4dVar.N || n4dVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(mr2.f(n4dVar.O, d7c.u0(i19, z6cVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = cn.M(6.0f) + i11 + this.a.c;
                        int E = k09.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (n4dVar.n) {
                                int i27 = n4d.x0;
                                paint.setAlpha(0);
                                float M3 = cn.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = cn.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (n4dVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = n4d.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = cn.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = n4d.x0;
                                    }
                                }
                            } else {
                                int i30 = n4d.x0;
                            }
                        }
                        paint.setAlpha(v28.d4);
                        float M32 = cn.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = cn.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = n4d.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = n4d.x0;
                }
                canvas.restore();
            }
            int i33 = n4d.x0;
        }
        i7 = 0;
        int i222 = this.a.c;
        if (i7 == 0) {
        }
        this.b = i222 + i8;
        int measuredWidth2 = (getMeasuredWidth() - this.b) / 2;
        charSequence = this.a.b;
        if (charSequence == null) {
        }
        i9 = 2;
        t3cVar = this.e;
        if (t3cVar == null) {
        }
        if (this.a.a != Integer.MAX_VALUE) {
        }
        if (this.a.a != Integer.MAX_VALUE) {
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        k4d k4dVar = this.a;
        accessibilityNodeInfo.setSelected((k4dVar == null || (i = this.r.K) == -1 || k4dVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        k4d k4dVar = this.a;
        n4d n4dVar = this.r;
        setMeasuredDimension(cn.M(n4dVar.r << 1) + k4dVar.a(n4dVar.c) + n4dVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
