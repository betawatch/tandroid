// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f6d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ l6d a;
    public final /* synthetic */ a7d b;
    public final /* synthetic */ a7d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public f6d(l6d l6dVar, a7d a7dVar, a7d a7dVar2, int i, View view) {
        this.a = l6dVar;
        this.b = a7dVar;
        this.c = a7dVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        l6d l6dVar = this.a;
        k6d k6dVar = l6dVar.a;
        k6dVar.d(animatedFraction);
        float b = k6dVar.b();
        PathInterpolator pathInterpolator = h6d.e;
        int i = Build.VERSION.SDK_INT;
        a7d a7dVar = this.b;
        q6d p6dVar = i >= 34 ? new p6d(a7dVar) : i >= 30 ? new o6d(a7dVar) : i >= 29 ? new n6d(a7dVar) : new m6d(a7dVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            x6d x6dVar = a7dVar.a;
            if (i3 == 0) {
                p6dVar.c(i2, x6dVar.f(i2));
            } else {
                os5 f = x6dVar.f(i2);
                os5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                p6dVar.c(i2, a7d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        h6d.g(this.e, p6dVar.b(), Collections.singletonList(l6dVar));
    }
}
