// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ggd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ mgd a;
    public final /* synthetic */ bhd b;
    public final /* synthetic */ bhd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public ggd(mgd mgdVar, bhd bhdVar, bhd bhdVar2, int i, View view) {
        this.a = mgdVar;
        this.b = bhdVar;
        this.c = bhdVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        mgd mgdVar = this.a;
        lgd lgdVar = mgdVar.a;
        lgdVar.d(animatedFraction);
        float b = lgdVar.b();
        PathInterpolator pathInterpolator = igd.e;
        int i = Build.VERSION.SDK_INT;
        bhd bhdVar = this.b;
        rgd qgdVar = i >= 34 ? new qgd(bhdVar) : i >= 30 ? new pgd(bhdVar) : i >= 29 ? new ogd(bhdVar) : new ngd(bhdVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            ygd ygdVar = bhdVar.a;
            if (i3 == 0) {
                qgdVar.c(i2, ygdVar.f(i2));
            } else {
                hx5 f = ygdVar.f(i2);
                hx5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                qgdVar.c(i2, bhd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        igd.g(this.e, qgdVar.b(), Collections.singletonList(mgdVar));
    }
}
