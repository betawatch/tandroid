// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jqc extends View {
    public iqc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public asb e;
    public boolean f;
    public nja h;
    public final um n;
    public final /* synthetic */ lqc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqc(lqc lqcVar, Context context) {
        super(context);
        this.r = lqcVar;
        this.c = new RectF();
        this.n = new um(360L, this, j63.h);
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
        asb asbVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        lqc lqcVar = this.r;
        TextPaint textPaint2 = lqcVar.d;
        TextPaint textPaint3 = lqcVar.e;
        Paint paint = lqcVar.f;
        hvb hvbVar = lqcVar.k0;
        TextPaint textPaint4 = lqcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new nja(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = lqc.t0;
        }
        int i16 = lqcVar.N;
        int i17 = lqcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = lqcVar.i0;
        }
        if (i14 == i) {
            int i18 = lqcVar.R;
            f = 0.0f;
            i3 = lqcVar.S;
            i4 = lvb.T9;
            i5 = lvb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = lqcVar.S;
            i3 = lqcVar.R;
            i4 = lvb.U9;
            i5 = lvb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (lqcVar.F == 9) {
            textPaint4.setColor(lvb.v0(i2, hvbVar));
        } else if ((lqcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(mo2.f(lqcVar.L, lvb.v0(i3, hvbVar), lvb.v0(i6, hvbVar)));
        } else {
            textPaint4.setColor(lvb.v0(i6, hvbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (lqcVar.n) {
                float M = pl.M(20.0f);
                int i21 = lqc.t0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = lqc.t0;
                    i8 = pl.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    iqc iqcVar = this.a;
                    i9 = 2;
                    CharSequence m = ux3.m(iqcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    iqcVar.b = m;
                    this.d = m;
                    asb asbVar2 = this.e;
                    if (asbVar2 != null) {
                        pm.release(asbVar2.j, asbVar2.k);
                    }
                    asb asbVar3 = new asb(this.d, textPaint4.getTextSize() / pl.p, textPaint4.getTypeface());
                    asbVar3.q(this);
                    this.e = asbVar3;
                }
                asbVar = this.e;
                if (asbVar == null) {
                    asbVar.p = pl.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    asbVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (lqcVar.n) {
                        textPaint2.setColor(lvb.v0(lqcVar.U, hvbVar));
                        if (lvb.d1(i20) && lvb.d1(i19)) {
                            int v0 = lvb.v0(i20, hvbVar);
                            if ((lqcVar.K || lqcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(mo2.f(lqcVar.L, lvb.v0(i19, hvbVar), v0));
                            } else {
                                paint.setColor(v0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = pl.M(6.0f) + i11 + this.a.c;
                        int D = xq8.D(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (lqcVar.n) {
                                int i27 = lqc.t0;
                                paint.setAlpha(0);
                                float M3 = pl.M(20.0f) + D;
                                RectF rectF = this.c;
                                rectF.set(M2, D, M2 + i7, M3);
                                float f2 = pl.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (lqcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = lqc.t0;
                                        textPaint3.setAlpha(0);
                                        float M4 = pl.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = lqc.t0;
                                    }
                                }
                            } else {
                                int i30 = lqc.t0;
                            }
                        }
                        paint.setAlpha(rt7.d4);
                        float M32 = pl.M(20.0f) + D;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, D, M2 + i7, M32);
                        float f22 = pl.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = lqc.t0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = lqc.t0;
                }
                canvas.restore();
            }
            int i33 = lqc.t0;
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
        asbVar = this.e;
        if (asbVar == null) {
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
        iqc iqcVar = this.a;
        accessibilityNodeInfo.setSelected((iqcVar == null || (i = this.r.H) == -1 || iqcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        iqc iqcVar = this.a;
        lqc lqcVar = this.r;
        setMeasuredDimension(pl.M(lqcVar.r << 1) + iqcVar.a(lqcVar.c) + lqcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
