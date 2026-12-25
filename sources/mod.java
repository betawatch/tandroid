// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mod implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ tod a;
    public final /* synthetic */ ipd b;
    public final /* synthetic */ ipd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public mod(tod todVar, ipd ipdVar, ipd ipdVar2, int i, View view) {
        this.a = todVar;
        this.b = ipdVar;
        this.c = ipdVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        tod todVar = this.a;
        sod sodVar = todVar.a;
        sodVar.d(animatedFraction);
        float b = sodVar.b();
        PathInterpolator pathInterpolator = ood.e;
        int i = Build.VERSION.SDK_INT;
        ipd ipdVar = this.b;
        yod xodVar = i >= 34 ? new xod(ipdVar) : i >= 30 ? new wod(ipdVar) : i >= 29 ? new vod(ipdVar) : new uod(ipdVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            fpd fpdVar = ipdVar.a;
            if (i3 == 0) {
                xodVar.c(i2, fpdVar.f(i2));
            } else {
                x26 f = fpdVar.f(i2);
                x26 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                xodVar.c(i2, ipd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ood.g(this.e, xodVar.b(), Collections.singletonList(todVar));
    }
}
