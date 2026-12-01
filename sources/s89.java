// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s89 extends oc9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ y89 e;

    public s89(y89 y89Var) {
        this.e = y89Var;
    }

    public static ValueAnimator c(float f, float f2, su2 su2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new w79(su2Var, (byte) 3));
        duration.addListener(new ta8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y89 y89Var = this.e;
        rg2 rg2Var = y89Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = rg2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = y89Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            su2 su2Var = new su2(this) { // from class: q89
                public final /* synthetic */ s89 b;

                {
                    this.b = this;
                }

                @Override // su2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    s89 s89Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            y89 y89Var2 = s89Var.e;
                            Paint paint = y89Var2.h;
                            float floatValue = f3.floatValue();
                            y89Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            y89Var2.invalidate();
                            break;
                        default:
                            y89 y89Var3 = s89Var.e;
                            Paint paint2 = y89Var3.n;
                            float floatValue2 = f3.floatValue();
                            y89Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            y89Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, su2Var, new Runnable(this) { // from class: r89
                public final /* synthetic */ s89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    s89 s89Var = this.b;
                    switch (b2) {
                        case 0:
                            s89Var.c = null;
                            break;
                        default:
                            s89Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = rg2Var.M0() != y89Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(y89Var.s, z2 ? 1.0f : 0.0f, new su2(this) { // from class: q89
                public final /* synthetic */ s89 b;

                {
                    this.b = this;
                }

                @Override // su2
                public final void accept(Object obj) {
                    byte b2 = b;
                    s89 s89Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            y89 y89Var2 = s89Var.e;
                            Paint paint = y89Var2.h;
                            float floatValue = f3.floatValue();
                            y89Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            y89Var2.invalidate();
                            break;
                        default:
                            y89 y89Var3 = s89Var.e;
                            Paint paint2 = y89Var3.n;
                            float floatValue2 = f3.floatValue();
                            y89Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            y89Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: r89
                public final /* synthetic */ s89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    s89 s89Var = this.b;
                    switch (b2) {
                        case 0:
                            s89Var.c = null;
                            break;
                        default:
                            s89Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
