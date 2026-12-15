// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ed9 extends vg9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ kd9 e;

    public ed9(kd9 kd9Var) {
        this.e = kd9Var;
    }

    public static ValueAnimator c(float f, float f2, fw2 fw2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new f29(fw2Var, (byte) 10));
        duration.addListener(new a19((Object) runnable, (byte) 5));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kd9 kd9Var = this.e;
        wh2 wh2Var = kd9Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = wh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = kd9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            fw2 fw2Var = new fw2(this) { // from class: cd9
                public final /* synthetic */ ed9 b;

                {
                    this.b = this;
                }

                @Override // fw2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    ed9 ed9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            kd9 kd9Var2 = ed9Var.e;
                            Paint paint = kd9Var2.h;
                            float floatValue = f3.floatValue();
                            kd9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            kd9Var2.invalidate();
                            break;
                        default:
                            kd9 kd9Var3 = ed9Var.e;
                            Paint paint2 = kd9Var3.n;
                            float floatValue2 = f3.floatValue();
                            kd9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            kd9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, fw2Var, new Runnable(this) { // from class: dd9
                public final /* synthetic */ ed9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    ed9 ed9Var = this.b;
                    switch (b2) {
                        case 0:
                            ed9Var.c = null;
                            break;
                        default:
                            ed9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = wh2Var.M0() != kd9Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(kd9Var.s, z2 ? 1.0f : 0.0f, new fw2(this) { // from class: cd9
                public final /* synthetic */ ed9 b;

                {
                    this.b = this;
                }

                @Override // fw2
                public final void accept(Object obj) {
                    byte b2 = b;
                    ed9 ed9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            kd9 kd9Var2 = ed9Var.e;
                            Paint paint = kd9Var2.h;
                            float floatValue = f3.floatValue();
                            kd9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            kd9Var2.invalidate();
                            break;
                        default:
                            kd9 kd9Var3 = ed9Var.e;
                            Paint paint2 = kd9Var3.n;
                            float floatValue2 = f3.floatValue();
                            kd9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            kd9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: dd9
                public final /* synthetic */ ed9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    ed9 ed9Var = this.b;
                    switch (b2) {
                        case 0:
                            ed9Var.c = null;
                            break;
                        default:
                            ed9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
