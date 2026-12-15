// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gd9 extends xg9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ md9 e;

    public gd9(md9 md9Var) {
        this.e = md9Var;
    }

    public static ValueAnimator c(float f, float f2, fw2 fw2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new h29(fw2Var, (byte) 10));
        duration.addListener(new c19((Object) runnable, (byte) 5));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        md9 md9Var = this.e;
        wh2 wh2Var = md9Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = wh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = md9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            fw2 fw2Var = new fw2(this) { // from class: ed9
                public final /* synthetic */ gd9 b;

                {
                    this.b = this;
                }

                @Override // fw2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    gd9 gd9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            md9 md9Var2 = gd9Var.e;
                            Paint paint = md9Var2.h;
                            float floatValue = f3.floatValue();
                            md9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            md9Var2.invalidate();
                            break;
                        default:
                            md9 md9Var3 = gd9Var.e;
                            Paint paint2 = md9Var3.n;
                            float floatValue2 = f3.floatValue();
                            md9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            md9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, fw2Var, new Runnable(this) { // from class: fd9
                public final /* synthetic */ gd9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    gd9 gd9Var = this.b;
                    switch (b2) {
                        case 0:
                            gd9Var.c = null;
                            break;
                        default:
                            gd9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = wh2Var.M0() != md9Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(md9Var.s, z2 ? 1.0f : 0.0f, new fw2(this) { // from class: ed9
                public final /* synthetic */ gd9 b;

                {
                    this.b = this;
                }

                @Override // fw2
                public final void accept(Object obj) {
                    byte b2 = b;
                    gd9 gd9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            md9 md9Var2 = gd9Var.e;
                            Paint paint = md9Var2.h;
                            float floatValue = f3.floatValue();
                            md9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            md9Var2.invalidate();
                            break;
                        default:
                            md9 md9Var3 = gd9Var.e;
                            Paint paint2 = md9Var3.n;
                            float floatValue2 = f3.floatValue();
                            md9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            md9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: fd9
                public final /* synthetic */ gd9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    gd9 gd9Var = this.b;
                    switch (b2) {
                        case 0:
                            gd9Var.c = null;
                            break;
                        default:
                            gd9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
