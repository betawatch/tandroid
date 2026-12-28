// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pc9 extends ag9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ vc9 e;

    public pc9(vc9 vc9Var) {
        this.e = vc9Var;
    }

    public static ValueAnimator c(float f, float f2, ov2 ov2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new py8(ov2Var, (byte) 13));
        duration.addListener(new kw8((Object) runnable, (byte) 8));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vc9 vc9Var = this.e;
        ih2 ih2Var = vc9Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = ih2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = vc9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            ov2 ov2Var = new ov2(this) { // from class: nc9
                public final /* synthetic */ pc9 b;

                {
                    this.b = this;
                }

                @Override // ov2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    pc9 pc9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            vc9 vc9Var2 = pc9Var.e;
                            Paint paint = vc9Var2.h;
                            float floatValue = f3.floatValue();
                            vc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vc9Var2.invalidate();
                            break;
                        default:
                            vc9 vc9Var3 = pc9Var.e;
                            Paint paint2 = vc9Var3.n;
                            float floatValue2 = f3.floatValue();
                            vc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vc9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, ov2Var, new Runnable(this) { // from class: oc9
                public final /* synthetic */ pc9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    pc9 pc9Var = this.b;
                    switch (b2) {
                        case 0:
                            pc9Var.c = null;
                            break;
                        default:
                            pc9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = ih2Var.M0() != vc9Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(vc9Var.s, z2 ? 1.0f : 0.0f, new ov2(this) { // from class: nc9
                public final /* synthetic */ pc9 b;

                {
                    this.b = this;
                }

                @Override // ov2
                public final void accept(Object obj) {
                    byte b2 = b;
                    pc9 pc9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            vc9 vc9Var2 = pc9Var.e;
                            Paint paint = vc9Var2.h;
                            float floatValue = f3.floatValue();
                            vc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vc9Var2.invalidate();
                            break;
                        default:
                            vc9 vc9Var3 = pc9Var.e;
                            Paint paint2 = vc9Var3.n;
                            float floatValue2 = f3.floatValue();
                            vc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vc9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: oc9
                public final /* synthetic */ pc9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    pc9 pc9Var = this.b;
                    switch (b2) {
                        case 0:
                            pc9Var.c = null;
                            break;
                        default:
                            pc9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
