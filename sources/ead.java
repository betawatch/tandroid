// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ead implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ kad a;
    public final /* synthetic */ zad b;
    public final /* synthetic */ zad c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public ead(kad kadVar, zad zadVar, zad zadVar2, int i, View view) {
        this.a = kadVar;
        this.b = zadVar;
        this.c = zadVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        kad kadVar = this.a;
        jad jadVar = kadVar.a;
        jadVar.d(animatedFraction);
        float b = jadVar.b();
        PathInterpolator pathInterpolator = gad.e;
        int i = Build.VERSION.SDK_INT;
        zad zadVar = this.b;
        pad oadVar = i >= 34 ? new oad(zadVar) : i >= 30 ? new nad(zadVar) : i >= 29 ? new mad(zadVar) : new lad(zadVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            wad wadVar = zadVar.a;
            if (i3 == 0) {
                oadVar.c(i2, wadVar.f(i2));
            } else {
                uu5 f = wadVar.f(i2);
                uu5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                oadVar.c(i2, zad.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        gad.g(this.e, oadVar.b(), Collections.singletonList(kadVar));
    }
}
