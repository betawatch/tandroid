// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m3d extends View {
    public l3d a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public y2c e;
    public boolean f;
    public bua h;
    public final hn n;
    public final /* synthetic */ o3d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3d(o3d o3dVar, Context context) {
        super(context);
        this.r = o3dVar;
        this.c = new RectF();
        this.n = new hn(360L, this, i83.h);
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
        y2c y2cVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        o3d o3dVar = this.r;
        TextPaint textPaint2 = o3dVar.d;
        TextPaint textPaint3 = o3dVar.e;
        Paint paint = o3dVar.f;
        f6c f6cVar = o3dVar.n0;
        TextPaint textPaint4 = o3dVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new bua(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = o3d.x0;
        }
        int i16 = o3dVar.Q;
        int i17 = o3dVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = o3dVar.l0;
        }
        if (i14 == i) {
            int i18 = o3dVar.U;
            f = 0.0f;
            i3 = o3dVar.V;
            i4 = j6c.N9;
            i5 = j6c.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = o3dVar.V;
            i3 = o3dVar.U;
            i4 = j6c.O9;
            i5 = j6c.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (o3dVar.I == 9) {
            textPaint4.setColor(j6c.u0(i2, f6cVar));
        } else if ((o3dVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(lq2.f(o3dVar.O, j6c.u0(i3, f6cVar), j6c.u0(i6, f6cVar)));
        } else {
            textPaint4.setColor(j6c.u0(i6, f6cVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (o3dVar.n) {
                float M = cm.M(20.0f);
                int i21 = o3d.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = o3d.x0;
                    i8 = cm.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    l3d l3dVar = this.a;
                    i9 = 2;
                    CharSequence m = m14.m(l3dVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    l3dVar.b = m;
                    this.d = m;
                    y2c y2cVar2 = this.e;
                    if (y2cVar2 != null) {
                        cn.release(y2cVar2.j, y2cVar2.k);
                    }
                    y2c y2cVar3 = new y2c(this.d, textPaint4.getTextSize() / cm.p, textPaint4.getTypeface());
                    y2cVar3.q(this);
                    this.e = y2cVar3;
                }
                y2cVar = this.e;
                if (y2cVar == null) {
                    y2cVar.p = cm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    y2cVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (o3dVar.n) {
                        textPaint2.setColor(j6c.u0(o3dVar.a0, f6cVar));
                        if (j6c.d1(i20) && j6c.d1(i19)) {
                            int u0 = j6c.u0(i20, f6cVar);
                            if ((o3dVar.N || o3dVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(lq2.f(o3dVar.O, j6c.u0(i19, f6cVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = cm.M(6.0f) + i11 + this.a.c;
                        int E = wz8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (o3dVar.n) {
                                int i27 = o3d.x0;
                                paint.setAlpha(0);
                                float M3 = cm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = cm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (o3dVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = o3d.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = cm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = o3d.x0;
                                    }
                                }
                            } else {
                                int i30 = o3d.x0;
                            }
                        }
                        paint.setAlpha(v18.d4);
                        float M32 = cm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = cm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = o3d.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = o3d.x0;
                }
                canvas.restore();
            }
            int i33 = o3d.x0;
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
        y2cVar = this.e;
        if (y2cVar == null) {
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
        l3d l3dVar = this.a;
        accessibilityNodeInfo.setSelected((l3dVar == null || (i = this.r.K) == -1 || l3dVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        l3d l3dVar = this.a;
        o3d o3dVar = this.r;
        setMeasuredDimension(cm.M(o3dVar.r << 1) + l3dVar.a(o3dVar.c) + o3dVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
