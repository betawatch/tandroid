// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r69 extends na9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ x69 e;

    public r69(x69 x69Var) {
        this.e = x69Var;
    }

    public static ValueAnimator c(float f, float f2, uu2 uu2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new o69(uu2Var, (byte) 1));
        duration.addListener(new t88(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x69 x69Var = this.e;
        ug2 ug2Var = x69Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = ug2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = x69Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            uu2 uu2Var = new uu2(this) { // from class: p69
                public final /* synthetic */ r69 b;

                {
                    this.b = this;
                }

                @Override // uu2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    r69 r69Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            x69 x69Var2 = r69Var.e;
                            Paint paint = x69Var2.h;
                            float floatValue = f3.floatValue();
                            x69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            x69Var2.invalidate();
                            break;
                        default:
                            x69 x69Var3 = r69Var.e;
                            Paint paint2 = x69Var3.n;
                            float floatValue2 = f3.floatValue();
                            x69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            x69Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, uu2Var, new Runnable(this) { // from class: q69
                public final /* synthetic */ r69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    r69 r69Var = this.b;
                    switch (b2) {
                        case 0:
                            r69Var.c = null;
                            break;
                        default:
                            r69Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = ug2Var.M0() != x69Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(x69Var.s, z2 ? 1.0f : 0.0f, new uu2(this) { // from class: p69
                public final /* synthetic */ r69 b;

                {
                    this.b = this;
                }

                @Override // uu2
                public final void accept(Object obj) {
                    byte b2 = b;
                    r69 r69Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            x69 x69Var2 = r69Var.e;
                            Paint paint = x69Var2.h;
                            float floatValue = f3.floatValue();
                            x69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            x69Var2.invalidate();
                            break;
                        default:
                            x69 x69Var3 = r69Var.e;
                            Paint paint2 = x69Var3.n;
                            float floatValue2 = f3.floatValue();
                            x69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            x69Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: q69
                public final /* synthetic */ r69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    r69 r69Var = this.b;
                    switch (b2) {
                        case 0:
                            r69Var.c = null;
                            break;
                        default:
                            r69Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
