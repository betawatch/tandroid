// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dl3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ xl3 d;

    public dl3(xl3 xl3Var, float f, boolean z, float f2) {
        this.d = xl3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int T1 = (int) ul.T1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = T1 - this.a;
        this.a = T1;
        xl3 xl3Var = this.d;
        xl3Var.f0[0].a.scrollBy(0, i);
        View view = xl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
