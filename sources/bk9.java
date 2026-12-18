// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bk9 extends sn9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ hk9 e;

    public bk9(hk9 hk9Var) {
        this.e = hk9Var;
    }

    public static ValueAnimator c(float f, float f2, lx2 lx2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new v79(lx2Var, (byte) 11));
        duration.addListener(new t79((Object) runnable, (byte) 5));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        hk9 hk9Var = this.e;
        zi2 zi2Var = hk9Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = zi2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = hk9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            lx2 lx2Var = new lx2(this) { // from class: zj9
                public final /* synthetic */ bk9 b;

                {
                    this.b = this;
                }

                @Override // lx2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    bk9 bk9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            hk9 hk9Var2 = bk9Var.e;
                            Paint paint = hk9Var2.h;
                            float floatValue = f3.floatValue();
                            hk9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hk9Var2.invalidate();
                            break;
                        default:
                            hk9 hk9Var3 = bk9Var.e;
                            Paint paint2 = hk9Var3.n;
                            float floatValue2 = f3.floatValue();
                            hk9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hk9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, lx2Var, new Runnable(this) { // from class: ak9
                public final /* synthetic */ bk9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    bk9 bk9Var = this.b;
                    switch (b2) {
                        case 0:
                            bk9Var.c = null;
                            break;
                        default:
                            bk9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = zi2Var.M0() != hk9Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(hk9Var.s, z2 ? 1.0f : 0.0f, new lx2(this) { // from class: zj9
                public final /* synthetic */ bk9 b;

                {
                    this.b = this;
                }

                @Override // lx2
                public final void accept(Object obj) {
                    byte b2 = b;
                    bk9 bk9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            hk9 hk9Var2 = bk9Var.e;
                            Paint paint = hk9Var2.h;
                            float floatValue = f3.floatValue();
                            hk9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hk9Var2.invalidate();
                            break;
                        default:
                            hk9 hk9Var3 = bk9Var.e;
                            Paint paint2 = hk9Var3.n;
                            float floatValue2 = f3.floatValue();
                            hk9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hk9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: ak9
                public final /* synthetic */ bk9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    bk9 bk9Var = this.b;
                    switch (b2) {
                        case 0:
                            bk9Var.c = null;
                            break;
                        default:
                            bk9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
