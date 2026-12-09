// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nv5 extends AnimatorListenerAdapter {
    public final /* synthetic */ wo8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ mi9 e;
    public final /* synthetic */ ov5 f;

    public nv5(ov5 ov5Var, wo8 wo8Var, float f, e21 e21Var, boolean z, mi9 mi9Var) {
        this.f = ov5Var;
        this.a = wo8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = mi9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ri9 ri9Var;
        ov5 ov5Var = this.f;
        ov5Var.x = null;
        e98 e98Var = new e98(new wo8[]{this.a});
        si9 si9Var = ov5Var.a;
        int currentColor = si9Var.getCurrentColor();
        float f = this.b * 1.0f;
        e98Var.c = currentColor;
        e98Var.d = f;
        e21 e21Var = this.c;
        e98Var.e = e21Var;
        e21Var.getClass();
        int currentColor2 = e21Var instanceof a21 ? -1 : si9Var.getCurrentColor();
        i58 painting = si9Var.getPainting();
        boolean z = this.d;
        painting.c(e98Var, currentColor2, z, null);
        if (z && (ri9Var = si9Var.a) != null) {
            ri9Var.R();
        }
        mi9 mi9Var = this.e;
        if (mi9Var != null) {
            mi9Var.run();
        }
    }
}
