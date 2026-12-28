// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qff extends View {
    public pff a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public qfe e;
    public boolean f;
    public zka h;
    public final sn n;
    public final /* synthetic */ sff r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qff(sff sffVar, Context context) {
        super(context);
        this.r = sffVar;
        this.c = new RectF();
        this.n = new sn(360L, this, h63.h);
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
        qfe qfeVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        sff sffVar = this.r;
        TextPaint textPaint2 = sffVar.d;
        TextPaint textPaint3 = sffVar.e;
        Paint paint = sffVar.f;
        wie wieVar = sffVar.n0;
        TextPaint textPaint4 = sffVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new zka(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = sff.x0;
        }
        int i16 = sffVar.Q;
        int i17 = sffVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = sffVar.l0;
        }
        if (i14 == i) {
            int i18 = sffVar.U;
            f = 0.0f;
            i3 = sffVar.V;
            i4 = aje.N9;
            i5 = aje.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = sffVar.V;
            i3 = sffVar.U;
            i4 = aje.O9;
            i5 = aje.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (sffVar.I == 9) {
            textPaint4.setColor(aje.u0(i2, wieVar));
        } else if ((sffVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(ro2.f(sffVar.O, aje.u0(i3, wieVar), aje.u0(i6, wieVar)));
        } else {
            textPaint4.setColor(aje.u0(i6, wieVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (sffVar.n) {
                float M = nm.M(20.0f);
                int i21 = sff.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = sff.x0;
                    i8 = nm.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    pff pffVar = this.a;
                    i9 = 2;
                    CharSequence m = nz3.m(pffVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    pffVar.b = m;
                    this.d = m;
                    qfe qfeVar2 = this.e;
                    if (qfeVar2 != null) {
                        nn.release(qfeVar2.j, qfeVar2.k);
                    }
                    qfe qfeVar3 = new qfe(this.d, textPaint4.getTextSize() / nm.p, textPaint4.getTypeface());
                    qfeVar3.q(this);
                    this.e = qfeVar3;
                }
                qfeVar = this.e;
                if (qfeVar == null) {
                    qfeVar.p = nm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    qfeVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (sffVar.n) {
                        textPaint2.setColor(aje.u0(sffVar.a0, wieVar));
                        if (aje.e1(i20) && aje.e1(i19)) {
                            int u0 = aje.u0(i20, wieVar);
                            if ((sffVar.N || sffVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(ro2.f(sffVar.O, aje.u0(i19, wieVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = nm.M(6.0f) + i11 + this.a.c;
                        int E = vs8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (sffVar.n) {
                                int i27 = sff.x0;
                                paint.setAlpha(0);
                                float M3 = nm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = nm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (sffVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = sff.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = nm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = sff.x0;
                                    }
                                }
                            } else {
                                int i30 = sff.x0;
                            }
                        }
                        paint.setAlpha(yv7.d4);
                        float M32 = nm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = nm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = sff.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = sff.x0;
                }
                canvas.restore();
            }
            int i33 = sff.x0;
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
        qfeVar = this.e;
        if (qfeVar == null) {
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
        pff pffVar = this.a;
        accessibilityNodeInfo.setSelected((pffVar == null || (i = this.r.K) == -1 || pffVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        pff pffVar = this.a;
        sff sffVar = this.r;
        setMeasuredDimension(nm.M(sffVar.r << 1) + pffVar.a(sffVar.c) + sffVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
