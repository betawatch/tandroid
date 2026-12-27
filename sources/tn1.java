// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tn1 {
    public gi0 a;
    public float b;
    public boolean c;
    public float d;
    public float e;
    public long f;
    public ValueAnimator g;
    public Rect h;
    public Rect i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public rn1[] n;

    public final boolean a(int i, int i2, int i3) {
        rn1 rn1Var;
        Rect rect = this.i;
        Rect rect2 = this.h;
        rn1[] rn1VarArr = this.n;
        if (i3 != 0) {
            if (i3 == 1 && (rn1Var = rn1VarArr[0]) != null && rn1Var.a != 4) {
                if (rect2.contains(i, i2) && rn1VarArr[0].a != 1) {
                    rn1 rn1Var2 = new rn1(this, 1);
                    rn1VarArr[1] = rn1Var2;
                    rn1Var2.c = this.k;
                    rn1Var2.b = i;
                    rn1Var2.a();
                    ValueAnimator valueAnimator = this.g;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        return true;
                    }
                } else if (rect.contains(i, i2) && rn1VarArr[0].a != 2) {
                    rn1 rn1Var3 = new rn1(this, 2);
                    rn1VarArr[1] = rn1Var3;
                    rn1Var3.d = this.l;
                    rn1Var3.b = i;
                    rn1Var3.a();
                    ValueAnimator valueAnimator2 = this.g;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                }
                return true;
            }
            return false;
        }
        if (rect2.contains(i, i2)) {
            rn1 rn1Var4 = rn1VarArr[0];
            if (rn1Var4 != null) {
                rn1VarArr[1] = rn1Var4;
            }
            rn1 rn1Var5 = new rn1(this, 1);
            rn1VarArr[0] = rn1Var5;
            rn1Var5.c = this.k;
            rn1Var5.b = i;
            rn1Var5.a();
            ValueAnimator valueAnimator3 = this.g;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                return true;
            }
        } else if (rect.contains(i, i2)) {
            rn1 rn1Var6 = rn1VarArr[0];
            if (rn1Var6 != null) {
                rn1VarArr[1] = rn1Var6;
            }
            rn1 rn1Var7 = new rn1(this, 2);
            rn1VarArr[0] = rn1Var7;
            rn1Var7.d = this.l;
            rn1Var7.b = i;
            rn1Var7.a();
            ValueAnimator valueAnimator4 = this.g;
            if (valueAnimator4 != null) {
                valueAnimator4.cancel();
                return true;
            }
        } else {
            if (!this.j.contains(i, i2)) {
                if (i2 < rect2.bottom && i2 > rect2.top) {
                    this.c = true;
                    this.d = i;
                    this.e = i2;
                    this.f = System.currentTimeMillis();
                    ValueAnimator valueAnimator5 = this.g;
                    if (valueAnimator5 != null) {
                        if (valueAnimator5.isRunning()) {
                            this.a.a(this.k, this.l, true);
                        }
                        this.g.cancel();
                        return true;
                    }
                }
                return false;
            }
            rn1 rn1Var8 = new rn1(this, 4);
            rn1VarArr[0] = rn1Var8;
            rn1Var8.d = this.l;
            rn1Var8.c = this.k;
            rn1Var8.b = i;
            rn1Var8.a();
            ValueAnimator valueAnimator6 = this.g;
            if (valueAnimator6 != null) {
                valueAnimator6.cancel();
                return true;
            }
        }
        return true;
    }

    public final boolean b(int i, int i2) {
        rn1 rn1Var;
        boolean z;
        if (this.c || (rn1Var = this.n[i2]) == null) {
            return false;
        }
        byte b = rn1Var.a;
        float f = rn1Var.c;
        float f2 = rn1Var.d;
        int i3 = rn1Var.b;
        if (b == 1) {
            float f3 = f - ((i3 - i) / this.b);
            this.k = f3;
            if (f3 < 0.0f) {
                this.k = 0.0f;
                f3 = 0.0f;
            }
            float f4 = this.l;
            float f5 = f4 - f3;
            float f6 = this.m;
            if (f5 < f6) {
                this.k = f4 - f6;
            }
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            float f7 = f2 - ((i3 - i) / this.b);
            this.l = f7;
            if (f7 > 1.0f) {
                this.l = 1.0f;
                f7 = 1.0f;
            }
            float f8 = this.k;
            float f9 = f7 - f8;
            float f10 = this.m;
            if (f9 < f10) {
                this.l = f8 + f10;
            }
            z = true;
        }
        if (b == 4) {
            float f11 = (i3 - i) / this.b;
            float f12 = f - f11;
            this.k = f12;
            float f13 = f2 - f11;
            this.l = f13;
            if (f12 < 0.0f) {
                this.k = 0.0f;
                f13 = f2 - f;
                this.l = f13;
            }
            if (f13 > 1.0f) {
                this.l = 1.0f;
                this.k = 1.0f - (f2 - f);
            }
            z = true;
        }
        if (z) {
            this.a.A(true, false, false);
        }
        return true;
    }

    public final boolean c(int i, MotionEvent motionEvent) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        float f;
        float f2;
        rn1[] rn1VarArr = this.n;
        if (i != 0) {
            rn1 rn1Var = rn1VarArr[1];
            if (rn1Var != null && (valueAnimator = rn1Var.e) != null) {
                valueAnimator.cancel();
            }
            rn1VarArr[1] = null;
            return false;
        }
        if (!this.c) {
            rn1 rn1Var2 = rn1VarArr[0];
            if (rn1Var2 != null && (valueAnimator2 = rn1Var2.e) != null) {
                valueAnimator2.cancel();
            }
            rn1VarArr[0] = null;
            rn1 rn1Var3 = rn1VarArr[1];
            if (rn1Var3 != null) {
                rn1VarArr[0] = rn1Var3;
                rn1VarArr[1] = null;
            }
            return false;
        }
        this.c = false;
        float x = this.d - motionEvent.getX();
        float y = this.e - motionEvent.getY();
        if (motionEvent.getAction() == 1 && System.currentTimeMillis() - this.f < 300) {
            if (Math.sqrt((y * y) + (x * x)) < an.M(10.0f)) {
                float f3 = (this.d - gi0.o1) / this.b;
                float f4 = this.l;
                float f5 = this.k;
                float f6 = f4 - f5;
                float f7 = f6 / 2.0f;
                float f8 = f3 - f7;
                float f9 = f3 + f7;
                if (f8 < 0.0f) {
                    f = f6;
                    f2 = 0.0f;
                } else {
                    if (f9 > 1.0f) {
                        f8 = 1.0f - f6;
                        f = 1.0f;
                    } else {
                        f = f9;
                    }
                    f2 = f8;
                }
                this.g = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.a.a(f2, f, true);
                this.g.addUpdateListener(new tn(this, f5, f2, f4, f, (byte) 1));
                this.g.setInterpolator(gi0.G1);
                this.g.start();
            }
        }
        return true;
    }
}
