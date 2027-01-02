// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class i8b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ i8b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.g1.m();
                break;
            default:
                e9bVar.n0();
                break;
        }
    }
}
