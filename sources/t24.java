// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t24 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w44 c;

    public /* synthetic */ t24(w44 w44Var, boolean z, byte b) {
        this.a = b;
        this.c = w44Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w44 w44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w44Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    w44Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
