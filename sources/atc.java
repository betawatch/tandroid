// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class atc extends View {
    public zsc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public tub e;
    public boolean f;
    public ama h;
    public final gn n;
    public final /* synthetic */ ctc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atc(ctc ctcVar, Context context) {
        super(context);
        this.r = ctcVar;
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
        tub tubVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        ctc ctcVar = this.r;
        TextPaint textPaint2 = ctcVar.d;
        TextPaint textPaint3 = ctcVar.e;
        Paint paint = ctcVar.f;
        yxb yxbVar = ctcVar.k0;
        TextPaint textPaint4 = ctcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new ama(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = ctc.u0;
        }
        int i16 = ctcVar.N;
        int i17 = ctcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = ctcVar.i0;
        }
        if (i14 == i) {
            int i18 = ctcVar.R;
            f = 0.0f;
            i3 = ctcVar.S;
            i4 = cyb.N9;
            i5 = cyb.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = ctcVar.S;
            i3 = ctcVar.R;
            i4 = cyb.O9;
            i5 = cyb.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (ctcVar.F == 9) {
            textPaint4.setColor(cyb.u0(i2, yxbVar));
        } else if ((ctcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(hp2.f(ctcVar.L, cyb.u0(i3, yxbVar), cyb.u0(i6, yxbVar)));
        } else {
            textPaint4.setColor(cyb.u0(i6, yxbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (ctcVar.n) {
                float M = bm.M(20.0f);
                int i21 = ctc.u0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = ctc.u0;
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
                    zsc zscVar = this.a;
                    i9 = 2;
                    CharSequence m = qy3.m(zscVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    zscVar.b = m;
                    this.d = m;
                    tub tubVar2 = this.e;
                    if (tubVar2 != null) {
                        bn.release(tubVar2.j, tubVar2.k);
                    }
                    tub tubVar3 = new tub(this.d, textPaint4.getTextSize() / bm.p, textPaint4.getTypeface());
                    tubVar3.q(this);
                    this.e = tubVar3;
                }
                tubVar = this.e;
                if (tubVar == null) {
                    tubVar.p = bm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    tubVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (ctcVar.n) {
                        textPaint2.setColor(cyb.u0(ctcVar.U, yxbVar));
                        if (cyb.d1(i20) && cyb.d1(i19)) {
                            int u0 = cyb.u0(i20, yxbVar);
                            if ((ctcVar.K || ctcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(hp2.f(ctcVar.L, cyb.u0(i19, yxbVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = bm.M(6.0f) + i11 + this.a.c;
                        int E = ct8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (ctcVar.n) {
                                int i27 = ctc.u0;
                                paint.setAlpha(0);
                                float M3 = bm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = bm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (ctcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = ctc.u0;
                                        textPaint3.setAlpha(0);
                                        float M4 = bm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = ctc.u0;
                                    }
                                }
                            } else {
                                int i30 = ctc.u0;
                            }
                        }
                        paint.setAlpha(rv7.d4);
                        float M32 = bm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = bm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = ctc.u0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = ctc.u0;
                }
                canvas.restore();
            }
            int i33 = ctc.u0;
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
        tubVar = this.e;
        if (tubVar == null) {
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
        zsc zscVar = this.a;
        accessibilityNodeInfo.setSelected((zscVar == null || (i = this.r.H) == -1 || zscVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        zsc zscVar = this.a;
        ctc ctcVar = this.r;
        setMeasuredDimension(bm.M(ctcVar.r << 1) + zscVar.a(ctcVar.c) + ctcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
