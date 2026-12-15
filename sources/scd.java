// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class scd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ycd a;
    public final /* synthetic */ ndd b;
    public final /* synthetic */ ndd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public scd(ycd ycdVar, ndd nddVar, ndd nddVar2, int i, View view) {
        this.a = ycdVar;
        this.b = nddVar;
        this.c = nddVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ycd ycdVar = this.a;
        xcd xcdVar = ycdVar.a;
        xcdVar.d(animatedFraction);
        float b = xcdVar.b();
        PathInterpolator pathInterpolator = ucd.e;
        int i = Build.VERSION.SDK_INT;
        ndd nddVar = this.b;
        ddd cddVar = i >= 34 ? new cdd(nddVar) : i >= 30 ? new bdd(nddVar) : i >= 29 ? new add(nddVar) : new zcd(nddVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            kdd kddVar = nddVar.a;
            if (i3 == 0) {
                cddVar.c(i2, kddVar.f(i2));
            } else {
                uw5 f = kddVar.f(i2);
                uw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                cddVar.c(i2, ndd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ucd.g(this.e, cddVar.b(), Collections.singletonList(ycdVar));
    }
}
