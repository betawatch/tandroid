// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class k7d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ q7d a;
    public final /* synthetic */ f8d b;
    public final /* synthetic */ f8d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public k7d(q7d q7dVar, f8d f8dVar, f8d f8dVar2, int i, View view) {
        this.a = q7dVar;
        this.b = f8dVar;
        this.c = f8dVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        q7d q7dVar = this.a;
        p7d p7dVar = q7dVar.a;
        p7dVar.d(animatedFraction);
        float b = p7dVar.b();
        PathInterpolator pathInterpolator = m7d.e;
        int i = Build.VERSION.SDK_INT;
        f8d f8dVar = this.b;
        v7d u7dVar = i >= 34 ? new u7d(f8dVar) : i >= 30 ? new t7d(f8dVar) : i >= 29 ? new s7d(f8dVar) : new r7d(f8dVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            c8d c8dVar = f8dVar.a;
            if (i3 == 0) {
                u7dVar.c(i2, c8dVar.f(i2));
            } else {
                kt5 f = c8dVar.f(i2);
                kt5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                u7dVar.c(i2, f8d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        m7d.g(this.e, u7dVar.b(), Collections.singletonList(q7dVar));
    }
}
