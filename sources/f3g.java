// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f3g implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ m3g a;
    public final /* synthetic */ b4g b;
    public final /* synthetic */ b4g c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public f3g(m3g m3gVar, b4g b4gVar, b4g b4gVar2, int i, View view) {
        this.a = m3gVar;
        this.b = b4gVar;
        this.c = b4gVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        m3g m3gVar = this.a;
        l3g l3gVar = m3gVar.a;
        l3gVar.d(animatedFraction);
        float b = l3gVar.b();
        PathInterpolator pathInterpolator = h3g.e;
        int i = Build.VERSION.SDK_INT;
        b4g b4gVar = this.b;
        r3g q3gVar = i >= 34 ? new q3g(b4gVar) : i >= 30 ? new p3g(b4gVar) : i >= 29 ? new o3g(b4gVar) : new n3g(b4gVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            y3g y3gVar = b4gVar.a;
            if (i3 == 0) {
                q3gVar.c(i2, y3gVar.f(i2));
            } else {
                ex5 f = y3gVar.f(i2);
                ex5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                q3gVar.c(i2, b4g.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        h3g.g(this.e, q3gVar.b(), Collections.singletonList(m3gVar));
    }
}
