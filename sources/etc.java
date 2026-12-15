// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class etc extends View {
    public dtc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public xub e;
    public boolean f;
    public dma h;
    public final gn n;
    public final /* synthetic */ gtc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public etc(gtc gtcVar, Context context) {
        super(context);
        this.r = gtcVar;
        this.c = new RectF();
        this.n = new gn(360L, this, f73.h);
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
        xub xubVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        gtc gtcVar = this.r;
        TextPaint textPaint2 = gtcVar.d;
        TextPaint textPaint3 = gtcVar.e;
        Paint paint = gtcVar.f;
        cyb cybVar = gtcVar.k0;
        TextPaint textPaint4 = gtcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new dma(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = gtc.u0;
        }
        int i16 = gtcVar.N;
        int i17 = gtcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = gtcVar.i0;
        }
        if (i14 == i) {
            int i18 = gtcVar.R;
            f = 0.0f;
            i3 = gtcVar.S;
            i4 = gyb.N9;
            i5 = gyb.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = gtcVar.S;
            i3 = gtcVar.R;
            i4 = gyb.O9;
            i5 = gyb.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (gtcVar.F == 9) {
            textPaint4.setColor(gyb.u0(i2, cybVar));
        } else if ((gtcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(hp2.f(gtcVar.L, gyb.u0(i3, cybVar), gyb.u0(i6, cybVar)));
        } else {
            textPaint4.setColor(gyb.u0(i6, cybVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (gtcVar.n) {
                float M = bm.M(20.0f);
                int i21 = gtc.u0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = gtc.u0;
                    i8 = bm.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    dtc dtcVar = this.a;
                    i9 = 2;
                    CharSequence m = ry3.m(dtcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    dtcVar.b = m;
                    this.d = m;
                    xub xubVar2 = this.e;
                    if (xubVar2 != null) {
                        bn.release(xubVar2.j, xubVar2.k);
                    }
                    xub xubVar3 = new xub(this.d, textPaint4.getTextSize() / bm.p, textPaint4.getTypeface());
                    xubVar3.q(this);
                    this.e = xubVar3;
                }
                xubVar = this.e;
                if (xubVar == null) {
                    xubVar.p = bm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    xubVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (gtcVar.n) {
                        textPaint2.setColor(gyb.u0(gtcVar.U, cybVar));
                        if (gyb.d1(i20) && gyb.d1(i19)) {
                            int u0 = gyb.u0(i20, cybVar);
                            if ((gtcVar.K || gtcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(hp2.f(gtcVar.L, gyb.u0(i19, cybVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = bm.M(6.0f) + i11 + this.a.c;
                        int E = ft8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (gtcVar.n) {
                                int i27 = gtc.u0;
                                paint.setAlpha(0);
                                float M3 = bm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = bm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (gtcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = gtc.u0;
                                        textPaint3.setAlpha(0);
                                        float M4 = bm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = gtc.u0;
                                    }
                                }
                            } else {
                                int i30 = gtc.u0;
                            }
                        }
                        paint.setAlpha(uv7.d4);
                        float M32 = bm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = bm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = gtc.u0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = gtc.u0;
                }
                canvas.restore();
            }
            int i33 = gtc.u0;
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
        xubVar = this.e;
        if (xubVar == null) {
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
        dtc dtcVar = this.a;
        accessibilityNodeInfo.setSelected((dtcVar == null || (i = this.r.H) == -1 || dtcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        dtc dtcVar = this.a;
        gtc gtcVar = this.r;
        setMeasuredDimension(bm.M(gtcVar.r << 1) + dtcVar.a(gtcVar.c) + gtcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
