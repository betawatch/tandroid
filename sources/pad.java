// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pad implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ vad a;
    public final /* synthetic */ kbd b;
    public final /* synthetic */ kbd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public pad(vad vadVar, kbd kbdVar, kbd kbdVar2, int i, View view) {
        this.a = vadVar;
        this.b = kbdVar;
        this.c = kbdVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        vad vadVar = this.a;
        uad uadVar = vadVar.a;
        uadVar.d(animatedFraction);
        float b = uadVar.b();
        PathInterpolator pathInterpolator = rad.e;
        int i = Build.VERSION.SDK_INT;
        kbd kbdVar = this.b;
        abd zadVar = i >= 34 ? new zad(kbdVar) : i >= 30 ? new yad(kbdVar) : i >= 29 ? new xad(kbdVar) : new wad(kbdVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            hbd hbdVar = kbdVar.a;
            if (i3 == 0) {
                zadVar.c(i2, hbdVar.f(i2));
            } else {
                xv5 f = hbdVar.f(i2);
                xv5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                zadVar.c(i2, kbd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        rad.g(this.e, zadVar.b(), Collections.singletonList(vadVar));
    }
}
