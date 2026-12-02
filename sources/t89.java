// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class t89 extends pc9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ a99 e;

    public t89(a99 a99Var) {
        this.e = a99Var;
    }

    public static ValueAnimator c(float f, float f2, su2 su2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new x79(su2Var, (byte) 3));
        duration.addListener(new ua8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a99 a99Var = this.e;
        rg2 rg2Var = a99Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = rg2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = a99Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            su2 su2Var = new su2(this) { // from class: r89
                public final /* synthetic */ t89 b;

                {
                    this.b = this;
                }

                @Override // su2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    t89 t89Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            a99 a99Var2 = t89Var.e;
                            Paint paint = a99Var2.h;
                            float floatValue = f3.floatValue();
                            a99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            a99Var2.invalidate();
                            break;
                        default:
                            a99 a99Var3 = t89Var.e;
                            Paint paint2 = a99Var3.n;
                            float floatValue2 = f3.floatValue();
                            a99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            a99Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, su2Var, new Runnable(this) { // from class: s89
                public final /* synthetic */ t89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    t89 t89Var = this.b;
                    switch (b2) {
                        case 0:
                            t89Var.c = null;
                            break;
                        default:
                            t89Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = rg2Var.M0() != a99Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(a99Var.s, z2 ? 1.0f : 0.0f, new su2(this) { // from class: r89
                public final /* synthetic */ t89 b;

                {
                    this.b = this;
                }

                @Override // su2
                public final void accept(Object obj) {
                    byte b2 = b;
                    t89 t89Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            a99 a99Var2 = t89Var.e;
                            Paint paint = a99Var2.h;
                            float floatValue = f3.floatValue();
                            a99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            a99Var2.invalidate();
                            break;
                        default:
                            a99 a99Var3 = t89Var.e;
                            Paint paint2 = a99Var3.n;
                            float floatValue2 = f3.floatValue();
                            a99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            a99Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: s89
                public final /* synthetic */ t89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    t89 t89Var = this.b;
                    switch (b2) {
                        case 0:
                            t89Var.c = null;
                            break;
                        default:
                            t89Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
