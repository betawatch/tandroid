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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jl8 extends nya {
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
    public ll8 T1;
    public float U1;
    public int V1;
    public int W1;
    public int X1;

    @Override // xg0
    public final void A(boolean z, boolean z2, boolean z3) {
        super.A(z, z2, z3);
        xl1 xl1Var = this.i0;
        if (xl1Var == null || ((mya) xl1Var).b == null) {
            return;
        }
        dm1 dm1Var = this.h0;
        N(dm1Var.k, dm1Var.l, z2);
    }

    @Override // xg0
    public final void C(int i, int i2) {
        ArrayList arrayList;
        RectF rectF = this.O1;
        if (this.i0 == null || this.M1) {
            return;
        }
        RectF rectF2 = this.I0;
        float degrees = (float) (Math.toDegrees(Math.atan2((rectF2.centerY() + am.M(16.0f)) - i2, rectF2.centerX() - i)) - 90.0d);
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
            if (((kl8) arrayList.get(i3)).n || ((kl8) arrayList.get(i3)).o != 0.0f) {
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
            ga6 ga6Var = (ga6) arrayList.get(i3);
            ll8 ll8Var = this.T1;
            String str = ga6Var.a.d;
            int i4 = (int) this.J1[this.N1];
            int i5 = ga6Var.m;
            ll8Var.N.setText(str);
            TextView textView = ll8Var.O;
            textView.setText(Integer.toString(i4));
            textView.setTextColor(i5);
            this.T1.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            double width = rectF.width() / 2.0f;
            int min = (int) Math.min(rectF.centerX() + (Math.cos(Math.toRadians((f * 360.0f) - 90.0f)) * width), rectF.centerX() + (Math.cos(Math.toRadians((f3 * 360.0f) - 90.0f)) * width));
            int i6 = min >= 0 ? min : 0;
            if (this.T1.getMeasuredWidth() + i6 > getMeasuredWidth() - am.M(16.0f)) {
                i6 -= (this.T1.getMeasuredWidth() + i6) - (getMeasuredWidth() - am.M(16.0f));
            }
            int min2 = ((int) Math.min(rectF.centerY(), (int) Math.min((Math.sin(Math.toRadians(r7)) * width) + rectF.centerY(), (Math.sin(Math.toRadians(r13)) * width) + rectF.centerY()))) - am.M(50.0f);
            this.T1.setTranslationX(i6);
            this.T1.setTranslationY(min2);
            am.Z3(this);
        }
        x((this.H0 * this.h0.k) - xg0.l1);
    }

    @Override // xg0
    public final boolean D(xl1 xl1Var) {
        mya myaVar = (mya) xl1Var;
        boolean D = super.D(myaVar);
        if (myaVar != null) {
            this.J1 = new float[myaVar.d.size()];
            this.K1 = new float[myaVar.d.size()];
            A(false, true, false);
        }
        return D;
    }

    @Override // xg0
    public final void J(xl1 xl1Var, long j) {
        int length = xl1Var.a.length;
        long j2 = j - (j % 86400000);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (j2 >= xl1Var.a[i2]) {
                i = i2;
            }
        }
        float length2 = xl1Var.b.length < 2 ? 0.5f : 1.0f / xl1Var.a.length;
        dm1 dm1Var = this.h0;
        if (i == 0) {
            dm1Var.k = 0.0f;
            dm1Var.l = length2;
            return;
        }
        if (i >= xl1Var.a.length - 1) {
            dm1Var.k = 1.0f - length2;
            dm1Var.l = 1.0f;
            return;
        }
        float f = i * length2;
        dm1Var.k = f;
        float f2 = f + length2;
        dm1Var.l = f2;
        if (f2 > 1.0f) {
            dm1Var.l = 1.0f;
        }
        A(true, true, false);
    }

    @Override // nya
    /* renamed from: L */
    public final oya h(wl1 wl1Var) {
        return new kl8(wl1Var);
    }

    public final void N(float f, float f2, boolean z) {
        if (this.J1 != null) {
            int length = ((mya) this.i0).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < length; i4++) {
                float f3 = ((mya) this.i0).b[i4];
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
                    fArr[i6] = fArr[i6] + ((wl1) ((mya) this.i0).d.get(i6)).a[i3];
                    this.L1 += ((wl1) ((mya) this.i0).d.get(i6)).a[i3];
                    if (this.M1 && ((kl8) arrayList.get(i6)).n && ((wl1) ((mya) this.i0).d.get(i6)).a[i3] > 0) {
                        this.M1 = false;
                    }
                }
                i3++;
            }
            if (z) {
                while (i < size) {
                    if (this.L1 == 0.0f) {
                        ((kl8) arrayList.get(i)).r = 0.0f;
                    } else {
                        ((kl8) arrayList.get(i)).r = this.J1[i] / this.L1;
                    }
                    i++;
                }
                return;
            }
            while (i < size) {
                kl8 kl8Var = (kl8) arrayList.get(i);
                ValueAnimator valueAnimator = kl8Var.s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f4 = this.L1;
                ValueAnimator e = xg0.e(kl8Var.r, f4 == 0.0f ? 0.0f : this.J1[i] / f4, new el(this, kl8Var, (byte) 22));
                kl8Var.s = e;
                e.start();
                i++;
            }
        }
    }

    @Override // xg0, cm1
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
    public final h86 g() {
        ll8 ll8Var = new ll8(getContext(), null);
        LinearLayout linearLayout = new LinearLayout(ll8Var.getContext());
        linearLayout.setPadding(am.M(4.0f), am.M(2.0f), am.M(4.0f), am.M(2.0f));
        TextView textView = new TextView(ll8Var.getContext());
        ll8Var.N = textView;
        linearLayout.addView(textView);
        textView.getLayoutParams().width = am.M(96.0f);
        TextView textView2 = new TextView(ll8Var.getContext());
        ll8Var.O = textView2;
        linearLayout.addView(textView2);
        ll8Var.addView(linearLayout);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        ll8Var.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        ll8Var.f.setVisibility(8);
        ll8Var.G = false;
        this.T1 = ll8Var;
        return ll8Var;
    }

    @Override // nya, xg0
    public final ga6 h(wl1 wl1Var) {
        return new kl8(wl1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01db  */
    @Override // nya, xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas) {
        int i;
        eb4 eb4Var;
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
                i = ru7.d4;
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
            rectF2.set(rectF3.centerX() - height, (rectF3.centerY() + am.M(16.0f)) - height, rectF3.centerX() + height, rectF3.centerY() + am.M(16.0f) + height);
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            float f16 = 0.0f;
            for (int i5 = 0; i5 < size; i5++) {
                f16 = (((kl8) arrayList.get(i5)).r * ((kl8) arrayList.get(i5)).o) + f16;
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
                eb4Var = xg0.D1;
                f = 2.0f;
                f2 = f11;
                if (i6 >= size) {
                    break;
                }
                if (((kl8) arrayList.get(i6)).o > f2 || ((kl8) arrayList.get(i6)).n) {
                    ((kl8) arrayList.get(i6)).c.setAlpha(i4);
                    float f18 = (((kl8) arrayList.get(i6)).r / f16) * ((kl8) arrayList.get(i6)).o;
                    this.K1[i6] = f18;
                    if (f18 != f2) {
                        if (canvas != null) {
                            canvas.save();
                        }
                        i2 = i4;
                        double B = j10.B(f18, 2.0f, 360.0f, f17);
                        if (((kl8) arrayList.get(i6)).q > f2) {
                            float interpolation = eb4Var.getInterpolation(((kl8) arrayList.get(i6)).q);
                            if (canvas != null) {
                                b = b2;
                                double d = interpolation;
                                f7 = f17;
                                canvas.translate((float) (Math.cos(Math.toRadians(B)) * am.M(8.0f) * d), (float) (Math.sin(Math.toRadians(B)) * am.M(8.0f) * d));
                                ((kl8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                                ((kl8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                                ((kl8) arrayList.get(i6)).c.setAntiAlias(!xg0.B1);
                                if (canvas == null) {
                                    b2 = b;
                                    if (this.z0 != b2) {
                                        Paint paint = ((kl8) arrayList.get(i6)).c;
                                        i3 = i6;
                                        f8 = f7;
                                        canvas.drawArc(rectF2, f8, f18 * 360.0f, true, paint);
                                        ((kl8) arrayList.get(i3)).c.setStyle(Paint.Style.STROKE);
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
                                ((kl8) arrayList.get(i3)).c.setAlpha(ru7.d4);
                                f17 = (f18 * 360.0f) + f8;
                                i6 = i3 + 1;
                                i4 = i2;
                                f11 = f2;
                            }
                        }
                        f7 = f17;
                        b = b2;
                        ((kl8) arrayList.get(i6)).c.setStyle(Paint.Style.FILL_AND_STROKE);
                        ((kl8) arrayList.get(i6)).c.setStrokeWidth(1.0f);
                        ((kl8) arrayList.get(i6)).c.setAntiAlias(!xg0.B1);
                        if (canvas == null) {
                        }
                        ((kl8) arrayList.get(i3)).c.setAlpha(ru7.d4);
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
                    if (((kl8) arrayList.get(i8)).o > f2 || ((kl8) arrayList.get(i8)).n) {
                        float f21 = (((kl8) arrayList.get(i8)).r * ((kl8) arrayList.get(i8)).o) / f16;
                        canvas.save();
                        double B2 = j10.B(f21, f, f19, f20);
                        if (((kl8) arrayList.get(i8)).q > f2) {
                            f4 = f;
                            textPaint = textPaint3;
                            double interpolation2 = eb4Var.getInterpolation(((kl8) arrayList.get(i8)).q);
                            rectF = rectF2;
                            f3 = f20;
                            canvas.translate((float) (Math.cos(Math.toRadians(B2)) * am.M(8.0f) * interpolation2), (float) (Math.sin(Math.toRadians(B2)) * am.M(8.0f) * interpolation2));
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
                            textPaint2.setAlpha((int) (i7 * ((kl8) arrayList.get(i8)).o));
                            f5 = f21;
                            double d2 = sqrt;
                            canvas.drawText(this.S1[i9], (float) ((Math.cos(Math.toRadians(B2)) * d2) + rectF.centerX()), ((float) ((Math.sin(Math.toRadians(B2)) * d2) + rectF.centerY())) - ((textPaint2.ascent() + textPaint2.descent()) / f4), textPaint2);
                        }
                        canvas.restore();
                        ((kl8) arrayList.get(i8)).c.setAlpha(ru7.d4);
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

    @Override // nya, xg0
    public final void n(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        jl8 jl8Var = this;
        xl1 xl1Var = jl8Var.i0;
        if (xl1Var != null) {
            int length = ((mya) xl1Var).b.length;
            ArrayList arrayList = jl8Var.d;
            int size = arrayList.size();
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((ga6) arrayList.get(i3)).j = 0;
            }
            float length2 = (1.0f / ((mya) jl8Var.i0).b.length) * jl8Var.D0;
            int i4 = 0;
            while (i4 < length) {
                float A = ah4.A(jl8Var.D0, length2, ((mya) jl8Var.i0).b[i4], length2 / 2.0f);
                int i5 = 1;
                int i6 = i2;
                int i7 = i6;
                boolean z = true;
                float f4 = 0.0f;
                while (i6 < size) {
                    ga6 ga6Var = (ga6) arrayList.get(i6);
                    boolean z2 = ga6Var.n;
                    if (z2 || ga6Var.o != 0.0f) {
                        i = i4;
                        float f5 = ga6Var.a.a[i] * ga6Var.o;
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
                    ga6 ga6Var2 = (ga6) arrayList.get(i9);
                    if (ga6Var2.n || ga6Var2.o != 0.0f) {
                        long[] jArr = ga6Var2.a.a;
                        if (i7 == i5) {
                            if (jArr[i8] != 0) {
                                f3 = ga6Var2.o;
                                int i10 = jl8Var.C0;
                                float f7 = f3 * i10;
                                float[] fArr = ga6Var2.k;
                                int i11 = ga6Var2.j;
                                int i12 = i11 + 1;
                                ga6Var2.j = i12;
                                fArr[i11] = A;
                                int i13 = i11 + 2;
                                ga6Var2.j = i13;
                                fArr[i12] = (i10 - f7) - f6;
                                int i14 = i11 + 3;
                                ga6Var2.j = i14;
                                fArr[i13] = A;
                                ga6Var2.j = i11 + 4;
                                fArr[i14] = i10 - f6;
                                f6 += f7;
                            }
                            f3 = 0.0f;
                            int i102 = jl8Var.C0;
                            float f72 = f3 * i102;
                            float[] fArr2 = ga6Var2.k;
                            int i112 = ga6Var2.j;
                            int i122 = i112 + 1;
                            ga6Var2.j = i122;
                            fArr2[i112] = A;
                            int i132 = i112 + 2;
                            ga6Var2.j = i132;
                            fArr2[i122] = (i102 - f72) - f6;
                            int i142 = i112 + 3;
                            ga6Var2.j = i142;
                            fArr2[i132] = A;
                            ga6Var2.j = i112 + 4;
                            fArr2[i142] = i102 - f6;
                            f6 += f72;
                        } else {
                            if (f4 != 0.0f) {
                                if (z) {
                                    f2 = ga6Var2.o;
                                    f = (jArr[i8] / f4) * f2;
                                } else {
                                    f = jArr[i8] / f4;
                                    f2 = ga6Var2.o;
                                }
                                f3 = f * f2;
                                int i1022 = jl8Var.C0;
                                float f722 = f3 * i1022;
                                float[] fArr22 = ga6Var2.k;
                                int i1122 = ga6Var2.j;
                                int i1222 = i1122 + 1;
                                ga6Var2.j = i1222;
                                fArr22[i1122] = A;
                                int i1322 = i1122 + 2;
                                ga6Var2.j = i1322;
                                fArr22[i1222] = (i1022 - f722) - f6;
                                int i1422 = i1122 + 3;
                                ga6Var2.j = i1422;
                                fArr22[i1322] = A;
                                ga6Var2.j = i1122 + 4;
                                fArr22[i1422] = i1022 - f6;
                                f6 += f722;
                            }
                            f3 = 0.0f;
                            int i10222 = jl8Var.C0;
                            float f7222 = f3 * i10222;
                            float[] fArr222 = ga6Var2.k;
                            int i11222 = ga6Var2.j;
                            int i12222 = i11222 + 1;
                            ga6Var2.j = i12222;
                            fArr222[i11222] = A;
                            int i13222 = i11222 + 2;
                            ga6Var2.j = i13222;
                            fArr222[i12222] = (i10222 - f7222) - f6;
                            int i14222 = i11222 + 3;
                            ga6Var2.j = i14222;
                            fArr222[i13222] = A;
                            ga6Var2.j = i11222 + 4;
                            fArr222[i14222] = i10222 - f6;
                            f6 += f7222;
                        }
                    }
                    i9++;
                    i5 = 1;
                    jl8Var = this;
                }
                i4 = i8 + 1;
                jl8Var = this;
                i2 = 0;
            }
            for (int i15 = 0; i15 < size; i15++) {
                ga6 ga6Var3 = (ga6) arrayList.get(i15);
                Paint paint = ga6Var3.c;
                Paint paint2 = ga6Var3.c;
                paint.setStrokeWidth(length2);
                paint2.setAlpha(ru7.d4);
                paint2.setAntiAlias(false);
                canvas.drawLines(ga6Var3.k, 0, ga6Var3.j, paint2);
            }
        }
    }

    @Override // nya, xg0, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (i == this.N1) {
                    if (((kl8) arrayList.get(i)).q < 1.0f) {
                        ((kl8) arrayList.get(i)).q += 0.1f;
                        if (((kl8) arrayList.get(i)).q > 1.0f) {
                            ((kl8) arrayList.get(i)).q = 1.0f;
                        }
                        invalidate();
                    }
                } else if (((kl8) arrayList.get(i)).q > 0.0f) {
                    ((kl8) arrayList.get(i)).q -= 0.1f;
                    if (((kl8) arrayList.get(i)).q < 0.0f) {
                        ((kl8) arrayList.get(i)).q = 0.0f;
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

    @Override // nya, xg0
    public final void q(fbc fbcVar) {
        k(null);
        float f = 0.0f;
        int i = 0;
        while (true) {
            float[] fArr = this.K1;
            if (i >= fArr.length) {
                return;
            }
            f += fArr[i];
            fbcVar.k[i] = (360.0f * f) - 180.0f;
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
    public final void l(Canvas canvas, am1 am1Var) {
    }

    @Override // xg0
    public final void p(Canvas canvas, am1 am1Var) {
    }
}
