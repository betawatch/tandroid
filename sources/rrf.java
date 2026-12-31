// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rrf extends View {
    public qrf a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public ore e;
    public boolean f;
    public jga h;
    public final un n;
    public final /* synthetic */ trf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rrf(trf trfVar, Context context) {
        super(context);
        this.r = trfVar;
        this.c = new RectF();
        this.n = new un(360L, this, t43.h);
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
        ore oreVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        trf trfVar = this.r;
        TextPaint textPaint2 = trfVar.d;
        TextPaint textPaint3 = trfVar.e;
        Paint paint = trfVar.f;
        wue wueVar = trfVar.n0;
        TextPaint textPaint4 = trfVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new jga(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = trf.x0;
        }
        int i16 = trfVar.Q;
        int i17 = trfVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = trfVar.l0;
        }
        if (i14 == i) {
            int i18 = trfVar.U;
            f = 0.0f;
            i3 = trfVar.V;
            i4 = ave.N9;
            i5 = ave.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = trfVar.V;
            i3 = trfVar.U;
            i4 = ave.O9;
            i5 = ave.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (trfVar.I == 9) {
            textPaint4.setColor(ave.u0(i2, wueVar));
        } else if ((trfVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(en2.f(trfVar.O, ave.u0(i3, wueVar), ave.u0(i6, wueVar)));
        } else {
            textPaint4.setColor(ave.u0(i6, wueVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (trfVar.n) {
                float M = pm.M(20.0f);
                int i21 = trf.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = trf.x0;
                    i8 = pm.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    qrf qrfVar = this.a;
                    i9 = 2;
                    CharSequence m = wx3.m(qrfVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    qrfVar.b = m;
                    this.d = m;
                    ore oreVar2 = this.e;
                    if (oreVar2 != null) {
                        pn.release(oreVar2.j, oreVar2.k);
                    }
                    ore oreVar3 = new ore(this.d, textPaint4.getTextSize() / pm.p, textPaint4.getTypeface());
                    oreVar3.q(this);
                    this.e = oreVar3;
                }
                oreVar = this.e;
                if (oreVar == null) {
                    oreVar.p = pm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    oreVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (trfVar.n) {
                        textPaint2.setColor(ave.u0(trfVar.a0, wueVar));
                        if (ave.e1(i20) && ave.e1(i19)) {
                            int u0 = ave.u0(i20, wueVar);
                            if ((trfVar.N || trfVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(en2.f(trfVar.O, ave.u0(i19, wueVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = pm.M(6.0f) + i11 + this.a.c;
                        int E = qp8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (trfVar.n) {
                                int i27 = trf.x0;
                                paint.setAlpha(0);
                                float M3 = pm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = pm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (trfVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = trf.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = pm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = trf.x0;
                                    }
                                }
                            } else {
                                int i30 = trf.x0;
                            }
                        }
                        paint.setAlpha(ws7.d4);
                        float M32 = pm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = pm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = trf.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = trf.x0;
                }
                canvas.restore();
            }
            int i33 = trf.x0;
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
        oreVar = this.e;
        if (oreVar == null) {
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
        qrf qrfVar = this.a;
        accessibilityNodeInfo.setSelected((qrfVar == null || (i = this.r.K) == -1 || qrfVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        qrf qrfVar = this.a;
        trf trfVar = this.r;
        setMeasuredDimension(pm.M(trfVar.r << 1) + qrfVar.a(trfVar.c) + trfVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
