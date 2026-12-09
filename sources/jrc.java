// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jrc extends View {
    public irc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public dtb e;
    public boolean f;
    public tka h;
    public final gn n;
    public final /* synthetic */ lrc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrc(lrc lrcVar, Context context) {
        super(context);
        this.r = lrcVar;
        this.c = new RectF();
        this.n = new gn(360L, this, t63.h);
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
        dtb dtbVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        lrc lrcVar = this.r;
        TextPaint textPaint2 = lrcVar.d;
        TextPaint textPaint3 = lrcVar.e;
        Paint paint = lrcVar.f;
        iwb iwbVar = lrcVar.k0;
        TextPaint textPaint4 = lrcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new tka(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = lrc.t0;
        }
        int i16 = lrcVar.N;
        int i17 = lrcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = lrcVar.i0;
        }
        if (i14 == i) {
            int i18 = lrcVar.R;
            f = 0.0f;
            i3 = lrcVar.S;
            i4 = nwb.T9;
            i5 = nwb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = lrcVar.S;
            i3 = lrcVar.R;
            i4 = nwb.U9;
            i5 = nwb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (lrcVar.F == 9) {
            textPaint4.setColor(nwb.w0(i2, iwbVar));
        } else if ((lrcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(vo2.f(lrcVar.L, nwb.w0(i3, iwbVar), nwb.w0(i6, iwbVar)));
        } else {
            textPaint4.setColor(nwb.w0(i6, iwbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (lrcVar.n) {
                float M = bm.M(20.0f);
                int i21 = lrc.t0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = lrc.t0;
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
                    irc ircVar = this.a;
                    i9 = 2;
                    CharSequence m = dy3.m(ircVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    ircVar.b = m;
                    this.d = m;
                    dtb dtbVar2 = this.e;
                    if (dtbVar2 != null) {
                        bn.release(dtbVar2.j, dtbVar2.k);
                    }
                    dtb dtbVar3 = new dtb(this.d, textPaint4.getTextSize() / bm.p, textPaint4.getTypeface());
                    dtbVar3.q(this);
                    this.e = dtbVar3;
                }
                dtbVar = this.e;
                if (dtbVar == null) {
                    dtbVar.p = bm.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    dtbVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (lrcVar.n) {
                        textPaint2.setColor(nwb.w0(lrcVar.U, iwbVar));
                        if (nwb.f1(i20) && nwb.f1(i19)) {
                            int w0 = nwb.w0(i20, iwbVar);
                            if ((lrcVar.K || lrcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(vo2.f(lrcVar.L, nwb.w0(i19, iwbVar), w0));
                            } else {
                                paint.setColor(w0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = bm.M(6.0f) + i11 + this.a.c;
                        int E = js8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (lrcVar.n) {
                                int i27 = lrc.t0;
                                paint.setAlpha(0);
                                float M3 = bm.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = bm.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (lrcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = lrc.t0;
                                        textPaint3.setAlpha(0);
                                        float M4 = bm.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = lrc.t0;
                                    }
                                }
                            } else {
                                int i30 = lrc.t0;
                            }
                        }
                        paint.setAlpha(dv7.d4);
                        float M32 = bm.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = bm.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = lrc.t0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = lrc.t0;
                }
                canvas.restore();
            }
            int i33 = lrc.t0;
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
        dtbVar = this.e;
        if (dtbVar == null) {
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
        irc ircVar = this.a;
        accessibilityNodeInfo.setSelected((ircVar == null || (i = this.r.H) == -1 || ircVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        irc ircVar = this.a;
        lrc lrcVar = this.r;
        setMeasuredDimension(bm.M(lrcVar.r << 1) + ircVar.a(lrcVar.c) + lrcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
