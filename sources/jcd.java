// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jcd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ pcd a;
    public final /* synthetic */ edd b;
    public final /* synthetic */ edd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public jcd(pcd pcdVar, edd eddVar, edd eddVar2, int i, View view) {
        this.a = pcdVar;
        this.b = eddVar;
        this.c = eddVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        pcd pcdVar = this.a;
        ocd ocdVar = pcdVar.a;
        ocdVar.d(animatedFraction);
        float b = ocdVar.b();
        PathInterpolator pathInterpolator = lcd.e;
        int i = Build.VERSION.SDK_INT;
        edd eddVar = this.b;
        ucd tcdVar = i >= 34 ? new tcd(eddVar) : i >= 30 ? new scd(eddVar) : i >= 29 ? new rcd(eddVar) : new qcd(eddVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            bdd bddVar = eddVar.a;
            if (i3 == 0) {
                tcdVar.c(i2, bddVar.f(i2));
            } else {
                sw5 f = bddVar.f(i2);
                sw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                tcdVar.c(i2, edd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        lcd.g(this.e, tcdVar.b(), Collections.singletonList(pcdVar));
    }
}
