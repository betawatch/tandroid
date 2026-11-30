// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p79 extends kb9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ w79 e;

    public p79(w79 w79Var) {
        this.e = w79Var;
    }

    public static ValueAnimator c(float f, float f2, yt2 yt2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new p18(yt2Var, (byte) 29));
        duration.addListener(new sb8(runnable, (byte) 26));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w79 w79Var = this.e;
        yf2 yf2Var = w79Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = yf2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = w79Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            yt2 yt2Var = new yt2(this) { // from class: n79
                public final /* synthetic */ p79 b;

                {
                    this.b = this;
                }

                @Override // yt2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    p79 p79Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            w79 w79Var2 = p79Var.e;
                            Paint paint = w79Var2.h;
                            float floatValue = f3.floatValue();
                            w79Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            w79Var2.invalidate();
                            break;
                        default:
                            w79 w79Var3 = p79Var.e;
                            Paint paint2 = w79Var3.n;
                            float floatValue2 = f3.floatValue();
                            w79Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            w79Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, yt2Var, new Runnable(this) { // from class: o79
                public final /* synthetic */ p79 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    p79 p79Var = this.b;
                    switch (b2) {
                        case 0:
                            p79Var.c = null;
                            break;
                        default:
                            p79Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = yf2Var.M0() != w79Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(w79Var.s, z2 ? 1.0f : 0.0f, new yt2(this) { // from class: n79
                public final /* synthetic */ p79 b;

                {
                    this.b = this;
                }

                @Override // yt2
                public final void accept(Object obj) {
                    byte b2 = b;
                    p79 p79Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            w79 w79Var2 = p79Var.e;
                            Paint paint = w79Var2.h;
                            float floatValue = f3.floatValue();
                            w79Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            w79Var2.invalidate();
                            break;
                        default:
                            w79 w79Var3 = p79Var.e;
                            Paint paint2 = w79Var3.n;
                            float floatValue2 = f3.floatValue();
                            w79Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            w79Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: o79
                public final /* synthetic */ p79 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    p79 p79Var = this.b;
                    switch (b2) {
                        case 0:
                            p79Var.c = null;
                            break;
                        default:
                            p79Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
