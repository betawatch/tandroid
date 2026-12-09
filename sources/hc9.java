// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hc9 extends yf9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ nc9 e;

    public hc9(nc9 nc9Var) {
        this.e = nc9Var;
    }

    public static ValueAnimator c(float f, float f2, vv2 vv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new f09(vv2Var, (byte) 11));
        duration.addListener(new h39((Object) runnable, (byte) 4));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nc9 nc9Var = this.e;
        nh2 nh2Var = nc9Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = nh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = nc9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            vv2 vv2Var = new vv2(this) { // from class: fc9
                public final /* synthetic */ hc9 b;

                {
                    this.b = this;
                }

                @Override // vv2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    hc9 hc9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            nc9 nc9Var2 = hc9Var.e;
                            Paint paint = nc9Var2.h;
                            float floatValue = f3.floatValue();
                            nc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            nc9Var2.invalidate();
                            break;
                        default:
                            nc9 nc9Var3 = hc9Var.e;
                            Paint paint2 = nc9Var3.n;
                            float floatValue2 = f3.floatValue();
                            nc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            nc9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, vv2Var, new Runnable(this) { // from class: gc9
                public final /* synthetic */ hc9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    hc9 hc9Var = this.b;
                    switch (b2) {
                        case 0:
                            hc9Var.c = null;
                            break;
                        default:
                            hc9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = nh2Var.M0() != nc9Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(nc9Var.s, z2 ? 1.0f : 0.0f, new vv2(this) { // from class: fc9
                public final /* synthetic */ hc9 b;

                {
                    this.b = this;
                }

                @Override // vv2
                public final void accept(Object obj) {
                    byte b2 = b;
                    hc9 hc9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            nc9 nc9Var2 = hc9Var.e;
                            Paint paint = nc9Var2.h;
                            float floatValue = f3.floatValue();
                            nc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            nc9Var2.invalidate();
                            break;
                        default:
                            nc9 nc9Var3 = hc9Var.e;
                            Paint paint2 = nc9Var3.n;
                            float floatValue2 = f3.floatValue();
                            nc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            nc9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: gc9
                public final /* synthetic */ hc9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    hc9 hc9Var = this.b;
                    switch (b2) {
                        case 0:
                            hc9Var.c = null;
                            break;
                        default:
                            hc9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
