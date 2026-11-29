// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ulc extends View {
    public tlc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public qnb e;
    public boolean f;
    public lfa h;
    public final mn n;
    public final /* synthetic */ wlc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ulc(wlc wlcVar, Context context) {
        super(context);
        this.r = wlcVar;
        this.c = new RectF();
        this.n = new mn(360L, this, r53.h);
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
        qnb qnbVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        wlc wlcVar = this.r;
        TextPaint textPaint2 = wlcVar.d;
        TextPaint textPaint3 = wlcVar.e;
        Paint paint = wlcVar.f;
        wqb wqbVar = wlcVar.k0;
        TextPaint textPaint4 = wlcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new lfa(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = wlc.t0;
        }
        int i16 = wlcVar.N;
        int i17 = wlcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = wlcVar.i0;
        }
        if (i14 == i) {
            int i18 = wlcVar.R;
            f = 0.0f;
            i3 = wlcVar.S;
            i4 = brb.T9;
            i5 = brb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = wlcVar.S;
            i3 = wlcVar.R;
            i4 = brb.U9;
            i5 = brb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (wlcVar.F == 9) {
            textPaint4.setColor(brb.v0(i2, wqbVar));
        } else if ((wlcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(co2.f(wlcVar.L, brb.v0(i3, wqbVar), brb.v0(i6, wqbVar)));
        } else {
            textPaint4.setColor(brb.v0(i6, wqbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (wlcVar.n) {
                float L = hm.L(20.0f);
                int i21 = wlc.t0;
                i7 = (int) ((L * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = wlc.t0;
                    i8 = hm.L(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    tlc tlcVar = this.a;
                    i9 = 2;
                    CharSequence m = uw3.m(tlcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    tlcVar.b = m;
                    this.d = m;
                    qnb qnbVar2 = this.e;
                    if (qnbVar2 != null) {
                        hn.release(qnbVar2.j, qnbVar2.k);
                    }
                    qnb qnbVar3 = new qnb(this.d, textPaint4.getTextSize() / hm.p, textPaint4.getTypeface());
                    qnbVar3.q(this);
                    this.e = qnbVar3;
                }
                qnbVar = this.e;
                if (qnbVar == null) {
                    qnbVar.p = hm.L(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    qnbVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (wlcVar.n) {
                        textPaint2.setColor(brb.v0(wlcVar.U, wqbVar));
                        if (brb.d1(i20) && brb.d1(i19)) {
                            int v0 = brb.v0(i20, wqbVar);
                            if ((wlcVar.K || wlcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(co2.f(wlcVar.L, brb.v0(i19, wqbVar), v0));
                            } else {
                                paint.setColor(v0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int L2 = hm.L(6.0f) + i11 + this.a.c;
                        int D = um8.D(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (wlcVar.n) {
                                int i27 = wlc.t0;
                                paint.setAlpha(0);
                                float L3 = hm.L(20.0f) + D;
                                RectF rectF = this.c;
                                rectF.set(L2, D, L2 + i7, L3);
                                float f2 = hm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (wlcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = wlc.t0;
                                        textPaint3.setAlpha(0);
                                        float L4 = hm.L(3.0f);
                                        canvas2.drawLine(rectF.centerX() - L4, rectF.centerY() - L4, rectF.centerX() + L4, rectF.centerY() + L4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - L4, rectF.centerY() + L4, rectF.centerX() + L4, rectF.centerY() - L4, textPaint3);
                                    } else {
                                        int i29 = wlc.t0;
                                    }
                                }
                            } else {
                                int i30 = wlc.t0;
                            }
                        }
                        paint.setAlpha(op7.d4);
                        float L32 = hm.L(20.0f) + D;
                        RectF rectF2 = this.c;
                        rectF2.set(L2, D, L2 + i7, L32);
                        float f22 = hm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = wlc.t0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = wlc.t0;
                }
                canvas.restore();
            }
            int i33 = wlc.t0;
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
        qnbVar = this.e;
        if (qnbVar == null) {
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
        tlc tlcVar = this.a;
        accessibilityNodeInfo.setSelected((tlcVar == null || (i = this.r.H) == -1 || tlcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        tlc tlcVar = this.a;
        wlc wlcVar = this.r;
        setMeasuredDimension(hm.L(wlcVar.r << 1) + tlcVar.a(wlcVar.c) + wlcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
