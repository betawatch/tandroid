// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qqc extends View {
    public pqc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public hsb e;
    public boolean f;
    public yja h;
    public final zm n;
    public final /* synthetic */ sqc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qqc(sqc sqcVar, Context context) {
        super(context);
        this.r = sqcVar;
        this.c = new RectF();
        this.n = new zm(360L, this, n63.h);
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
        hsb hsbVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        sqc sqcVar = this.r;
        TextPaint textPaint2 = sqcVar.d;
        TextPaint textPaint3 = sqcVar.e;
        Paint paint = sqcVar.f;
        nvb nvbVar = sqcVar.k0;
        TextPaint textPaint4 = sqcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new yja(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = sqc.t0;
        }
        int i16 = sqcVar.N;
        int i17 = sqcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = sqcVar.i0;
        }
        if (i14 == i) {
            int i18 = sqcVar.R;
            f = 0.0f;
            i3 = sqcVar.S;
            i4 = svb.T9;
            i5 = svb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = sqcVar.S;
            i3 = sqcVar.R;
            i4 = svb.U9;
            i5 = svb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (sqcVar.F == 9) {
            textPaint4.setColor(svb.w0(i2, nvbVar));
        } else if ((sqcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(qo2.f(sqcVar.L, svb.w0(i3, nvbVar), svb.w0(i6, nvbVar)));
        } else {
            textPaint4.setColor(svb.w0(i6, nvbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (sqcVar.n) {
                float M = ul.M(20.0f);
                int i21 = sqc.t0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = sqc.t0;
                    i8 = ul.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    pqc pqcVar = this.a;
                    i9 = 2;
                    CharSequence m = yx3.m(pqcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    pqcVar.b = m;
                    this.d = m;
                    hsb hsbVar2 = this.e;
                    if (hsbVar2 != null) {
                        um.release(hsbVar2.j, hsbVar2.k);
                    }
                    hsb hsbVar3 = new hsb(this.d, textPaint4.getTextSize() / ul.p, textPaint4.getTypeface());
                    hsbVar3.q(this);
                    this.e = hsbVar3;
                }
                hsbVar = this.e;
                if (hsbVar == null) {
                    hsbVar.p = ul.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    hsbVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (sqcVar.n) {
                        textPaint2.setColor(svb.w0(sqcVar.U, nvbVar));
                        if (svb.f1(i20) && svb.f1(i19)) {
                            int w0 = svb.w0(i20, nvbVar);
                            if ((sqcVar.K || sqcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(qo2.f(sqcVar.L, svb.w0(i19, nvbVar), w0));
                            } else {
                                paint.setColor(w0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = ul.M(6.0f) + i11 + this.a.c;
                        int E = er8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (sqcVar.n) {
                                int i27 = sqc.t0;
                                paint.setAlpha(0);
                                float M3 = ul.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = ul.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (sqcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = sqc.t0;
                                        textPaint3.setAlpha(0);
                                        float M4 = ul.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = sqc.t0;
                                    }
                                }
                            } else {
                                int i30 = sqc.t0;
                            }
                        }
                        paint.setAlpha(yt7.d4);
                        float M32 = ul.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = ul.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = sqc.t0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = sqc.t0;
                }
                canvas.restore();
            }
            int i33 = sqc.t0;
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
        hsbVar = this.e;
        if (hsbVar == null) {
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
        pqc pqcVar = this.a;
        accessibilityNodeInfo.setSelected((pqcVar == null || (i = this.r.H) == -1 || pqcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        pqc pqcVar = this.a;
        sqc sqcVar = this.r;
        setMeasuredDimension(ul.M(sqcVar.r << 1) + pqcVar.a(sqcVar.c) + sqcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
