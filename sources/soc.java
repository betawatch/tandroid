// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class soc extends View {
    public roc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public mqb e;
    public boolean f;
    public fia h;
    public final tm n;
    public final /* synthetic */ uoc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public soc(uoc uocVar, Context context) {
        super(context);
        this.r = uocVar;
        this.c = new RectF();
        this.n = new tm(360L, this, j63.h);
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
        mqb mqbVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        uoc uocVar = this.r;
        TextPaint textPaint2 = uocVar.d;
        TextPaint textPaint3 = uocVar.e;
        Paint paint = uocVar.f;
        rtb rtbVar = uocVar.k0;
        TextPaint textPaint4 = uocVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new fia(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = uoc.t0;
        }
        int i16 = uocVar.N;
        int i17 = uocVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = uocVar.i0;
        }
        if (i14 == i) {
            int i18 = uocVar.R;
            f = 0.0f;
            i3 = uocVar.S;
            i4 = wtb.T9;
            i5 = wtb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = uocVar.S;
            i3 = uocVar.R;
            i4 = wtb.U9;
            i5 = wtb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (uocVar.F == 9) {
            textPaint4.setColor(wtb.v0(i2, rtbVar));
        } else if ((uocVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(lo2.f(uocVar.L, wtb.v0(i3, rtbVar), wtb.v0(i6, rtbVar)));
        } else {
            textPaint4.setColor(wtb.v0(i6, rtbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (uocVar.n) {
                float M = ol.M(20.0f);
                int i21 = uoc.t0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = uoc.t0;
                    i8 = ol.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    roc rocVar = this.a;
                    i9 = 2;
                    CharSequence m = sx3.m(rocVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    rocVar.b = m;
                    this.d = m;
                    mqb mqbVar2 = this.e;
                    if (mqbVar2 != null) {
                        om.release(mqbVar2.j, mqbVar2.k);
                    }
                    mqb mqbVar3 = new mqb(this.d, textPaint4.getTextSize() / ol.p, textPaint4.getTypeface());
                    mqbVar3.q(this);
                    this.e = mqbVar3;
                }
                mqbVar = this.e;
                if (mqbVar == null) {
                    mqbVar.p = ol.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    mqbVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (uocVar.n) {
                        textPaint2.setColor(wtb.v0(uocVar.U, rtbVar));
                        if (wtb.d1(i20) && wtb.d1(i19)) {
                            int v0 = wtb.v0(i20, rtbVar);
                            if ((uocVar.K || uocVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(lo2.f(uocVar.L, wtb.v0(i19, rtbVar), v0));
                            } else {
                                paint.setColor(v0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = ol.M(6.0f) + i11 + this.a.c;
                        int D = np8.D(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (uocVar.n) {
                                int i27 = uoc.t0;
                                paint.setAlpha(0);
                                float M3 = ol.M(20.0f) + D;
                                RectF rectF = this.c;
                                rectF.set(M2, D, M2 + i7, M3);
                                float f2 = ol.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (uocVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = uoc.t0;
                                        textPaint3.setAlpha(0);
                                        float M4 = ol.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = uoc.t0;
                                    }
                                }
                            } else {
                                int i30 = uoc.t0;
                            }
                        }
                        paint.setAlpha(ds7.d4);
                        float M32 = ol.M(20.0f) + D;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, D, M2 + i7, M32);
                        float f22 = ol.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = uoc.t0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = uoc.t0;
                }
                canvas.restore();
            }
            int i33 = uoc.t0;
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
        mqbVar = this.e;
        if (mqbVar == null) {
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
        roc rocVar = this.a;
        accessibilityNodeInfo.setSelected((rocVar == null || (i = this.r.H) == -1 || rocVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        roc rocVar = this.a;
        uoc uocVar = this.r;
        setMeasuredDimension(ol.M(uocVar.r << 1) + rocVar.a(uocVar.c) + uocVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
