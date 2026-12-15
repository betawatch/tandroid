// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dd9 extends ug9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ jd9 e;

    public dd9(jd9 jd9Var) {
        this.e = jd9Var;
    }

    public static ValueAnimator c(float f, float f2, fw2 fw2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new e29(fw2Var, (byte) 10));
        duration.addListener(new z09((Object) runnable, (byte) 5));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jd9 jd9Var = this.e;
        wh2 wh2Var = jd9Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = wh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = jd9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            fw2 fw2Var = new fw2(this) { // from class: bd9
                public final /* synthetic */ dd9 b;

                {
                    this.b = this;
                }

                @Override // fw2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    dd9 dd9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            jd9 jd9Var2 = dd9Var.e;
                            Paint paint = jd9Var2.h;
                            float floatValue = f3.floatValue();
                            jd9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            jd9Var2.invalidate();
                            break;
                        default:
                            jd9 jd9Var3 = dd9Var.e;
                            Paint paint2 = jd9Var3.n;
                            float floatValue2 = f3.floatValue();
                            jd9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            jd9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, fw2Var, new Runnable(this) { // from class: cd9
                public final /* synthetic */ dd9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    dd9 dd9Var = this.b;
                    switch (b2) {
                        case 0:
                            dd9Var.c = null;
                            break;
                        default:
                            dd9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = wh2Var.M0() != jd9Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(jd9Var.s, z2 ? 1.0f : 0.0f, new fw2(this) { // from class: bd9
                public final /* synthetic */ dd9 b;

                {
                    this.b = this;
                }

                @Override // fw2
                public final void accept(Object obj) {
                    byte b2 = b;
                    dd9 dd9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            jd9 jd9Var2 = dd9Var.e;
                            Paint paint = jd9Var2.h;
                            float floatValue = f3.floatValue();
                            jd9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            jd9Var2.invalidate();
                            break;
                        default:
                            jd9 jd9Var3 = dd9Var.e;
                            Paint paint2 = jd9Var3.n;
                            float floatValue2 = f3.floatValue();
                            jd9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            jd9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: cd9
                public final /* synthetic */ dd9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    dd9 dd9Var = this.b;
                    switch (b2) {
                        case 0:
                            dd9Var.c = null;
                            break;
                        default:
                            dd9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
