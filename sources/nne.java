// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nne extends View {
    public mne a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public vmd e;
    public boolean f;
    public jua h;
    public final go n;
    public final /* synthetic */ pne r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nne(pne pneVar, Context context) {
        super(context);
        this.r = pneVar;
        this.c = new RectF();
        this.n = new go(360L, this, c93.h);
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
        vmd vmdVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        pne pneVar = this.r;
        TextPaint textPaint2 = pneVar.d;
        TextPaint textPaint3 = pneVar.e;
        Paint paint = pneVar.f;
        bqd bqdVar = pneVar.n0;
        TextPaint textPaint4 = pneVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new jua(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = pne.x0;
        }
        int i16 = pneVar.Q;
        int i17 = pneVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = pneVar.l0;
        }
        if (i14 == i) {
            int i18 = pneVar.U;
            f = 0.0f;
            i3 = pneVar.V;
            i4 = fqd.N9;
            i5 = fqd.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = pneVar.V;
            i3 = pneVar.U;
            i4 = fqd.O9;
            i5 = fqd.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (pneVar.I == 9) {
            textPaint4.setColor(fqd.u0(i2, bqdVar));
        } else if ((pneVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(fr2.f(pneVar.O, fqd.u0(i3, bqdVar), fqd.u0(i6, bqdVar)));
        } else {
            textPaint4.setColor(fqd.u0(i6, bqdVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (pneVar.n) {
                float M = an.M(20.0f);
                int i21 = pne.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = pne.x0;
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
                    mne mneVar = this.a;
                    i9 = 2;
                    CharSequence m = o24.m(mneVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    mneVar.b = m;
                    this.d = m;
                    vmd vmdVar2 = this.e;
                    if (vmdVar2 != null) {
                        ao.release(vmdVar2.j, vmdVar2.k);
                    }
                    vmd vmdVar3 = new vmd(this.d, textPaint4.getTextSize() / an.p, textPaint4.getTypeface());
                    vmdVar3.q(this);
                    this.e = vmdVar3;
                }
                vmdVar = this.e;
                if (vmdVar == null) {
                    vmdVar.p = an.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    vmdVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (pneVar.n) {
                        textPaint2.setColor(fqd.u0(pneVar.a0, bqdVar));
                        if (fqd.e1(i20) && fqd.e1(i19)) {
                            int u0 = fqd.u0(i20, bqdVar);
                            if ((pneVar.N || pneVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(fr2.f(pneVar.O, fqd.u0(i19, bqdVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = an.M(6.0f) + i11 + this.a.c;
                        int E = g09.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (pneVar.n) {
                                int i27 = pne.x0;
                                paint.setAlpha(0);
                                float M3 = an.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = an.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (pneVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = pne.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = an.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = pne.x0;
                                    }
                                }
                            } else {
                                int i30 = pne.x0;
                            }
                        }
                        paint.setAlpha(q28.d4);
                        float M32 = an.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = an.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = pne.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = pne.x0;
                }
                canvas.restore();
            }
            int i33 = pne.x0;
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
        vmdVar = this.e;
        if (vmdVar == null) {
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
        mne mneVar = this.a;
        accessibilityNodeInfo.setSelected((mneVar == null || (i = this.r.K) == -1 || mneVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        mne mneVar = this.a;
        pne pneVar = this.r;
        setMeasuredDimension(an.M(pneVar.r << 1) + mneVar.a(pneVar.c) + pneVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
