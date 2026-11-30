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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bh8 extends dua {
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
    public dh8 T1;
    public float U1;
    public int V1;
    public int W1;
    public int X1;

    @Override // pf0
    public final void A(boolean z, boolean z2, boolean z3) {
        super.A(z, z2, z3);
        qk1 qk1Var = this.i0;
        if (qk1Var == null || ((cua) qk1Var).b == null) {
            return;
        }
        wk1 wk1Var = this.h0;
        N(wk1Var.k, wk1Var.l, z2);
    }

    @Override // pf0
    public final void C(int i, int i2) {
        ArrayList arrayList;
        RectF rectF = this.O1;
        if (this.i0 == null || this.M1) {
            return;
        }
        RectF rectF2 = this.I0;
        float degrees = (float) (Math.toDegrees(Math.atan2((rectF2.centerY() + hl.M(16.0f)) - i2, rectF2.centerX() - i)) - 90.0d);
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
            if (((ch8) arrayList.get(i3)).n || ((ch8) arrayList.get(i3)).o != 0.0f) {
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
            v66 v66Var = (v66) arrayList.get(i3);
            dh8 dh8Var = this.T1;
            String str = v66Var.a.d;
            int i4 = (int) this.J1[this.N1];
            int i5 = v66Var.m;
            dh8Var.N.setText(str);
            TextView textView = dh8Var.O;
            textView.setText(Integer.toString(i4));
            textView.setTextColor(i5);
            this.T1.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            double width = rectF.width() / 2.0f;
            int min = (int) Math.min(rectF.centerX() + (Math.cos(Math.toRadians((f * 360.0f) - 90.0f)) * width), rectF.centerX() + (Math.cos(Math.toRadians((f3 * 360.0f) - 90.0f)) * width));
            int i6 = min >= 0 ? min : 0;
            if (this.T1.getMeasuredWidth() + i6 > getMeasuredWidth() - hl.M(16.0f)) {
                i6 -= (this.T1.getMeasuredWidth() + i6) - (getMeasuredWidth() - hl.M(16.0f));
            }
            int min2 = ((int) Math.min(rectF.centerY(), (int) Math.min((Math.sin(Math.toRadians(r7)) * width) + rectF.centerY(), (Math.sin(Math.toRadians(r13)) * width) + rectF.centerY()))) - hl.M(50.0f);
            this.T1.setTranslationX(i6);
            this.T1.setTranslationY(min2);
            hl.X3(this);
        }
        x((this.H0 * this.h0.k) - pf0.l1);
    }

    @Override // pf0
    public final boolean D(qk1 qk1Var) {
        cua cuaVar = (cua) qk1Var;
        boolean D = super.D(cuaVar);
        if (cuaVar != null) {
            this.J1 = new float[cuaVar.d.size()];
            this.K1 = new float[cuaVar.d.size()];
            A(false, true, false);
        }
        return D;
    }

    @Override // pf0
    public final void J(qk1 qk1Var, long j) {
        int length = qk1Var.a.length;
        long j2 = j - (j % 86400000);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (j2 >= qk1Var.a[i2]) {
                i = i2;
            }
        }
        float length2 = qk1Var.b.length < 2 ? 0.5f : 1.0f / qk1Var.a.length;
        wk1 wk1Var = this.h0;
        if (i == 0) {
            wk1Var.k = 0.0f;
            wk1Var.l = length2;
            return;
        }
        if (i >= qk1Var.a.length - 1) {
            wk1Var.k = 1.0f - length2;
            wk1Var.l = 1.0f;
            return;
        }
        float f = i * length2;
        wk1Var.k = f;
        float f2 = f + length2;
        wk1Var.l = f2;
        if (f2 > 1.0f) {
            wk1Var.l = 1.0f;
        }
        A(true, true, false);
    }

    @Override // dua
    /* renamed from: L */
    public final eua h(pk1 pk1Var) {
        return new ch8(pk1Var);
    }

    public final void N(float f, float f2, boolean z) {
        if (this.J1 != null) {
            int length = ((cua) this.i0).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < length; i4++) {
                float f3 = ((cua) this.i0).b[i4];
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
                    fArr[i6] = fArr[i6] + ((pk1) ((cua) this.i0).d.get(i6)).a[i3];
                    this.L1 += ((pk1) ((cua) this.i0).d.get(i6)).a[i3];
                    if (this.M1 && ((ch8) arrayList.get(i6)).n && ((pk1) ((cua) this.i0).d.get(i6)).a[i3] > 0) {
                        this.M1 = false;
                    }
                }
                i3++;
            }
            if (z) {
                while (i < size) {
                    if (this.L1 == 0.0f) {
                        ((ch8) arrayList.get(i)).r = 0.0f;
                    } else {
                        ((ch8) arrayList.get(i)).r = this.J1[i] / this.L1;
                    }
                    i++;
                }
                return;
            }
            while (i < size) {
                ch8 ch8Var = (ch8) arrayList.get(i);
                ValueAnimator valueAnimator = ch8Var.s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f4 = this.L1;
                ValueAnimator e = pf0.e(ch8Var.r, f4 == 0.0f ? 0.0f : this.J1[i] / f4, new lk(this, ch8Var, (byte) 19));
                ch8Var.s = e;
                e.start();
                i++;
            }
        }
    }

    @Override // pf0, vk1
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

    @Override // pf0
    public final v46 g() {
        dh8 dh8Var = new dh8(getContext(), null);
        LinearLayout linearLayout = new LinearLayout(dh8Var.getContext());
        linearLayout.setPadding(hl.M(4.0f), hl.M(2.0f), hl.M(4.0f), hl.M(2.0f));
        TextView textView = new TextView(dh8Var.getContext());
        dh8Var.N = textView;
        linearLayout.addView(textView);
        textView.getLayoutParams().width = hl.M(96.0f);
        TextView textView2 = new TextView(dh8Var.getContext());
        dh8Var.O = textView2;
        linearLayout.addView(textView2);
        dh8Var.addView(linearLayout);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        dh8Var.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        dh8Var.f.setVisibility(8);
        dh8Var.G = false;
        this.T1 = dh8Var;
        return dh8Var;
    }

    @Override // dua, pf0
    public final v66 h(pk1 pk1Var) {
        return new ch8(pk1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01db  */
    @Override // dua, pf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas) {
        int i;
        i94 i94Var;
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
                i = lq7.d4;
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
            rectF2.set(rectF3.centerX() - height, (rectF3.centerY() + hl.M(16.0f)) - height, rectF3.centerX() + height, rectF3.centerY() + hl.M(16.0f) + height);
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            float f16 = 0.0f;
            for (int i5 = 0; i5 < size; i5++) {
                f16 = (((ch8) arrayList.get(i5)).r * ((ch8) arrayList.get(i5)).o) + f16;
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
                i94Var = pf0.D1;
                f = 2.0f;
                f2 = f11;
                if (i6 >= size) {
                    break;
                }
                if (((ch8) arrayList.get(i6)).o > f2 || ((ch8) arrayList.get(i6)).n) {
                    ((ch8) arrayList.get(i6)).c.setAlpha(i4);
                    float f18 = (((ch8) arrayList.get(i6)).r / f16) * ((ch8) arrayList.get(i6)).o;
                    this.K1[i6] = f18;
                    if (f18 != f2) {
                        if (canvas != null) {
                            canvas.save();
                        }
                        i2 = i4;
                        double B = b00.B(f18, 2.0f, 360.0f, f17);
                        if (((ch8) arrayList.get(i6)).q > f2) {
                            float interpolation = i94Var.getInterpolation(((ch8) arrayList.get(i6)).q);
                            if (canvas != null) {
                                b = b2;
                                double d = interpolation;
                                f7 = f17;
                                canvas.translate((float) (Math.cos(Math.toRadians(B)) * hl.M(8.0f) * d), (float) (Math.sin(Math.toRadians(B)) * hl.M(8.0f) * d));
                                ((ch8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                                ((ch8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                                ((ch8) arrayList.get(i6)).c.setAntiAlias(!pf0.B1);
                                if (canvas == null) {
                                    b2 = b;
                                    if (this.z0 != b2) {
                                        Paint paint = ((ch8) arrayList.get(i6)).c;
                                        i3 = i6;
                                        f8 = f7;
                                        canvas.drawArc(rectF2, f8, f18 * 360.0f, true, paint);
                                        ((ch8) arrayList.get(i3)).c.setStyle(Paint.Style.STROKE);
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
                                ((ch8) arrayList.get(i3)).c.setAlpha(lq7.d4);
                                f17 = (f18 * 360.0f) + f8;
                                i6 = i3 + 1;
                                i4 = i2;
                                f11 = f2;
                            }
                        }
                        f7 = f17;
                        b = b2;
                        ((ch8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                        ((ch8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                        ((ch8) arrayList.get(i6)).c.setAntiAlias(!pf0.B1);
                        if (canvas == null) {
                        }
                        ((ch8) arrayList.get(i3)).c.setAlpha(lq7.d4);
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
                    if (((ch8) arrayList.get(i8)).o > f2 || ((ch8) arrayList.get(i8)).n) {
                        float f21 = (((ch8) arrayList.get(i8)).r * ((ch8) arrayList.get(i8)).o) / f16;
                        canvas.save();
                        double B2 = b00.B(f21, f, f19, f20);
                        if (((ch8) arrayList.get(i8)).q > f2) {
                            f4 = f;
                            textPaint = textPaint3;
                            double interpolation2 = i94Var.getInterpolation(((ch8) arrayList.get(i8)).q);
                            rectF = rectF2;
                            f3 = f20;
                            canvas.translate((float) (Math.cos(Math.toRadians(B2)) * hl.M(8.0f) * interpolation2), (float) (Math.sin(Math.toRadians(B2)) * hl.M(8.0f) * interpolation2));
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
                            textPaint2.setAlpha((int) (i7 * ((ch8) arrayList.get(i8)).o));
                            f5 = f21;
                            double d2 = sqrt;
                            canvas.drawText(this.S1[i9], (float) ((Math.cos(Math.toRadians(B2)) * d2) + rectF.centerX()), ((float) ((Math.sin(Math.toRadians(B2)) * d2) + rectF.centerY())) - ((textPaint2.ascent() + textPaint2.descent()) / f4), textPaint2);
                        }
                        canvas.restore();
                        ((ch8) arrayList.get(i8)).c.setAlpha(lq7.d4);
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

    @Override // dua, pf0
    public final void n(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        bh8 bh8Var = this;
        qk1 qk1Var = bh8Var.i0;
        if (qk1Var != null) {
            int length = ((cua) qk1Var).b.length;
            ArrayList arrayList = bh8Var.d;
            int size = arrayList.size();
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((v66) arrayList.get(i3)).j = 0;
            }
            float length2 = (1.0f / ((cua) bh8Var.i0).b.length) * bh8Var.D0;
            int i4 = 0;
            while (i4 < length) {
                float A = se4.A(bh8Var.D0, length2, ((cua) bh8Var.i0).b[i4], length2 / 2.0f);
                int i5 = 1;
                int i6 = i2;
                int i7 = i6;
                boolean z = true;
                float f4 = 0.0f;
                while (i6 < size) {
                    v66 v66Var = (v66) arrayList.get(i6);
                    boolean z2 = v66Var.n;
                    if (z2 || v66Var.o != 0.0f) {
                        i = i4;
                        float f5 = v66Var.a.a[i] * v66Var.o;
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
                    v66 v66Var2 = (v66) arrayList.get(i9);
                    if (v66Var2.n || v66Var2.o != 0.0f) {
                        long[] jArr = v66Var2.a.a;
                        if (i7 == i5) {
                            if (jArr[i8] != 0) {
                                f3 = v66Var2.o;
                                int i10 = bh8Var.C0;
                                float f7 = f3 * i10;
                                float[] fArr = v66Var2.k;
                                int i11 = v66Var2.j;
                                int i12 = i11 + 1;
                                v66Var2.j = i12;
                                fArr[i11] = A;
                                int i13 = i11 + 2;
                                v66Var2.j = i13;
                                fArr[i12] = (i10 - f7) - f6;
                                int i14 = i11 + 3;
                                v66Var2.j = i14;
                                fArr[i13] = A;
                                v66Var2.j = i11 + 4;
                                fArr[i14] = i10 - f6;
                                f6 += f7;
                            }
                            f3 = 0.0f;
                            int i102 = bh8Var.C0;
                            float f72 = f3 * i102;
                            float[] fArr2 = v66Var2.k;
                            int i112 = v66Var2.j;
                            int i122 = i112 + 1;
                            v66Var2.j = i122;
                            fArr2[i112] = A;
                            int i132 = i112 + 2;
                            v66Var2.j = i132;
                            fArr2[i122] = (i102 - f72) - f6;
                            int i142 = i112 + 3;
                            v66Var2.j = i142;
                            fArr2[i132] = A;
                            v66Var2.j = i112 + 4;
                            fArr2[i142] = i102 - f6;
                            f6 += f72;
                        } else {
                            if (f4 != 0.0f) {
                                if (z) {
                                    f2 = v66Var2.o;
                                    f = (jArr[i8] / f4) * f2;
                                } else {
                                    f = jArr[i8] / f4;
                                    f2 = v66Var2.o;
                                }
                                f3 = f * f2;
                                int i1022 = bh8Var.C0;
                                float f722 = f3 * i1022;
                                float[] fArr22 = v66Var2.k;
                                int i1122 = v66Var2.j;
                                int i1222 = i1122 + 1;
                                v66Var2.j = i1222;
                                fArr22[i1122] = A;
                                int i1322 = i1122 + 2;
                                v66Var2.j = i1322;
                                fArr22[i1222] = (i1022 - f722) - f6;
                                int i1422 = i1122 + 3;
                                v66Var2.j = i1422;
                                fArr22[i1322] = A;
                                v66Var2.j = i1122 + 4;
                                fArr22[i1422] = i1022 - f6;
                                f6 += f722;
                            }
                            f3 = 0.0f;
                            int i10222 = bh8Var.C0;
                            float f7222 = f3 * i10222;
                            float[] fArr222 = v66Var2.k;
                            int i11222 = v66Var2.j;
                            int i12222 = i11222 + 1;
                            v66Var2.j = i12222;
                            fArr222[i11222] = A;
                            int i13222 = i11222 + 2;
                            v66Var2.j = i13222;
                            fArr222[i12222] = (i10222 - f7222) - f6;
                            int i14222 = i11222 + 3;
                            v66Var2.j = i14222;
                            fArr222[i13222] = A;
                            v66Var2.j = i11222 + 4;
                            fArr222[i14222] = i10222 - f6;
                            f6 += f7222;
                        }
                    }
                    i9++;
                    i5 = 1;
                    bh8Var = this;
                }
                i4 = i8 + 1;
                bh8Var = this;
                i2 = 0;
            }
            for (int i15 = 0; i15 < size; i15++) {
                v66 v66Var3 = (v66) arrayList.get(i15);
                Paint paint = v66Var3.c;
                Paint paint2 = v66Var3.c;
                paint.setStrokeWidth(length2);
                paint2.setAlpha(lq7.d4);
                paint2.setAntiAlias(false);
                canvas.drawLines(v66Var3.k, 0, v66Var3.j, paint2);
            }
        }
    }

    @Override // dua, pf0, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (i == this.N1) {
                    if (((ch8) arrayList.get(i)).q < 1.0f) {
                        ((ch8) arrayList.get(i)).q += 0.1f;
                        if (((ch8) arrayList.get(i)).q > 1.0f) {
                            ((ch8) arrayList.get(i)).q = 1.0f;
                        }
                        invalidate();
                    }
                } else if (((ch8) arrayList.get(i)).q > 0.0f) {
                    ((ch8) arrayList.get(i)).q -= 0.1f;
                    if (((ch8) arrayList.get(i)).q < 0.0f) {
                        ((ch8) arrayList.get(i)).q = 0.0f;
                    }
                    invalidate();
                }
                i++;
            }
        }
        super.onDraw(canvas);
    }

    @Override // pf0, android.view.View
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

    @Override // dua, pf0
    public final void q(x6c x6cVar) {
        k(null);
        float f = 0.0f;
        int i = 0;
        while (true) {
            float[] fArr = this.K1;
            if (i >= fArr.length) {
                return;
            }
            f += fArr[i];
            x6cVar.k[i] = (360.0f * f) - 180.0f;
            i++;
        }
    }

    @Override // pf0
    public final void y() {
        this.N1 = -1;
        this.T1.setVisibility(8);
        invalidate();
    }

    @Override // pf0
    public final void i(Canvas canvas) {
    }

    @Override // pf0
    public final void j(Canvas canvas) {
    }

    @Override // pf0
    public final void o(Canvas canvas) {
    }

    @Override // pf0
    public final void l(Canvas canvas, tk1 tk1Var) {
    }

    @Override // pf0
    public final void p(Canvas canvas, tk1 tk1Var) {
    }
}
