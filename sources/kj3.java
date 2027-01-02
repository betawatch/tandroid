// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kj3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ dk3 d;

    public kj3(dk3 dk3Var, float f, boolean z, float f2) {
        this.d = dk3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int V1 = (int) pm.V1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = V1 - this.a;
        this.a = V1;
        dk3 dk3Var = this.d;
        dk3Var.i0[0].a.scrollBy(0, i);
        View view = dk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
