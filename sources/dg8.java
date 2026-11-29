// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dg8 extends eta {
    public float[] J1;
    public float[] K1;
    public float L1;
    public boolean M1;
    public int N1;
    public RectF O1;
    public TextPaint P1;
    public float Q1;
    public float R1;
    public String[] S1;
    public fg8 T1;
    public float U1;
    public int V1;
    public int W1;
    public int X1;

    @Override // pg0
    public final void A(boolean z, boolean z2, boolean z3) {
        super.A(z, z2, z3);
        ol1 ol1Var = this.i0;
        if (ol1Var == null || ((dta) ol1Var).b == null) {
            return;
        }
        ul1 ul1Var = this.h0;
        N(ul1Var.k, ul1Var.l, z2);
    }

    @Override // pg0
    public final void C(int i, int i2) {
        ArrayList arrayList;
        RectF rectF = this.O1;
        if (this.i0 == null || this.M1) {
            return;
        }
        RectF rectF2 = this.I0;
        float degrees = (float) (Math.toDegrees(Math.atan2((rectF2.centerY() + hm.L(16.0f)) - i2, rectF2.centerX() - i)) - 90.0d);
        float f = 0.0f;
        if (degrees < 0.0f) {
            degrees = (float) (degrees + 360.0d);
        }
        float f2 = degrees / 360.0f;
        float f3 = 0.0f;
        int i3 = 0;
        while (true) {
            arrayList = this.d;
            if (i3 >= arrayList.size()) {
                i3 = -1;
                f3 = 0.0f;
                break;
            }
            if (((eg8) arrayList.get(i3)).n || ((eg8) arrayList.get(i3)).o != 0.0f) {
                if (f2 > f3) {
                    float f4 = this.K1[i3] + f3;
                    if (f2 < f4) {
                        f = f4;
                        break;
                    }
                }
                f3 += this.K1[i3];
            }
            i3++;
        }
        if (this.N1 != i3 && i3 >= 0) {
            this.N1 = i3;
            invalidate();
            this.T1.setVisibility(0);
            m66 m66Var = (m66) arrayList.get(i3);
            fg8 fg8Var = this.T1;
            String str = m66Var.a.d;
            int i4 = (int) this.J1[this.N1];
            int i5 = m66Var.m;
            fg8Var.N.setText(str);
            TextView textView = fg8Var.O;
            textView.setText(Integer.toString(i4));
            textView.setTextColor(i5);
            this.T1.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            double width = rectF.width() / 2.0f;
            int min = (int) Math.min(rectF.centerX() + (Math.cos(Math.toRadians((f * 360.0f) - 90.0f)) * width), rectF.centerX() + (Math.cos(Math.toRadians((f3 * 360.0f) - 90.0f)) * width));
            int i6 = min >= 0 ? min : 0;
            if (this.T1.getMeasuredWidth() + i6 > getMeasuredWidth() - hm.L(16.0f)) {
                i6 -= (this.T1.getMeasuredWidth() + i6) - (getMeasuredWidth() - hm.L(16.0f));
            }
            int min2 = ((int) Math.min(rectF.centerY(), (int) Math.min((Math.sin(Math.toRadians(r7)) * width) + rectF.centerY(), (Math.sin(Math.toRadians(r13)) * width) + rectF.centerY()))) - hm.L(50.0f);
            this.T1.setTranslationX(i6);
            this.T1.setTranslationY(min2);
            hm.W3(this);
        }
        x((this.H0 * this.h0.k) - pg0.l1);
    }

    @Override // pg0
    public final boolean D(ol1 ol1Var) {
        dta dtaVar = (dta) ol1Var;
        boolean D = super.D(dtaVar);
        if (dtaVar != null) {
            this.J1 = new float[dtaVar.d.size()];
            this.K1 = new float[dtaVar.d.size()];
            A(false, true, false);
        }
        return D;
    }

    @Override // pg0
    public final void J(ol1 ol1Var, long j) {
        int length = ol1Var.a.length;
        long j2 = j - (j % 86400000);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (j2 >= ol1Var.a[i2]) {
                i = i2;
            }
        }
        float length2 = ol1Var.b.length < 2 ? 0.5f : 1.0f / ol1Var.a.length;
        ul1 ul1Var = this.h0;
        if (i == 0) {
            ul1Var.k = 0.0f;
            ul1Var.l = length2;
            return;
        }
        if (i >= ol1Var.a.length - 1) {
            ul1Var.k = 1.0f - length2;
            ul1Var.l = 1.0f;
            return;
        }
        float f = i * length2;
        ul1Var.k = f;
        float f2 = f + length2;
        ul1Var.l = f2;
        if (f2 > 1.0f) {
            ul1Var.l = 1.0f;
        }
        A(true, true, false);
    }

    @Override // eta
    /* renamed from: L */
    public final fta h(nl1 nl1Var) {
        return new eg8(nl1Var);
    }

    public final void N(float f, float f2, boolean z) {
        if (this.J1 != null) {
            int length = ((dta) this.i0).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < length; i4++) {
                float f3 = ((dta) this.i0).b[i4];
                if (f3 >= f && i3 == -1) {
                    i3 = i4;
                }
                if (f3 <= f2) {
                    i2 = i4;
                }
            }
            if (i2 < i3) {
                i3 = i2;
            }
            if (!z && this.X1 == i2 && this.W1 == i3) {
                return;
            }
            this.X1 = i2;
            this.W1 = i3;
            this.M1 = true;
            this.L1 = 0.0f;
            for (int i5 = 0; i5 < size; i5++) {
                this.J1[i5] = 0.0f;
            }
            while (i3 <= i2) {
                for (int i6 = 0; i6 < size; i6++) {
                    float[] fArr = this.J1;
                    fArr[i6] = fArr[i6] + ((nl1) ((dta) this.i0).d.get(i6)).a[i3];
                    this.L1 += ((nl1) ((dta) this.i0).d.get(i6)).a[i3];
                    if (this.M1 && ((eg8) arrayList.get(i6)).n && ((nl1) ((dta) this.i0).d.get(i6)).a[i3] > 0) {
                        this.M1 = false;
                    }
                }
                i3++;
            }
            if (z) {
                while (i < size) {
                    if (this.L1 == 0.0f) {
                        ((eg8) arrayList.get(i)).r = 0.0f;
                    } else {
                        ((eg8) arrayList.get(i)).r = this.J1[i] / this.L1;
                    }
                    i++;
                }
                return;
            }
            while (i < size) {
                eg8 eg8Var = (eg8) arrayList.get(i);
                ValueAnimator valueAnimator = eg8Var.s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f4 = this.L1;
                ValueAnimator e = pg0.e(eg8Var.r, f4 == 0.0f ? 0.0f : this.J1[i] / f4, new ll(this, eg8Var, (byte) 19));
                eg8Var.s = e;
                e.start();
                i++;
            }
        }
    }

    @Override // pg0, tl1
    public final void a(float f, float f2, boolean z) {
        if (this.i0 == null) {
            return;
        }
        if (z) {
            N(f, f2, false);
        } else {
            H();
            invalidate();
        }
    }

    @Override // pg0
    public final n46 g() {
        fg8 fg8Var = new fg8(getContext(), null);
        LinearLayout linearLayout = new LinearLayout(fg8Var.getContext());
        linearLayout.setPadding(hm.L(4.0f), hm.L(2.0f), hm.L(4.0f), hm.L(2.0f));
        TextView textView = new TextView(fg8Var.getContext());
        fg8Var.N = textView;
        linearLayout.addView(textView);
        textView.getLayoutParams().width = hm.L(96.0f);
        TextView textView2 = new TextView(fg8Var.getContext());
        fg8Var.O = textView2;
        linearLayout.addView(textView2);
        fg8Var.addView(linearLayout);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        fg8Var.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        fg8Var.f.setVisibility(8);
        fg8Var.G = false;
        this.T1 = fg8Var;
        return fg8Var;
    }

    @Override // eta, pg0
    public final m66 h(nl1 nl1Var) {
        return new eg8(nl1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01db  */
    @Override // eta, pg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas) {
        int i;
        aa4 aa4Var;
        float f;
        float f2;
        RectF rectF;
        float f3;
        float f4;
        TextPaint textPaint;
        float f5;
        TextPaint textPaint2;
        float f6;
        int i2;
        float f7;
        byte b;
        int i3;
        float f8;
        TextPaint textPaint3 = this.P1;
        RectF rectF2 = this.O1;
        if (this.i0 != null) {
            if (canvas != null) {
                canvas.save();
            }
            byte b2 = 1;
            if (this.z0 == 1) {
                float f9 = this.A0.f;
                i = (int) (f9 * f9 * 255.0f);
            } else {
                i = op7.d4;
            }
            boolean z = this.M1;
            float f10 = this.U1;
            float f11 = 0.0f;
            if (z) {
                if (f10 != 0.0f) {
                    float f12 = f10 - 0.12f;
                    this.U1 = f12;
                    if (f12 < 0.0f) {
                        this.U1 = 0.0f;
                    }
                    invalidate();
                }
            } else if (f10 != 1.0f) {
                float f13 = f10 + 0.12f;
                this.U1 = f13;
                if (f13 > 1.0f) {
                    this.U1 = 1.0f;
                }
                invalidate();
            }
            float f14 = this.U1;
            int i4 = (int) (i * f14);
            float f15 = (f14 * 0.6f) + 0.4f;
            RectF rectF3 = this.I0;
            if (canvas != null) {
                canvas.scale(f15, f15, rectF3.centerX(), rectF3.centerY());
            }
            float height = (int) ((rectF3.width() > rectF3.height() ? rectF3.height() : rectF3.width()) * 0.45f);
            rectF2.set(rectF3.centerX() - height, (rectF3.centerY() + hm.L(16.0f)) - height, rectF3.centerX() + height, rectF3.centerY() + hm.L(16.0f) + height);
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            float f16 = 0.0f;
            for (int i5 = 0; i5 < size; i5++) {
                f16 = (((eg8) arrayList.get(i5)).r * ((eg8) arrayList.get(i5)).o) + f16;
            }
            if (f16 == 0.0f) {
                if (canvas != null) {
                    canvas.restore();
                    return;
                }
                return;
            }
            float f17 = -90.0f;
            int i6 = 0;
            while (true) {
                aa4Var = pg0.D1;
                f = 2.0f;
                f2 = f11;
                if (i6 >= size) {
                    break;
                }
                if (((eg8) arrayList.get(i6)).o > f2 || ((eg8) arrayList.get(i6)).n) {
                    ((eg8) arrayList.get(i6)).c.setAlpha(i4);
                    float f18 = (((eg8) arrayList.get(i6)).r / f16) * ((eg8) arrayList.get(i6)).o;
                    this.K1[i6] = f18;
                    if (f18 != f2) {
                        if (canvas != null) {
                            canvas.save();
                        }
                        i2 = i4;
                        double B = b10.B(f18, 2.0f, 360.0f, f17);
                        if (((eg8) arrayList.get(i6)).q > f2) {
                            float interpolation = aa4Var.getInterpolation(((eg8) arrayList.get(i6)).q);
                            if (canvas != null) {
                                b = b2;
                                double d = interpolation;
                                f7 = f17;
                                canvas.translate((float) (Math.cos(Math.toRadians(B)) * hm.L(8.0f) * d), (float) (Math.sin(Math.toRadians(B)) * hm.L(8.0f) * d));
                                ((eg8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                                ((eg8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                                ((eg8) arrayList.get(i6)).c.setAntiAlias(!pg0.B1);
                                if (canvas == null) {
                                    b2 = b;
                                    if (this.z0 != b2) {
                                        Paint paint = ((eg8) arrayList.get(i6)).c;
                                        i3 = i6;
                                        f8 = f7;
                                        canvas.drawArc(rectF2, f8, f18 * 360.0f, true, paint);
                                        ((eg8) arrayList.get(i3)).c.setStyle(Paint.Style.STROKE);
                                        canvas.restore();
                                    } else {
                                        i3 = i6;
                                        f8 = f7;
                                    }
                                } else {
                                    i3 = i6;
                                    f8 = f7;
                                    b2 = b;
                                }
                                ((eg8) arrayList.get(i3)).c.setAlpha(op7.d4);
                                f17 = (f18 * 360.0f) + f8;
                                i6 = i3 + 1;
                                i4 = i2;
                                f11 = f2;
                            }
                        }
                        f7 = f17;
                        b = b2;
                        ((eg8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                        ((eg8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                        ((eg8) arrayList.get(i6)).c.setAntiAlias(!pg0.B1);
                        if (canvas == null) {
                        }
                        ((eg8) arrayList.get(i3)).c.setAlpha(op7.d4);
                        f17 = (f18 * 360.0f) + f8;
                        i6 = i3 + 1;
                        i4 = i2;
                        f11 = f2;
                    }
                }
                i3 = i6;
                i2 = i4;
                i6 = i3 + 1;
                i4 = i2;
                f11 = f2;
            }
            float f19 = 360.0f;
            int i7 = i4;
            if (canvas != null) {
                float f20 = -90.0f;
                int i8 = 0;
                while (i8 < size) {
                    if (((eg8) arrayList.get(i8)).o > f2 || ((eg8) arrayList.get(i8)).n) {
                        float f21 = (((eg8) arrayList.get(i8)).r * ((eg8) arrayList.get(i8)).o) / f16;
                        canvas.save();
                        double B2 = b10.B(f21, f, f19, f20);
                        if (((eg8) arrayList.get(i8)).q > f2) {
                            f4 = f;
                            textPaint = textPaint3;
                            double interpolation2 = aa4Var.getInterpolation(((eg8) arrayList.get(i8)).q);
                            rectF = rectF2;
                            f3 = f20;
                            canvas.translate((float) (Math.cos(Math.toRadians(B2)) * hm.L(8.0f) * interpolation2), (float) (Math.sin(Math.toRadians(B2)) * hm.L(8.0f) * interpolation2));
                        } else {
                            rectF = rectF2;
                            f3 = f20;
                            f4 = f;
                            textPaint = textPaint3;
                        }
                        int i9 = (int) (100.0f * f21);
                        if (f21 < 0.02f || i9 <= 0 || i9 > 100) {
                            f5 = f21;
                            textPaint2 = textPaint;
                        } else {
                            float sqrt = (float) (Math.sqrt(1.0f - f21) * rectF.width() * 0.42f);
                            textPaint2 = textPaint;
                            textPaint2.setTextSize((this.R1 * f21) + this.Q1);
                            textPaint2.setAlpha((int) (i7 * ((eg8) arrayList.get(i8)).o));
                            f5 = f21;
                            double d2 = sqrt;
                            canvas.drawText(this.S1[i9], (float) ((Math.cos(Math.toRadians(B2)) * d2) + rectF.centerX()), ((float) ((Math.sin(Math.toRadians(B2)) * d2) + rectF.centerY())) - ((textPaint2.ascent() + textPaint2.descent()) / f4), textPaint2);
                        }
                        canvas.restore();
                        ((eg8) arrayList.get(i8)).c.setAlpha(op7.d4);
                        f19 = 360.0f;
                        f6 = (f5 * 360.0f) + f3;
                    } else {
                        rectF = rectF2;
                        f6 = f20;
                        f4 = f;
                        textPaint2 = textPaint3;
                    }
                    i8++;
                    f20 = f6;
                    textPaint3 = textPaint2;
                    f = f4;
                    rectF2 = rectF;
                }
                canvas.restore();
            }
        }
    }

    @Override // eta, pg0
    public final void n(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        dg8 dg8Var = this;
        ol1 ol1Var = dg8Var.i0;
        if (ol1Var != null) {
            int length = ((dta) ol1Var).b.length;
            ArrayList arrayList = dg8Var.d;
            int size = arrayList.size();
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((m66) arrayList.get(i3)).j = 0;
            }
            float length2 = (1.0f / ((dta) dg8Var.i0).b.length) * dg8Var.D0;
            int i4 = 0;
            while (i4 < length) {
                float A = te4.A(dg8Var.D0, length2, ((dta) dg8Var.i0).b[i4], length2 / 2.0f);
                int i5 = 1;
                int i6 = i2;
                int i7 = i6;
                boolean z = true;
                float f4 = 0.0f;
                while (i6 < size) {
                    m66 m66Var = (m66) arrayList.get(i6);
                    boolean z2 = m66Var.n;
                    if (z2 || m66Var.o != 0.0f) {
                        i = i4;
                        float f5 = m66Var.a.a[i] * m66Var.o;
                        f4 += f5;
                        if (f5 > 0.0f) {
                            i7++;
                            if (z2) {
                                z = false;
                            }
                        }
                    } else {
                        i = i4;
                    }
                    i6++;
                    i4 = i;
                }
                int i8 = i4;
                float f6 = 0.0f;
                int i9 = 0;
                while (i9 < size) {
                    m66 m66Var2 = (m66) arrayList.get(i9);
                    if (m66Var2.n || m66Var2.o != 0.0f) {
                        long[] jArr = m66Var2.a.a;
                        if (i7 == i5) {
                            if (jArr[i8] != 0) {
                                f3 = m66Var2.o;
                                int i10 = dg8Var.C0;
                                float f7 = f3 * i10;
                                float[] fArr = m66Var2.k;
                                int i11 = m66Var2.j;
                                int i12 = i11 + 1;
                                m66Var2.j = i12;
                                fArr[i11] = A;
                                int i13 = i11 + 2;
                                m66Var2.j = i13;
                                fArr[i12] = (i10 - f7) - f6;
                                int i14 = i11 + 3;
                                m66Var2.j = i14;
                                fArr[i13] = A;
                                m66Var2.j = i11 + 4;
                                fArr[i14] = i10 - f6;
                                f6 += f7;
                            }
                            f3 = 0.0f;
                            int i102 = dg8Var.C0;
                            float f72 = f3 * i102;
                            float[] fArr2 = m66Var2.k;
                            int i112 = m66Var2.j;
                            int i122 = i112 + 1;
                            m66Var2.j = i122;
                            fArr2[i112] = A;
                            int i132 = i112 + 2;
                            m66Var2.j = i132;
                            fArr2[i122] = (i102 - f72) - f6;
                            int i142 = i112 + 3;
                            m66Var2.j = i142;
                            fArr2[i132] = A;
                            m66Var2.j = i112 + 4;
                            fArr2[i142] = i102 - f6;
                            f6 += f72;
                        } else {
                            if (f4 != 0.0f) {
                                if (z) {
                                    f2 = m66Var2.o;
                                    f = (jArr[i8] / f4) * f2;
                                } else {
                                    f = jArr[i8] / f4;
                                    f2 = m66Var2.o;
                                }
                                f3 = f * f2;
                                int i1022 = dg8Var.C0;
                                float f722 = f3 * i1022;
                                float[] fArr22 = m66Var2.k;
                                int i1122 = m66Var2.j;
                                int i1222 = i1122 + 1;
                                m66Var2.j = i1222;
                                fArr22[i1122] = A;
                                int i1322 = i1122 + 2;
                                m66Var2.j = i1322;
                                fArr22[i1222] = (i1022 - f722) - f6;
                                int i1422 = i1122 + 3;
                                m66Var2.j = i1422;
                                fArr22[i1322] = A;
                                m66Var2.j = i1122 + 4;
                                fArr22[i1422] = i1022 - f6;
                                f6 += f722;
                            }
                            f3 = 0.0f;
                            int i10222 = dg8Var.C0;
                            float f7222 = f3 * i10222;
                            float[] fArr222 = m66Var2.k;
                            int i11222 = m66Var2.j;
                            int i12222 = i11222 + 1;
                            m66Var2.j = i12222;
                            fArr222[i11222] = A;
                            int i13222 = i11222 + 2;
                            m66Var2.j = i13222;
                            fArr222[i12222] = (i10222 - f7222) - f6;
                            int i14222 = i11222 + 3;
                            m66Var2.j = i14222;
                            fArr222[i13222] = A;
                            m66Var2.j = i11222 + 4;
                            fArr222[i14222] = i10222 - f6;
                            f6 += f7222;
                        }
                    }
                    i9++;
                    i5 = 1;
                    dg8Var = this;
                }
                i4 = i8 + 1;
                dg8Var = this;
                i2 = 0;
            }
            for (int i15 = 0; i15 < size; i15++) {
                m66 m66Var3 = (m66) arrayList.get(i15);
                Paint paint = m66Var3.c;
                Paint paint2 = m66Var3.c;
                paint.setStrokeWidth(length2);
                paint2.setAlpha(op7.d4);
                paint2.setAntiAlias(false);
                canvas.drawLines(m66Var3.k, 0, m66Var3.j, paint2);
            }
        }
    }

    @Override // eta, pg0, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (i == this.N1) {
                    if (((eg8) arrayList.get(i)).q < 1.0f) {
                        ((eg8) arrayList.get(i)).q += 0.1f;
                        if (((eg8) arrayList.get(i)).q > 1.0f) {
                            ((eg8) arrayList.get(i)).q = 1.0f;
                        }
                        invalidate();
                    }
                } else if (((eg8) arrayList.get(i)).q > 0.0f) {
                    ((eg8) arrayList.get(i)).q -= 0.1f;
                    if (((eg8) arrayList.get(i)).q < 0.0f) {
                        ((eg8) arrayList.get(i)).q = 0.0f;
                    }
                    invalidate();
                }
                i++;
            }
        }
        super.onDraw(canvas);
    }

    @Override // pg0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() != this.V1) {
            this.V1 = getMeasuredWidth();
            RectF rectF = this.I0;
            int height = (int) ((rectF.width() > rectF.height() ? rectF.height() : rectF.width()) * 0.45f);
            this.Q1 = height / 13;
            this.R1 = height / 7;
        }
    }

    @Override // eta, pg0
    public final void q(a6c a6cVar) {
        k(null);
        float f = 0.0f;
        int i = 0;
        while (true) {
            float[] fArr = this.K1;
            if (i >= fArr.length) {
                return;
            }
            f += fArr[i];
            a6cVar.k[i] = (360.0f * f) - 180.0f;
            i++;
        }
    }

    @Override // pg0
    public final void y() {
        this.N1 = -1;
        this.T1.setVisibility(8);
        invalidate();
    }

    @Override // pg0
    public final void i(Canvas canvas) {
    }

    @Override // pg0
    public final void j(Canvas canvas) {
    }

    @Override // pg0
    public final void o(Canvas canvas) {
    }

    @Override // pg0
    public final void l(Canvas canvas, rl1 rl1Var) {
    }

    @Override // pg0
    public final void p(Canvas canvas, rl1 rl1Var) {
    }
}
