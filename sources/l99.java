// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class l99 extends fd9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ s99 e;

    public l99(s99 s99Var) {
        this.e = s99Var;
    }

    public static ValueAnimator c(float f, float f2, mv2 mv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new p89(mv2Var, (byte) 3));
        duration.addListener(new kb8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s99 s99Var = this.e;
        fh2 fh2Var = s99Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = fh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = s99Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            mv2 mv2Var = new mv2(this) { // from class: j99
                public final /* synthetic */ l99 b;

                {
                    this.b = this;
                }

                @Override // mv2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    l99 l99Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            s99 s99Var2 = l99Var.e;
                            Paint paint = s99Var2.h;
                            float floatValue = f3.floatValue();
                            s99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            s99Var2.invalidate();
                            break;
                        default:
                            s99 s99Var3 = l99Var.e;
                            Paint paint2 = s99Var3.n;
                            float floatValue2 = f3.floatValue();
                            s99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            s99Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, mv2Var, new Runnable(this) { // from class: k99
                public final /* synthetic */ l99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    l99 l99Var = this.b;
                    switch (b2) {
                        case 0:
                            l99Var.c = null;
                            break;
                        default:
                            l99Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = fh2Var.M0() != s99Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(s99Var.s, z2 ? 1.0f : 0.0f, new mv2(this) { // from class: j99
                public final /* synthetic */ l99 b;

                {
                    this.b = this;
                }

                @Override // mv2
                public final void accept(Object obj) {
                    byte b2 = b;
                    l99 l99Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            s99 s99Var2 = l99Var.e;
                            Paint paint = s99Var2.h;
                            float floatValue = f3.floatValue();
                            s99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            s99Var2.invalidate();
                            break;
                        default:
                            s99 s99Var3 = l99Var.e;
                            Paint paint2 = s99Var3.n;
                            float floatValue2 = f3.floatValue();
                            s99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            s99Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: k99
                public final /* synthetic */ l99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    l99 l99Var = this.b;
                    switch (b2) {
                        case 0:
                            l99Var.c = null;
                            break;
                        default:
                            l99Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
