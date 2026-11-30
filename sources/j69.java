// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j69 extends da9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ q69 e;

    public j69(q69 q69Var) {
        this.e = q69Var;
    }

    public static ValueAnimator c(float f, float f2, yt2 yt2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new i08(yt2Var, (byte) 29));
        duration.addListener(new la8(runnable, (byte) 26));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        q69 q69Var = this.e;
        xf2 xf2Var = q69Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = xf2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = q69Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            yt2 yt2Var = new yt2(this) { // from class: h69
                public final /* synthetic */ j69 b;

                {
                    this.b = this;
                }

                @Override // yt2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    j69 j69Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            q69 q69Var2 = j69Var.e;
                            Paint paint = q69Var2.h;
                            float floatValue = f3.floatValue();
                            q69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            q69Var2.invalidate();
                            break;
                        default:
                            q69 q69Var3 = j69Var.e;
                            Paint paint2 = q69Var3.n;
                            float floatValue2 = f3.floatValue();
                            q69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            q69Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, yt2Var, new Runnable(this) { // from class: i69
                public final /* synthetic */ j69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    j69 j69Var = this.b;
                    switch (b2) {
                        case 0:
                            j69Var.c = null;
                            break;
                        default:
                            j69Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = xf2Var.M0() != q69Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(q69Var.s, z2 ? 1.0f : 0.0f, new yt2(this) { // from class: h69
                public final /* synthetic */ j69 b;

                {
                    this.b = this;
                }

                @Override // yt2
                public final void accept(Object obj) {
                    byte b2 = b;
                    j69 j69Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            q69 q69Var2 = j69Var.e;
                            Paint paint = q69Var2.h;
                            float floatValue = f3.floatValue();
                            q69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            q69Var2.invalidate();
                            break;
                        default:
                            q69 q69Var3 = j69Var.e;
                            Paint paint2 = q69Var3.n;
                            float floatValue2 = f3.floatValue();
                            q69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            q69Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: i69
                public final /* synthetic */ j69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    j69 j69Var = this.b;
                    switch (b2) {
                        case 0:
                            j69Var.c = null;
                            break;
                        default:
                            j69Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
