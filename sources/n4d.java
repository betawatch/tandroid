// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class n4d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ t4d a;
    public final /* synthetic */ i5d b;
    public final /* synthetic */ i5d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public n4d(t4d t4dVar, i5d i5dVar, i5d i5dVar2, int i, View view) {
        this.a = t4dVar;
        this.b = i5dVar;
        this.c = i5dVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        t4d t4dVar = this.a;
        s4d s4dVar = t4dVar.a;
        s4dVar.d(animatedFraction);
        float b = s4dVar.b();
        PathInterpolator pathInterpolator = p4d.e;
        int i = Build.VERSION.SDK_INT;
        i5d i5dVar = this.b;
        y4d x4dVar = i >= 34 ? new x4d(i5dVar) : i >= 30 ? new w4d(i5dVar) : i >= 29 ? new v4d(i5dVar) : new u4d(i5dVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            f5d f5dVar = i5dVar.a;
            if (i3 == 0) {
                x4dVar.c(i2, f5dVar.f(i2));
            } else {
                lr5 f = f5dVar.f(i2);
                lr5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                x4dVar.c(i2, i5d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        p4d.g(this.e, x4dVar.b(), Collections.singletonList(t4dVar));
    }
}
