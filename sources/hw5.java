// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ mp8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ fj9 e;
    public final /* synthetic */ iw5 f;

    public hw5(iw5 iw5Var, mp8 mp8Var, float f, e21 e21Var, boolean z, fj9 fj9Var) {
        this.f = iw5Var;
        this.a = mp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = fj9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kj9 kj9Var;
        iw5 iw5Var = this.f;
        iw5Var.x = null;
        w98 w98Var = new w98(new mp8[]{this.a});
        lj9 lj9Var = iw5Var.a;
        int currentColor = lj9Var.getCurrentColor();
        float f = this.b * 1.0f;
        w98Var.c = currentColor;
        w98Var.d = f;
        e21 e21Var = this.c;
        w98Var.e = e21Var;
        e21Var.getClass();
        int currentColor2 = e21Var instanceof a21 ? -1 : lj9Var.getCurrentColor();
        y58 painting = lj9Var.getPainting();
        boolean z = this.d;
        painting.c(w98Var, currentColor2, z, null);
        if (z && (kj9Var = lj9Var.a) != null) {
            kj9Var.Y();
        }
        fj9 fj9Var = this.e;
        if (fj9Var != null) {
            fj9Var.run();
        }
    }
}
