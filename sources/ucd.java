// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ucd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ add a;
    public final /* synthetic */ pdd b;
    public final /* synthetic */ pdd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public ucd(add addVar, pdd pddVar, pdd pddVar2, int i, View view) {
        this.a = addVar;
        this.b = pddVar;
        this.c = pddVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        add addVar = this.a;
        zcd zcdVar = addVar.a;
        zcdVar.d(animatedFraction);
        float b = zcdVar.b();
        PathInterpolator pathInterpolator = wcd.e;
        int i = Build.VERSION.SDK_INT;
        pdd pddVar = this.b;
        fdd eddVar = i >= 34 ? new edd(pddVar) : i >= 30 ? new ddd(pddVar) : i >= 29 ? new cdd(pddVar) : new bdd(pddVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            mdd mddVar = pddVar.a;
            if (i3 == 0) {
                eddVar.c(i2, mddVar.f(i2));
            } else {
                vw5 f = mddVar.f(i2);
                vw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                eddVar.c(i2, pdd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        wcd.g(this.e, eddVar.b(), Collections.singletonList(addVar));
    }
}
