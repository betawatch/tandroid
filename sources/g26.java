// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g26 extends AnimatorListenerAdapter {
    public final /* synthetic */ rx8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ p31 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ tr9 e;
    public final /* synthetic */ h26 f;

    public g26(h26 h26Var, rx8 rx8Var, float f, p31 p31Var, boolean z, tr9 tr9Var) {
        this.f = h26Var;
        this.a = rx8Var;
        this.b = f;
        this.c = p31Var;
        this.d = z;
        this.e = tr9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yr9 yr9Var;
        h26 h26Var = this.f;
        h26Var.x = null;
        ai8 ai8Var = new ai8(new rx8[]{this.a});
        zr9 zr9Var = h26Var.a;
        int currentColor = zr9Var.getCurrentColor();
        float f = this.b * 1.0f;
        ai8Var.c = currentColor;
        ai8Var.d = f;
        p31 p31Var = this.c;
        ai8Var.e = p31Var;
        p31Var.getClass();
        int currentColor2 = p31Var instanceof l31 ? -1 : zr9Var.getCurrentColor();
        ce8 painting = zr9Var.getPainting();
        boolean z = this.d;
        painting.c(ai8Var, currentColor2, z, null);
        if (z && (yr9Var = zr9Var.a) != null) {
            yr9Var.B0();
        }
        tr9 tr9Var = this.e;
        if (tr9Var != null) {
            tr9Var.run();
        }
    }
}
