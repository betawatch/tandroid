// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class prf extends View {
    public orf a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public tre e;
    public boolean f;
    public vba h;
    public final un n;
    public final /* synthetic */ rrf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public prf(rrf rrfVar, Context context) {
        super(context);
        this.r = rrfVar;
        this.c = new RectF();
        this.n = new un(360L, this, q33.h);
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
        tre treVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        rrf rrfVar = this.r;
        TextPaint textPaint2 = rrfVar.d;
        TextPaint textPaint3 = rrfVar.e;
        Paint paint = rrfVar.f;
        ave aveVar = rrfVar.n0;
        TextPaint textPaint4 = rrfVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new vba(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = rrf.x0;
        }
        int i16 = rrfVar.Q;
        int i17 = rrfVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = rrfVar.l0;
        }
        if (i14 == i) {
            int i18 = rrfVar.U;
            f = 0.0f;
            i3 = rrfVar.V;
            i4 = eve.N9;
            i5 = eve.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = rrfVar.V;
            i3 = rrfVar.U;
            i4 = eve.O9;
            i5 = eve.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (rrfVar.I == 9) {
            textPaint4.setColor(eve.u0(i2, aveVar));
        } else if ((rrfVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(im2.f(rrfVar.O, eve.u0(i3, aveVar), eve.u0(i6, aveVar)));
        } else {
            textPaint4.setColor(eve.u0(i6, aveVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (rrfVar.n) {
                float M = pm.M(20.0f);
                int i21 = rrf.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = rrf.x0;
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
                    orf orfVar = this.a;
                    i9 = 2;
                    CharSequence m = lw3.m(orfVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    orfVar.b = m;
                    this.d = m;
                    tre treVar2 = this.e;
                    if (treVar2 != null) {
                        pn.release(treVar2.j, treVar2.k);
                    }
                    tre treVar3 = new tre(this.d, textPaint4.getTextSize() / pm.p, textPaint4.getTypeface());
                    treVar3.q(this);
                    this.e = treVar3;
                }
                treVar = this.e;
                if (treVar == null) {
                    treVar.p = pm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    treVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (rrfVar.n) {
                        textPaint2.setColor(eve.u0(rrfVar.a0, aveVar));
                        if (eve.e1(i20) && eve.e1(i19)) {
                            int u0 = eve.u0(i20, aveVar);
                            if ((rrfVar.N || rrfVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(im2.f(rrfVar.O, eve.u0(i19, aveVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = pm.M(6.0f) + i11 + this.a.c;
                        int E = qm8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (rrfVar.n) {
                                int i27 = rrf.x0;
                                paint.setAlpha(0);
                                float M3 = pm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = pm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (rrfVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = rrf.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = pm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = rrf.x0;
                                    }
                                }
                            } else {
                                int i30 = rrf.x0;
                            }
                        }
                        paint.setAlpha(jq7.d4);
                        float M32 = pm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = pm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = rrf.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = rrf.x0;
                }
                canvas.restore();
            }
            int i33 = rrf.x0;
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
        treVar = this.e;
        if (treVar == null) {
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
        orf orfVar = this.a;
        accessibilityNodeInfo.setSelected((orfVar == null || (i = this.r.K) == -1 || orfVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        orf orfVar = this.a;
        rrf rrfVar = this.r;
        setMeasuredDimension(pm.M(rrfVar.r << 1) + orfVar.a(rrfVar.c) + rrfVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
