// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class i8d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ o8d a;
    public final /* synthetic */ d9d b;
    public final /* synthetic */ d9d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public i8d(o8d o8dVar, d9d d9dVar, d9d d9dVar2, int i, View view) {
        this.a = o8dVar;
        this.b = d9dVar;
        this.c = d9dVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        o8d o8dVar = this.a;
        n8d n8dVar = o8dVar.a;
        n8dVar.d(animatedFraction);
        float b = n8dVar.b();
        PathInterpolator pathInterpolator = k8d.e;
        int i = Build.VERSION.SDK_INT;
        d9d d9dVar = this.b;
        t8d s8dVar = i >= 34 ? new s8d(d9dVar) : i >= 30 ? new r8d(d9dVar) : i >= 29 ? new q8d(d9dVar) : new p8d(d9dVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            a9d a9dVar = d9dVar.a;
            if (i3 == 0) {
                s8dVar.c(i2, a9dVar.f(i2));
            } else {
                gu5 f = a9dVar.f(i2);
                gu5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                s8dVar.c(i2, d9d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        k8d.g(this.e, s8dVar.b(), Collections.singletonList(o8dVar));
    }
}
