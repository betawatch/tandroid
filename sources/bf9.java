// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bf9 extends si9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ hf9 e;

    public bf9(hf9 hf9Var) {
        this.e = hf9Var;
    }

    public static ValueAnimator c(float f, float f2, dw2 dw2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new s39(dw2Var, (byte) 10));
        duration.addListener(new o29((Object) runnable, (byte) 5));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        hf9 hf9Var = this.e;
        wh2 wh2Var = hf9Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = wh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = hf9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            dw2 dw2Var = new dw2(this) { // from class: ze9
                public final /* synthetic */ bf9 b;

                {
                    this.b = this;
                }

                @Override // dw2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    bf9 bf9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            hf9 hf9Var2 = bf9Var.e;
                            Paint paint = hf9Var2.h;
                            float floatValue = f3.floatValue();
                            hf9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hf9Var2.invalidate();
                            break;
                        default:
                            hf9 hf9Var3 = bf9Var.e;
                            Paint paint2 = hf9Var3.n;
                            float floatValue2 = f3.floatValue();
                            hf9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hf9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, dw2Var, new Runnable(this) { // from class: af9
                public final /* synthetic */ bf9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    bf9 bf9Var = this.b;
                    switch (b2) {
                        case 0:
                            bf9Var.c = null;
                            break;
                        default:
                            bf9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = wh2Var.M0() != hf9Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(hf9Var.s, z2 ? 1.0f : 0.0f, new dw2(this) { // from class: ze9
                public final /* synthetic */ bf9 b;

                {
                    this.b = this;
                }

                @Override // dw2
                public final void accept(Object obj) {
                    byte b2 = b;
                    bf9 bf9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            hf9 hf9Var2 = bf9Var.e;
                            Paint paint = hf9Var2.h;
                            float floatValue = f3.floatValue();
                            hf9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hf9Var2.invalidate();
                            break;
                        default:
                            hf9 hf9Var3 = bf9Var.e;
                            Paint paint2 = hf9Var3.n;
                            float floatValue2 = f3.floatValue();
                            hf9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hf9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: af9
                public final /* synthetic */ bf9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    bf9 bf9Var = this.b;
                    switch (b2) {
                        case 0:
                            bf9Var.c = null;
                            break;
                        default:
                            bf9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
