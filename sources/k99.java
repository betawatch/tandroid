// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k99 extends ed9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ q99 e;

    public k99(q99 q99Var) {
        this.e = q99Var;
    }

    public static ValueAnimator c(float f, float f2, lv2 lv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new o89(lv2Var, (byte) 3));
        duration.addListener(new jb8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        q99 q99Var = this.e;
        eh2 eh2Var = q99Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = eh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = q99Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            lv2 lv2Var = new lv2(this) { // from class: i99
                public final /* synthetic */ k99 b;

                {
                    this.b = this;
                }

                @Override // lv2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    k99 k99Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            q99 q99Var2 = k99Var.e;
                            Paint paint = q99Var2.h;
                            float floatValue = f3.floatValue();
                            q99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            q99Var2.invalidate();
                            break;
                        default:
                            q99 q99Var3 = k99Var.e;
                            Paint paint2 = q99Var3.n;
                            float floatValue2 = f3.floatValue();
                            q99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            q99Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, lv2Var, new Runnable(this) { // from class: j99
                public final /* synthetic */ k99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    k99 k99Var = this.b;
                    switch (b2) {
                        case 0:
                            k99Var.c = null;
                            break;
                        default:
                            k99Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = eh2Var.M0() != q99Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(q99Var.s, z2 ? 1.0f : 0.0f, new lv2(this) { // from class: i99
                public final /* synthetic */ k99 b;

                {
                    this.b = this;
                }

                @Override // lv2
                public final void accept(Object obj) {
                    byte b2 = b;
                    k99 k99Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            q99 q99Var2 = k99Var.e;
                            Paint paint = q99Var2.h;
                            float floatValue = f3.floatValue();
                            q99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            q99Var2.invalidate();
                            break;
                        default:
                            q99 q99Var3 = k99Var.e;
                            Paint paint2 = q99Var3.n;
                            float floatValue2 = f3.floatValue();
                            q99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            q99Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: j99
                public final /* synthetic */ k99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    k99 k99Var = this.b;
                    switch (b2) {
                        case 0:
                            k99Var.c = null;
                            break;
                        default:
                            k99Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
