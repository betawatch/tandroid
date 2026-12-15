// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ctc extends View {
    public btc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public vub e;
    public boolean f;
    public bma h;
    public final gn n;
    public final /* synthetic */ etc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctc(etc etcVar, Context context) {
        super(context);
        this.r = etcVar;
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
        vub vubVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        etc etcVar = this.r;
        TextPaint textPaint2 = etcVar.d;
        TextPaint textPaint3 = etcVar.e;
        Paint paint = etcVar.f;
        ayb aybVar = etcVar.k0;
        TextPaint textPaint4 = etcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new bma(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = etc.u0;
        }
        int i16 = etcVar.N;
        int i17 = etcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = etcVar.i0;
        }
        if (i14 == i) {
            int i18 = etcVar.R;
            f = 0.0f;
            i3 = etcVar.S;
            i4 = eyb.N9;
            i5 = eyb.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = etcVar.S;
            i3 = etcVar.R;
            i4 = eyb.O9;
            i5 = eyb.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (etcVar.F == 9) {
            textPaint4.setColor(eyb.u0(i2, aybVar));
        } else if ((etcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(hp2.f(etcVar.L, eyb.u0(i3, aybVar), eyb.u0(i6, aybVar)));
        } else {
            textPaint4.setColor(eyb.u0(i6, aybVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (etcVar.n) {
                float M = bm.M(20.0f);
                int i21 = etc.u0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = etc.u0;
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
                    btc btcVar = this.a;
                    i9 = 2;
                    CharSequence m = ry3.m(btcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    btcVar.b = m;
                    this.d = m;
                    vub vubVar2 = this.e;
                    if (vubVar2 != null) {
                        bn.release(vubVar2.j, vubVar2.k);
                    }
                    vub vubVar3 = new vub(this.d, textPaint4.getTextSize() / bm.p, textPaint4.getTypeface());
                    vubVar3.q(this);
                    this.e = vubVar3;
                }
                vubVar = this.e;
                if (vubVar == null) {
                    vubVar.p = bm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    vubVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (etcVar.n) {
                        textPaint2.setColor(eyb.u0(etcVar.U, aybVar));
                        if (eyb.d1(i20) && eyb.d1(i19)) {
                            int u0 = eyb.u0(i20, aybVar);
                            if ((etcVar.K || etcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(hp2.f(etcVar.L, eyb.u0(i19, aybVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = bm.M(6.0f) + i11 + this.a.c;
                        int E = dt8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (etcVar.n) {
                                int i27 = etc.u0;
                                paint.setAlpha(0);
                                float M3 = bm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = bm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (etcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = etc.u0;
                                        textPaint3.setAlpha(0);
                                        float M4 = bm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = etc.u0;
                                    }
                                }
                            } else {
                                int i30 = etc.u0;
                            }
                        }
                        paint.setAlpha(sv7.d4);
                        float M32 = bm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = bm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = etc.u0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = etc.u0;
                }
                canvas.restore();
            }
            int i33 = etc.u0;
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
        vubVar = this.e;
        if (vubVar == null) {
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
        btc btcVar = this.a;
        accessibilityNodeInfo.setSelected((btcVar == null || (i = this.r.H) == -1 || btcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        btc btcVar = this.a;
        etc etcVar = this.r;
        setMeasuredDimension(bm.M(etcVar.r << 1) + btcVar.a(etcVar.c) + etcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
