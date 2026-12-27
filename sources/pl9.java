// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pl9 extends fp9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ vl9 e;

    public pl9(vl9 vl9Var) {
        this.e = vl9Var;
    }

    public static ValueAnimator c(float f, float f2, gy2 gy2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new d79(gy2Var, (byte) 13));
        duration.addListener(new e59((Object) runnable, (byte) 7));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vl9 vl9Var = this.e;
        uj2 uj2Var = vl9Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = uj2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = vl9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            gy2 gy2Var = new gy2(this) { // from class: nl9
                public final /* synthetic */ pl9 b;

                {
                    this.b = this;
                }

                @Override // gy2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    pl9 pl9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            vl9 vl9Var2 = pl9Var.e;
                            Paint paint = vl9Var2.h;
                            float floatValue = f3.floatValue();
                            vl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vl9Var2.invalidate();
                            break;
                        default:
                            vl9 vl9Var3 = pl9Var.e;
                            Paint paint2 = vl9Var3.n;
                            float floatValue2 = f3.floatValue();
                            vl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vl9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, gy2Var, new Runnable(this) { // from class: ol9
                public final /* synthetic */ pl9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    pl9 pl9Var = this.b;
                    switch (b2) {
                        case 0:
                            pl9Var.c = null;
                            break;
                        default:
                            pl9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = uj2Var.M0() != vl9Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(vl9Var.s, z2 ? 1.0f : 0.0f, new gy2(this) { // from class: nl9
                public final /* synthetic */ pl9 b;

                {
                    this.b = this;
                }

                @Override // gy2
                public final void accept(Object obj) {
                    byte b2 = b;
                    pl9 pl9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            vl9 vl9Var2 = pl9Var.e;
                            Paint paint = vl9Var2.h;
                            float floatValue = f3.floatValue();
                            vl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vl9Var2.invalidate();
                            break;
                        default:
                            vl9 vl9Var3 = pl9Var.e;
                            Paint paint2 = vl9Var3.n;
                            float floatValue2 = f3.floatValue();
                            vl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vl9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: ol9
                public final /* synthetic */ pl9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    pl9 pl9Var = this.b;
                    switch (b2) {
                        case 0:
                            pl9Var.c = null;
                            break;
                        default:
                            pl9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
