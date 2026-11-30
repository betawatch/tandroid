// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rmc extends View {
    public qmc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public mob e;
    public boolean f;
    public lga h;
    public final mm n;
    public final /* synthetic */ tmc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rmc(tmc tmcVar, Context context) {
        super(context);
        this.r = tmcVar;
        this.c = new RectF();
        this.n = new mm(360L, this, v43.h);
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
        mob mobVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        tmc tmcVar = this.r;
        TextPaint textPaint2 = tmcVar.d;
        TextPaint textPaint3 = tmcVar.e;
        Paint paint = tmcVar.f;
        trb trbVar = tmcVar.k0;
        TextPaint textPaint4 = tmcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new lga(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = tmc.t0;
        }
        int i16 = tmcVar.N;
        int i17 = tmcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = tmcVar.i0;
        }
        if (i14 == i) {
            int i18 = tmcVar.R;
            f = 0.0f;
            i3 = tmcVar.S;
            i4 = xrb.T9;
            i5 = xrb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = tmcVar.S;
            i3 = tmcVar.R;
            i4 = xrb.U9;
            i5 = xrb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (tmcVar.F == 9) {
            textPaint4.setColor(xrb.v0(i2, trbVar));
        } else if ((tmcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(fn2.f(tmcVar.L, xrb.v0(i3, trbVar), xrb.v0(i6, trbVar)));
        } else {
            textPaint4.setColor(xrb.v0(i6, trbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (tmcVar.n) {
                float M = hl.M(20.0f);
                int i21 = tmc.t0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = tmc.t0;
                    i8 = hl.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    qmc qmcVar = this.a;
                    i9 = 2;
                    CharSequence m = bw3.m(qmcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    qmcVar.b = m;
                    this.d = m;
                    mob mobVar2 = this.e;
                    if (mobVar2 != null) {
                        hm.release(mobVar2.j, mobVar2.k);
                    }
                    mob mobVar3 = new mob(this.d, textPaint4.getTextSize() / hl.p, textPaint4.getTypeface());
                    mobVar3.q(this);
                    this.e = mobVar3;
                }
                mobVar = this.e;
                if (mobVar == null) {
                    mobVar.p = hl.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    mobVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (tmcVar.n) {
                        textPaint2.setColor(xrb.v0(tmcVar.U, trbVar));
                        if (xrb.d1(i20) && xrb.d1(i19)) {
                            int v0 = xrb.v0(i20, trbVar);
                            if ((tmcVar.K || tmcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(fn2.f(tmcVar.L, xrb.v0(i19, trbVar), v0));
                            } else {
                                paint.setColor(v0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = hl.M(6.0f) + i11 + this.a.c;
                        int D = tn8.D(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (tmcVar.n) {
                                int i27 = tmc.t0;
                                paint.setAlpha(0);
                                float M3 = hl.M(20.0f) + D;
                                RectF rectF = this.c;
                                rectF.set(M2, D, M2 + i7, M3);
                                float f2 = hl.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (tmcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = tmc.t0;
                                        textPaint3.setAlpha(0);
                                        float M4 = hl.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = tmc.t0;
                                    }
                                }
                            } else {
                                int i30 = tmc.t0;
                            }
                        }
                        paint.setAlpha(lq7.d4);
                        float M32 = hl.M(20.0f) + D;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, D, M2 + i7, M32);
                        float f22 = hl.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = tmc.t0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = tmc.t0;
                }
                canvas.restore();
            }
            int i33 = tmc.t0;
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
        mobVar = this.e;
        if (mobVar == null) {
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
        qmc qmcVar = this.a;
        accessibilityNodeInfo.setSelected((qmcVar == null || (i = this.r.H) == -1 || qmcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        qmc qmcVar = this.a;
        tmc tmcVar = this.r;
        setMeasuredDimension(hl.M(tmcVar.r << 1) + qmcVar.a(tmcVar.c) + tmcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
