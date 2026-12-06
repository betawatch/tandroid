// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cb9 extends ue9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ ib9 e;

    public cb9(ib9 ib9Var) {
        this.e = ib9Var;
    }

    public static ValueAnimator c(float f, float f2, pv2 pv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new n49(pv2Var, (byte) 7));
        duration.addListener(new g59((Object) runnable, (byte) 2));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ib9 ib9Var = this.e;
        jh2 jh2Var = ib9Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = jh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = ib9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            pv2 pv2Var = new pv2(this) { // from class: ab9
                public final /* synthetic */ cb9 b;

                {
                    this.b = this;
                }

                @Override // pv2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    cb9 cb9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            ib9 ib9Var2 = cb9Var.e;
                            Paint paint = ib9Var2.h;
                            float floatValue = f3.floatValue();
                            ib9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ib9Var2.invalidate();
                            break;
                        default:
                            ib9 ib9Var3 = cb9Var.e;
                            Paint paint2 = ib9Var3.n;
                            float floatValue2 = f3.floatValue();
                            ib9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ib9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, pv2Var, new Runnable(this) { // from class: bb9
                public final /* synthetic */ cb9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    cb9 cb9Var = this.b;
                    switch (b2) {
                        case 0:
                            cb9Var.c = null;
                            break;
                        default:
                            cb9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = jh2Var.M0() != ib9Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(ib9Var.s, z2 ? 1.0f : 0.0f, new pv2(this) { // from class: ab9
                public final /* synthetic */ cb9 b;

                {
                    this.b = this;
                }

                @Override // pv2
                public final void accept(Object obj) {
                    byte b2 = b;
                    cb9 cb9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            ib9 ib9Var2 = cb9Var.e;
                            Paint paint = ib9Var2.h;
                            float floatValue = f3.floatValue();
                            ib9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ib9Var2.invalidate();
                            break;
                        default:
                            ib9 ib9Var3 = cb9Var.e;
                            Paint paint2 = ib9Var3.n;
                            float floatValue2 = f3.floatValue();
                            ib9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ib9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: bb9
                public final /* synthetic */ cb9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    cb9 cb9Var = this.b;
                    switch (b2) {
                        case 0:
                            cb9Var.c = null;
                            break;
                        default:
                            cb9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
