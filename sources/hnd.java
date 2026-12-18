// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hnd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ nnd a;
    public final /* synthetic */ cod b;
    public final /* synthetic */ cod c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public hnd(nnd nndVar, cod codVar, cod codVar2, int i, View view) {
        this.a = nndVar;
        this.b = codVar;
        this.c = codVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        nnd nndVar = this.a;
        mnd mndVar = nndVar.a;
        mndVar.d(animatedFraction);
        float b = mndVar.b();
        PathInterpolator pathInterpolator = jnd.e;
        int i = Build.VERSION.SDK_INT;
        cod codVar = this.b;
        snd rndVar = i >= 34 ? new rnd(codVar) : i >= 30 ? new qnd(codVar) : i >= 29 ? new pnd(codVar) : new ond(codVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            znd zndVar = codVar.a;
            if (i3 == 0) {
                rndVar.c(i2, zndVar.f(i2));
            } else {
                u16 f = zndVar.f(i2);
                u16 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                rndVar.c(i2, cod.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        jnd.g(this.e, rndVar.b(), Collections.singletonList(nndVar));
    }
}
