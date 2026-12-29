// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class he9 extends sh9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ ne9 e;

    public he9(ne9 ne9Var) {
        this.e = ne9Var;
    }

    public static ValueAnimator c(float f, float f2, pv2 pv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new h09(pv2Var, (byte) 13));
        duration.addListener(new by8((Object) runnable, (byte) 8));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ne9 ne9Var = this.e;
        jh2 jh2Var = ne9Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = jh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = ne9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            pv2 pv2Var = new pv2(this) { // from class: fe9
                public final /* synthetic */ he9 b;

                {
                    this.b = this;
                }

                @Override // pv2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    he9 he9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            ne9 ne9Var2 = he9Var.e;
                            Paint paint = ne9Var2.h;
                            float floatValue = f3.floatValue();
                            ne9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ne9Var2.invalidate();
                            break;
                        default:
                            ne9 ne9Var3 = he9Var.e;
                            Paint paint2 = ne9Var3.n;
                            float floatValue2 = f3.floatValue();
                            ne9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ne9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, pv2Var, new Runnable(this) { // from class: ge9
                public final /* synthetic */ he9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    he9 he9Var = this.b;
                    switch (b2) {
                        case 0:
                            he9Var.c = null;
                            break;
                        default:
                            he9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = jh2Var.M0() != ne9Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(ne9Var.s, z2 ? 1.0f : 0.0f, new pv2(this) { // from class: fe9
                public final /* synthetic */ he9 b;

                {
                    this.b = this;
                }

                @Override // pv2
                public final void accept(Object obj) {
                    byte b2 = b;
                    he9 he9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            ne9 ne9Var2 = he9Var.e;
                            Paint paint = ne9Var2.h;
                            float floatValue = f3.floatValue();
                            ne9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ne9Var2.invalidate();
                            break;
                        default:
                            ne9 ne9Var3 = he9Var.e;
                            Paint paint2 = ne9Var3.n;
                            float floatValue2 = f3.floatValue();
                            ne9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ne9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: ge9
                public final /* synthetic */ he9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    he9 he9Var = this.b;
                    switch (b2) {
                        case 0:
                            he9Var.c = null;
                            break;
                        default:
                            he9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
