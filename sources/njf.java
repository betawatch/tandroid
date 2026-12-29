// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class njf extends View {
    public mjf a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public mie e;
    public boolean f;
    public uma h;
    public final sn n;
    public final /* synthetic */ pjf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public njf(pjf pjfVar, Context context) {
        super(context);
        this.r = pjfVar;
        this.c = new RectF();
        this.n = new sn(360L, this, i63.h);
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
        mie mieVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        pjf pjfVar = this.r;
        TextPaint textPaint2 = pjfVar.d;
        TextPaint textPaint3 = pjfVar.e;
        Paint paint = pjfVar.f;
        ule uleVar = pjfVar.n0;
        TextPaint textPaint4 = pjfVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new uma(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = pjf.x0;
        }
        int i16 = pjfVar.Q;
        int i17 = pjfVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = pjfVar.l0;
        }
        if (i14 == i) {
            int i18 = pjfVar.U;
            f = 0.0f;
            i3 = pjfVar.V;
            i4 = yle.N9;
            i5 = yle.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = pjfVar.V;
            i3 = pjfVar.U;
            i4 = yle.O9;
            i5 = yle.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (pjfVar.I == 9) {
            textPaint4.setColor(yle.u0(i2, uleVar));
        } else if ((pjfVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(so2.f(pjfVar.O, yle.u0(i3, uleVar), yle.u0(i6, uleVar)));
        } else {
            textPaint4.setColor(yle.u0(i6, uleVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (pjfVar.n) {
                float M = nm.M(20.0f);
                int i21 = pjf.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = pjf.x0;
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
                    mjf mjfVar = this.a;
                    i9 = 2;
                    CharSequence m = oz3.m(mjfVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    mjfVar.b = m;
                    this.d = m;
                    mie mieVar2 = this.e;
                    if (mieVar2 != null) {
                        nn.release(mieVar2.j, mieVar2.k);
                    }
                    mie mieVar3 = new mie(this.d, textPaint4.getTextSize() / nm.p, textPaint4.getTypeface());
                    mieVar3.q(this);
                    this.e = mieVar3;
                }
                mieVar = this.e;
                if (mieVar == null) {
                    mieVar.p = nm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    mieVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (pjfVar.n) {
                        textPaint2.setColor(yle.u0(pjfVar.a0, uleVar));
                        if (yle.e1(i20) && yle.e1(i19)) {
                            int u0 = yle.u0(i20, uleVar);
                            if ((pjfVar.N || pjfVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(so2.f(pjfVar.O, yle.u0(i19, uleVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = nm.M(6.0f) + i11 + this.a.c;
                        int E = nu8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (pjfVar.n) {
                                int i27 = pjf.x0;
                                paint.setAlpha(0);
                                float M3 = nm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = nm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (pjfVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = pjf.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = nm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = pjf.x0;
                                    }
                                }
                            } else {
                                int i30 = pjf.x0;
                            }
                        }
                        paint.setAlpha(ex7.d4);
                        float M32 = nm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = nm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = pjf.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = pjf.x0;
                }
                canvas.restore();
            }
            int i33 = pjf.x0;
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
        mieVar = this.e;
        if (mieVar == null) {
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
        mjf mjfVar = this.a;
        accessibilityNodeInfo.setSelected((mjfVar == null || (i = this.r.K) == -1 || mjfVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        mjf mjfVar = this.a;
        pjf pjfVar = this.r;
        setMeasuredDimension(nm.M(pjfVar.r << 1) + mjfVar.a(pjfVar.c) + pjfVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
