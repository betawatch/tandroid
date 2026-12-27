// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cpe extends View {
    public bpe a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public eod e;
    public boolean f;
    public jva h;
    public final go n;
    public final /* synthetic */ epe r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpe(epe epeVar, Context context) {
        super(context);
        this.r = epeVar;
        this.c = new RectF();
        this.n = new go(360L, this, d93.h);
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
        eod eodVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        epe epeVar = this.r;
        TextPaint textPaint2 = epeVar.d;
        TextPaint textPaint3 = epeVar.e;
        Paint paint = epeVar.f;
        krd krdVar = epeVar.n0;
        TextPaint textPaint4 = epeVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new jva(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = epe.x0;
        }
        int i16 = epeVar.Q;
        int i17 = epeVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = epeVar.l0;
        }
        if (i14 == i) {
            int i18 = epeVar.U;
            f = 0.0f;
            i3 = epeVar.V;
            i4 = ord.N9;
            i5 = ord.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = epeVar.V;
            i3 = epeVar.U;
            i4 = ord.O9;
            i5 = ord.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (epeVar.I == 9) {
            textPaint4.setColor(ord.u0(i2, krdVar));
        } else if ((epeVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(gr2.f(epeVar.O, ord.u0(i3, krdVar), ord.u0(i6, krdVar)));
        } else {
            textPaint4.setColor(ord.u0(i6, krdVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (epeVar.n) {
                float M = an.M(20.0f);
                int i21 = epe.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = epe.x0;
                    i8 = an.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    bpe bpeVar = this.a;
                    i9 = 2;
                    CharSequence m = p24.m(bpeVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    bpeVar.b = m;
                    this.d = m;
                    eod eodVar2 = this.e;
                    if (eodVar2 != null) {
                        ao.release(eodVar2.j, eodVar2.k);
                    }
                    eod eodVar3 = new eod(this.d, textPaint4.getTextSize() / an.p, textPaint4.getTypeface());
                    eodVar3.q(this);
                    this.e = eodVar3;
                }
                eodVar = this.e;
                if (eodVar == null) {
                    eodVar.p = an.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    eodVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (epeVar.n) {
                        textPaint2.setColor(ord.u0(epeVar.a0, krdVar));
                        if (ord.e1(i20) && ord.e1(i19)) {
                            int u0 = ord.u0(i20, krdVar);
                            if ((epeVar.N || epeVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(gr2.f(epeVar.O, ord.u0(i19, krdVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = an.M(6.0f) + i11 + this.a.c;
                        int E = g19.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (epeVar.n) {
                                int i27 = epe.x0;
                                paint.setAlpha(0);
                                float M3 = an.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = an.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (epeVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = epe.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = an.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = epe.x0;
                                    }
                                }
                            } else {
                                int i30 = epe.x0;
                            }
                        }
                        paint.setAlpha(e38.d4);
                        float M32 = an.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = an.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = epe.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = epe.x0;
                }
                canvas.restore();
            }
            int i33 = epe.x0;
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
        eodVar = this.e;
        if (eodVar == null) {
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
        bpe bpeVar = this.a;
        accessibilityNodeInfo.setSelected((bpeVar == null || (i = this.r.K) == -1 || bpeVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        bpe bpeVar = this.a;
        epe epeVar = this.r;
        setMeasuredDimension(an.M(epeVar.r << 1) + bpeVar.a(epeVar.c) + epeVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
