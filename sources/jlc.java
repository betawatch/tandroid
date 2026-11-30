// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jlc extends View {
    public ilc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public enb e;
    public boolean f;
    public ffa h;
    public final lm n;
    public final /* synthetic */ llc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlc(llc llcVar, Context context) {
        super(context);
        this.r = llcVar;
        this.c = new RectF();
        this.n = new lm(360L, this, t43.h);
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
        enb enbVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        llc llcVar = this.r;
        TextPaint textPaint2 = llcVar.d;
        TextPaint textPaint3 = llcVar.e;
        Paint paint = llcVar.f;
        kqb kqbVar = llcVar.k0;
        TextPaint textPaint4 = llcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new ffa(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = llc.t0;
        }
        int i16 = llcVar.N;
        int i17 = llcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = llcVar.i0;
        }
        if (i14 == i) {
            int i18 = llcVar.R;
            f = 0.0f;
            i3 = llcVar.S;
            i4 = pqb.T9;
            i5 = pqb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = llcVar.S;
            i3 = llcVar.R;
            i4 = pqb.U9;
            i5 = pqb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (llcVar.F == 9) {
            textPaint4.setColor(pqb.v0(i2, kqbVar));
        } else if ((llcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(en2.f(llcVar.L, pqb.v0(i3, kqbVar), pqb.v0(i6, kqbVar)));
        } else {
            textPaint4.setColor(pqb.v0(i6, kqbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (llcVar.n) {
                float M = gl.M(20.0f);
                int i21 = llc.t0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = llc.t0;
                    i8 = gl.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    ilc ilcVar = this.a;
                    i9 = 2;
                    CharSequence m = yv3.m(ilcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    ilcVar.b = m;
                    this.d = m;
                    enb enbVar2 = this.e;
                    if (enbVar2 != null) {
                        gm.release(enbVar2.j, enbVar2.k);
                    }
                    enb enbVar3 = new enb(this.d, textPaint4.getTextSize() / gl.p, textPaint4.getTypeface());
                    enbVar3.q(this);
                    this.e = enbVar3;
                }
                enbVar = this.e;
                if (enbVar == null) {
                    enbVar.p = gl.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    enbVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (llcVar.n) {
                        textPaint2.setColor(pqb.v0(llcVar.U, kqbVar));
                        if (pqb.d1(i20) && pqb.d1(i19)) {
                            int v0 = pqb.v0(i20, kqbVar);
                            if ((llcVar.K || llcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(en2.f(llcVar.L, pqb.v0(i19, kqbVar), v0));
                            } else {
                                paint.setColor(v0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = gl.M(6.0f) + i11 + this.a.c;
                        int D = km8.D(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (llcVar.n) {
                                int i27 = llc.t0;
                                paint.setAlpha(0);
                                float M3 = gl.M(20.0f) + D;
                                RectF rectF = this.c;
                                rectF.set(M2, D, M2 + i7, M3);
                                float f2 = gl.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (llcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = llc.t0;
                                        textPaint3.setAlpha(0);
                                        float M4 = gl.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = llc.t0;
                                    }
                                }
                            } else {
                                int i30 = llc.t0;
                            }
                        }
                        paint.setAlpha(ep7.d4);
                        float M32 = gl.M(20.0f) + D;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, D, M2 + i7, M32);
                        float f22 = gl.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = llc.t0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = llc.t0;
                }
                canvas.restore();
            }
            int i33 = llc.t0;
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
        enbVar = this.e;
        if (enbVar == null) {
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
        ilc ilcVar = this.a;
        accessibilityNodeInfo.setSelected((ilcVar == null || (i = this.r.H) == -1 || ilcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ilc ilcVar = this.a;
        llc llcVar = this.r;
        setMeasuredDimension(gl.M(llcVar.r << 1) + ilcVar.a(llcVar.c) + llcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
