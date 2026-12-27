// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qk9 extends go9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ wk9 e;

    public qk9(wk9 wk9Var) {
        this.e = wk9Var;
    }

    public static ValueAnimator c(float f, float f2, fy2 fy2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new e69(fy2Var, (byte) 13));
        duration.addListener(new f49((Object) runnable, (byte) 7));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wk9 wk9Var = this.e;
        tj2 tj2Var = wk9Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = tj2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = wk9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            fy2 fy2Var = new fy2(this) { // from class: ok9
                public final /* synthetic */ qk9 b;

                {
                    this.b = this;
                }

                @Override // fy2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    qk9 qk9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            wk9 wk9Var2 = qk9Var.e;
                            Paint paint = wk9Var2.h;
                            float floatValue = f3.floatValue();
                            wk9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            wk9Var2.invalidate();
                            break;
                        default:
                            wk9 wk9Var3 = qk9Var.e;
                            Paint paint2 = wk9Var3.n;
                            float floatValue2 = f3.floatValue();
                            wk9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            wk9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, fy2Var, new Runnable(this) { // from class: pk9
                public final /* synthetic */ qk9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    qk9 qk9Var = this.b;
                    switch (b2) {
                        case 0:
                            qk9Var.c = null;
                            break;
                        default:
                            qk9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = tj2Var.M0() != wk9Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(wk9Var.s, z2 ? 1.0f : 0.0f, new fy2(this) { // from class: ok9
                public final /* synthetic */ qk9 b;

                {
                    this.b = this;
                }

                @Override // fy2
                public final void accept(Object obj) {
                    byte b2 = b;
                    qk9 qk9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            wk9 wk9Var2 = qk9Var.e;
                            Paint paint = wk9Var2.h;
                            float floatValue = f3.floatValue();
                            wk9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            wk9Var2.invalidate();
                            break;
                        default:
                            wk9 wk9Var3 = qk9Var.e;
                            Paint paint2 = wk9Var3.n;
                            float floatValue2 = f3.floatValue();
                            wk9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            wk9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: pk9
                public final /* synthetic */ qk9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    qk9 qk9Var = this.b;
                    switch (b2) {
                        case 0:
                            qk9Var.c = null;
                            break;
                        default:
                            qk9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
