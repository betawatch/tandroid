// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m7f implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ s7f a;
    public final /* synthetic */ h8f b;
    public final /* synthetic */ h8f c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public m7f(s7f s7fVar, h8f h8fVar, h8f h8fVar2, int i, View view) {
        this.a = s7fVar;
        this.b = h8fVar;
        this.c = h8fVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        s7f s7fVar = this.a;
        r7f r7fVar = s7fVar.a;
        r7fVar.d(animatedFraction);
        float b = r7fVar.b();
        PathInterpolator pathInterpolator = o7f.e;
        int i = Build.VERSION.SDK_INT;
        h8f h8fVar = this.b;
        x7f w7fVar = i >= 34 ? new w7f(h8fVar) : i >= 30 ? new v7f(h8fVar) : i >= 29 ? new u7f(h8fVar) : new t7f(h8fVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            e8f e8fVar = h8fVar.a;
            if (i3 == 0) {
                w7fVar.c(i2, e8fVar.f(i2));
            } else {
                r26 f = e8fVar.f(i2);
                r26 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                w7fVar.c(i2, h8f.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        o7f.g(this.e, w7fVar.b(), Collections.singletonList(s7fVar));
    }
}
