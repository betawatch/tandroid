// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o9b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g9b b;

    public /* synthetic */ o9b(g9b g9bVar, byte b) {
        this.a = b;
        this.b = g9bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g9b g9bVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                v9b v9bVar = g9bVar.b;
                ef9 ef9Var = v9bVar.x1;
                if (ef9Var != null) {
                    ef9Var.b();
                    v9bVar.w.removeView(v9bVar.x1);
                }
                v9bVar.x1 = null;
                v9bVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                ef9 ef9Var2 = g9bVar.b.x1;
                if (ef9Var2 != null) {
                    ef9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
