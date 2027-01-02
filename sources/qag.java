// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qag implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ xag a;
    public final /* synthetic */ mbg b;
    public final /* synthetic */ mbg c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public qag(xag xagVar, mbg mbgVar, mbg mbgVar2, int i, View view) {
        this.a = xagVar;
        this.b = mbgVar;
        this.c = mbgVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        xag xagVar = this.a;
        wag wagVar = xagVar.a;
        wagVar.d(animatedFraction);
        float b = wagVar.b();
        PathInterpolator pathInterpolator = sag.e;
        int i = Build.VERSION.SDK_INT;
        mbg mbgVar = this.b;
        cbg bbgVar = i >= 34 ? new bbg(mbgVar) : i >= 30 ? new abg(mbgVar) : i >= 29 ? new zag(mbgVar) : new yag(mbgVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            jbg jbgVar = mbgVar.a;
            if (i3 == 0) {
                bbgVar.c(i2, jbgVar.f(i2));
            } else {
                wr5 f = jbgVar.f(i2);
                wr5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                bbgVar.c(i2, mbg.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        sag.g(this.e, bbgVar.b(), Collections.singletonList(xagVar));
    }
}
