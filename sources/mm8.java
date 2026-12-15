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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mm8 extends a0b {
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
    public om8 T1;
    public float U1;
    public int V1;
    public int W1;
    public int X1;

    @Override // xg0
    public final void A(boolean z, boolean z2, boolean z3) {
        super.A(z, z2, z3);
        am1 am1Var = this.i0;
        if (am1Var == null || ((zza) am1Var).b == null) {
            return;
        }
        gm1 gm1Var = this.h0;
        N(gm1Var.k, gm1Var.l, z2);
    }

    @Override // xg0
    public final void C(int i, int i2) {
        ArrayList arrayList;
        RectF rectF = this.O1;
        if (this.i0 == null || this.M1) {
            return;
        }
        RectF rectF2 = this.I0;
        float degrees = (float) (Math.toDegrees(Math.atan2((rectF2.centerY() + bm.M(16.0f)) - i2, rectF2.centerX() - i)) - 90.0d);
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
            if (((nm8) arrayList.get(i3)).n || ((nm8) arrayList.get(i3)).o != 0.0f) {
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
            eb6 eb6Var = (eb6) arrayList.get(i3);
            om8 om8Var = this.T1;
            String str = eb6Var.a.d;
            int i4 = (int) this.J1[this.N1];
            int i5 = eb6Var.m;
            om8Var.N.setText(str);
            TextView textView = om8Var.O;
            textView.setText(Integer.toString(i4));
            textView.setTextColor(i5);
            this.T1.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            double width = rectF.width() / 2.0f;
            int min = (int) Math.min(rectF.centerX() + (Math.cos(Math.toRadians((f * 360.0f) - 90.0f)) * width), rectF.centerX() + (Math.cos(Math.toRadians((f3 * 360.0f) - 90.0f)) * width));
            int i6 = min >= 0 ? min : 0;
            if (this.T1.getMeasuredWidth() + i6 > getMeasuredWidth() - bm.M(16.0f)) {
                i6 -= (this.T1.getMeasuredWidth() + i6) - (getMeasuredWidth() - bm.M(16.0f));
            }
            int min2 = ((int) Math.min(rectF.centerY(), (int) Math.min((Math.sin(Math.toRadians(r7)) * width) + rectF.centerY(), (Math.sin(Math.toRadians(r13)) * width) + rectF.centerY()))) - bm.M(50.0f);
            this.T1.setTranslationX(i6);
            this.T1.setTranslationY(min2);
            bm.Z3(this);
        }
        x((this.H0 * this.h0.k) - xg0.l1);
    }

    @Override // xg0
    public final boolean D(am1 am1Var) {
        zza zzaVar = (zza) am1Var;
        boolean D = super.D(zzaVar);
        if (zzaVar != null) {
            this.J1 = new float[zzaVar.d.size()];
            this.K1 = new float[zzaVar.d.size()];
            A(false, true, false);
        }
        return D;
    }

    @Override // xg0
    public final void J(am1 am1Var, long j) {
        int length = am1Var.a.length;
        long j2 = j - (j % 86400000);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (j2 >= am1Var.a[i2]) {
                i = i2;
            }
        }
        float length2 = am1Var.b.length < 2 ? 0.5f : 1.0f / am1Var.a.length;
        gm1 gm1Var = this.h0;
        if (i == 0) {
            gm1Var.k = 0.0f;
            gm1Var.l = length2;
            return;
        }
        if (i >= am1Var.a.length - 1) {
            gm1Var.k = 1.0f - length2;
            gm1Var.l = 1.0f;
            return;
        }
        float f = i * length2;
        gm1Var.k = f;
        float f2 = f + length2;
        gm1Var.l = f2;
        if (f2 > 1.0f) {
            gm1Var.l = 1.0f;
        }
        A(true, true, false);
    }

    @Override // a0b
    /* renamed from: L */
    public final b0b h(zl1 zl1Var) {
        return new nm8(zl1Var);
    }

    public final void N(float f, float f2, boolean z) {
        if (this.J1 != null) {
            int length = ((zza) this.i0).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < length; i4++) {
                float f3 = ((zza) this.i0).b[i4];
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
                    fArr[i6] = fArr[i6] + ((zl1) ((zza) this.i0).d.get(i6)).a[i3];
                    this.L1 += ((zl1) ((zza) this.i0).d.get(i6)).a[i3];
                    if (this.M1 && ((nm8) arrayList.get(i6)).n && ((zl1) ((zza) this.i0).d.get(i6)).a[i3] > 0) {
                        this.M1 = false;
                    }
                }
                i3++;
            }
            if (z) {
                while (i < size) {
                    if (this.L1 == 0.0f) {
                        ((nm8) arrayList.get(i)).r = 0.0f;
                    } else {
                        ((nm8) arrayList.get(i)).r = this.J1[i] / this.L1;
                    }
                    i++;
                }
                return;
            }
            while (i < size) {
                nm8 nm8Var = (nm8) arrayList.get(i);
                ValueAnimator valueAnimator = nm8Var.s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f4 = this.L1;
                ValueAnimator e = xg0.e(nm8Var.r, f4 == 0.0f ? 0.0f : this.J1[i] / f4, new fl(this, nm8Var, (byte) 22));
                nm8Var.s = e;
                e.start();
                i++;
            }
        }
    }

    @Override // xg0, fm1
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

    @Override // xg0
    public final f96 g() {
        om8 om8Var = new om8(getContext(), null);
        LinearLayout linearLayout = new LinearLayout(om8Var.getContext());
        linearLayout.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        TextView textView = new TextView(om8Var.getContext());
        om8Var.N = textView;
        linearLayout.addView(textView);
        textView.getLayoutParams().width = bm.M(96.0f);
        TextView textView2 = new TextView(om8Var.getContext());
        om8Var.O = textView2;
        linearLayout.addView(textView2);
        om8Var.addView(linearLayout);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        om8Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        om8Var.f.setVisibility(8);
        om8Var.G = false;
        this.T1 = om8Var;
        return om8Var;
    }

    @Override // a0b, xg0
    public final eb6 h(zl1 zl1Var) {
        return new nm8(zl1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01db  */
    @Override // a0b, xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas) {
        int i;
        ub4 ub4Var;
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
                i = rv7.d4;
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
            rectF2.set(rectF3.centerX() - height, (rectF3.centerY() + bm.M(16.0f)) - height, rectF3.centerX() + height, rectF3.centerY() + bm.M(16.0f) + height);
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            float f16 = 0.0f;
            for (int i5 = 0; i5 < size; i5++) {
                f16 = (((nm8) arrayList.get(i5)).r * ((nm8) arrayList.get(i5)).o) + f16;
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
                ub4Var = xg0.D1;
                f = 2.0f;
                f2 = f11;
                if (i6 >= size) {
                    break;
                }
                if (((nm8) arrayList.get(i6)).o > f2 || ((nm8) arrayList.get(i6)).n) {
                    ((nm8) arrayList.get(i6)).c.setAlpha(i4);
                    float f18 = (((nm8) arrayList.get(i6)).r / f16) * ((nm8) arrayList.get(i6)).o;
                    this.K1[i6] = f18;
                    if (f18 != f2) {
                        if (canvas != null) {
                            canvas.save();
                        }
                        i2 = i4;
                        double B = o40.B(f18, 2.0f, 360.0f, f17);
                        if (((nm8) arrayList.get(i6)).q > f2) {
                            float interpolation = ub4Var.getInterpolation(((nm8) arrayList.get(i6)).q);
                            if (canvas != null) {
                                b = b2;
                                double d = interpolation;
                                f7 = f17;
                                canvas.translate((float) (Math.cos(Math.toRadians(B)) * bm.M(8.0f) * d), (float) (Math.sin(Math.toRadians(B)) * bm.M(8.0f) * d));
                                ((nm8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                                ((nm8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                                ((nm8) arrayList.get(i6)).c.setAntiAlias(!xg0.B1);
                                if (canvas == null) {
                                    b2 = b;
                                    if (this.z0 != b2) {
                                        Paint paint = ((nm8) arrayList.get(i6)).c;
                                        i3 = i6;
                                        f8 = f7;
                                        canvas.drawArc(rectF2, f8, f18 * 360.0f, true, paint);
                                        ((nm8) arrayList.get(i3)).c.setStyle(Paint.Style.STROKE);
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
                                ((nm8) arrayList.get(i3)).c.setAlpha(rv7.d4);
                                f17 = (f18 * 360.0f) + f8;
                                i6 = i3 + 1;
                                i4 = i2;
                                f11 = f2;
                            }
                        }
                        f7 = f17;
                        b = b2;
                        ((nm8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                        ((nm8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                        ((nm8) arrayList.get(i6)).c.setAntiAlias(!xg0.B1);
                        if (canvas == null) {
                        }
                        ((nm8) arrayList.get(i3)).c.setAlpha(rv7.d4);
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
                    if (((nm8) arrayList.get(i8)).o > f2 || ((nm8) arrayList.get(i8)).n) {
                        float f21 = (((nm8) arrayList.get(i8)).r * ((nm8) arrayList.get(i8)).o) / f16;
                        canvas.save();
                        double B2 = o40.B(f21, f, f19, f20);
                        if (((nm8) arrayList.get(i8)).q > f2) {
                            f4 = f;
                            textPaint = textPaint3;
                            double interpolation2 = ub4Var.getInterpolation(((nm8) arrayList.get(i8)).q);
                            rectF = rectF2;
                            f3 = f20;
                            canvas.translate((float) (Math.cos(Math.toRadians(B2)) * bm.M(8.0f) * interpolation2), (float) (Math.sin(Math.toRadians(B2)) * bm.M(8.0f) * interpolation2));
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
                            textPaint2.setAlpha((int) (i7 * ((nm8) arrayList.get(i8)).o));
                            f5 = f21;
                            double d2 = sqrt;
                            canvas.drawText(this.S1[i9], (float) ((Math.cos(Math.toRadians(B2)) * d2) + rectF.centerX()), ((float) ((Math.sin(Math.toRadians(B2)) * d2) + rectF.centerY())) - ((textPaint2.ascent() + textPaint2.descent()) / f4), textPaint2);
                        }
                        canvas.restore();
                        ((nm8) arrayList.get(i8)).c.setAlpha(rv7.d4);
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

    @Override // a0b, xg0
    public final void n(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        mm8 mm8Var = this;
        am1 am1Var = mm8Var.i0;
        if (am1Var != null) {
            int length = ((zza) am1Var).b.length;
            ArrayList arrayList = mm8Var.d;
            int size = arrayList.size();
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((eb6) arrayList.get(i3)).j = 0;
            }
            float length2 = (1.0f / ((zza) mm8Var.i0).b.length) * mm8Var.D0;
            int i4 = 0;
            while (i4 < length) {
                float z = io4.z(mm8Var.D0, length2, ((zza) mm8Var.i0).b[i4], length2 / 2.0f);
                int i5 = 1;
                int i6 = i2;
                int i7 = i6;
                boolean z2 = true;
                float f4 = 0.0f;
                while (i6 < size) {
                    eb6 eb6Var = (eb6) arrayList.get(i6);
                    boolean z3 = eb6Var.n;
                    if (z3 || eb6Var.o != 0.0f) {
                        i = i4;
                        float f5 = eb6Var.a.a[i] * eb6Var.o;
                        f4 += f5;
                        if (f5 > 0.0f) {
                            i7++;
                            if (z3) {
                                z2 = false;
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
                    eb6 eb6Var2 = (eb6) arrayList.get(i9);
                    if (eb6Var2.n || eb6Var2.o != 0.0f) {
                        long[] jArr = eb6Var2.a.a;
                        if (i7 == i5) {
                            if (jArr[i8] != 0) {
                                f3 = eb6Var2.o;
                                int i10 = mm8Var.C0;
                                float f7 = f3 * i10;
                                float[] fArr = eb6Var2.k;
                                int i11 = eb6Var2.j;
                                int i12 = i11 + 1;
                                eb6Var2.j = i12;
                                fArr[i11] = z;
                                int i13 = i11 + 2;
                                eb6Var2.j = i13;
                                fArr[i12] = (i10 - f7) - f6;
                                int i14 = i11 + 3;
                                eb6Var2.j = i14;
                                fArr[i13] = z;
                                eb6Var2.j = i11 + 4;
                                fArr[i14] = i10 - f6;
                                f6 += f7;
                            }
                            f3 = 0.0f;
                            int i102 = mm8Var.C0;
                            float f72 = f3 * i102;
                            float[] fArr2 = eb6Var2.k;
                            int i112 = eb6Var2.j;
                            int i122 = i112 + 1;
                            eb6Var2.j = i122;
                            fArr2[i112] = z;
                            int i132 = i112 + 2;
                            eb6Var2.j = i132;
                            fArr2[i122] = (i102 - f72) - f6;
                            int i142 = i112 + 3;
                            eb6Var2.j = i142;
                            fArr2[i132] = z;
                            eb6Var2.j = i112 + 4;
                            fArr2[i142] = i102 - f6;
                            f6 += f72;
                        } else {
                            if (f4 != 0.0f) {
                                if (z2) {
                                    f2 = eb6Var2.o;
                                    f = (jArr[i8] / f4) * f2;
                                } else {
                                    f = jArr[i8] / f4;
                                    f2 = eb6Var2.o;
                                }
                                f3 = f * f2;
                                int i1022 = mm8Var.C0;
                                float f722 = f3 * i1022;
                                float[] fArr22 = eb6Var2.k;
                                int i1122 = eb6Var2.j;
                                int i1222 = i1122 + 1;
                                eb6Var2.j = i1222;
                                fArr22[i1122] = z;
                                int i1322 = i1122 + 2;
                                eb6Var2.j = i1322;
                                fArr22[i1222] = (i1022 - f722) - f6;
                                int i1422 = i1122 + 3;
                                eb6Var2.j = i1422;
                                fArr22[i1322] = z;
                                eb6Var2.j = i1122 + 4;
                                fArr22[i1422] = i1022 - f6;
                                f6 += f722;
                            }
                            f3 = 0.0f;
                            int i10222 = mm8Var.C0;
                            float f7222 = f3 * i10222;
                            float[] fArr222 = eb6Var2.k;
                            int i11222 = eb6Var2.j;
                            int i12222 = i11222 + 1;
                            eb6Var2.j = i12222;
                            fArr222[i11222] = z;
                            int i13222 = i11222 + 2;
                            eb6Var2.j = i13222;
                            fArr222[i12222] = (i10222 - f7222) - f6;
                            int i14222 = i11222 + 3;
                            eb6Var2.j = i14222;
                            fArr222[i13222] = z;
                            eb6Var2.j = i11222 + 4;
                            fArr222[i14222] = i10222 - f6;
                            f6 += f7222;
                        }
                    }
                    i9++;
                    i5 = 1;
                    mm8Var = this;
                }
                i4 = i8 + 1;
                mm8Var = this;
                i2 = 0;
            }
            for (int i15 = 0; i15 < size; i15++) {
                eb6 eb6Var3 = (eb6) arrayList.get(i15);
                Paint paint = eb6Var3.c;
                Paint paint2 = eb6Var3.c;
                paint.setStrokeWidth(length2);
                paint2.setAlpha(rv7.d4);
                paint2.setAntiAlias(false);
                canvas.drawLines(eb6Var3.k, 0, eb6Var3.j, paint2);
            }
        }
    }

    @Override // a0b, xg0, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (i == this.N1) {
                    if (((nm8) arrayList.get(i)).q < 1.0f) {
                        ((nm8) arrayList.get(i)).q += 0.1f;
                        if (((nm8) arrayList.get(i)).q > 1.0f) {
                            ((nm8) arrayList.get(i)).q = 1.0f;
                        }
                        invalidate();
                    }
                } else if (((nm8) arrayList.get(i)).q > 0.0f) {
                    ((nm8) arrayList.get(i)).q -= 0.1f;
                    if (((nm8) arrayList.get(i)).q < 0.0f) {
                        ((nm8) arrayList.get(i)).q = 0.0f;
                    }
                    invalidate();
                }
                i++;
            }
        }
        super.onDraw(canvas);
    }

    @Override // xg0, android.view.View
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

    @Override // a0b, xg0
    public final void q(fdc fdcVar) {
        k(null);
        float f = 0.0f;
        int i = 0;
        while (true) {
            float[] fArr = this.K1;
            if (i >= fArr.length) {
                return;
            }
            f += fArr[i];
            fdcVar.k[i] = (360.0f * f) - 180.0f;
            i++;
        }
    }

    @Override // xg0
    public final void y() {
        this.N1 = -1;
        this.T1.setVisibility(8);
        invalidate();
    }

    @Override // xg0
    public final void i(Canvas canvas) {
    }

    @Override // xg0
    public final void j(Canvas canvas) {
    }

    @Override // xg0
    public final void o(Canvas canvas) {
    }

    @Override // xg0
    public final void l(Canvas canvas, dm1 dm1Var) {
    }

    @Override // xg0
    public final void p(Canvas canvas, dm1 dm1Var) {
    }
}
