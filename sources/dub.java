// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ttb b;

    public /* synthetic */ dub(ttb ttbVar, byte b) {
        this.a = b;
        this.b = ttbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ttb ttbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                kub kubVar = ttbVar.b;
                nu9 nu9Var = kubVar.x1;
                if (nu9Var != null) {
                    nu9Var.b();
                    kubVar.w.removeView(kubVar.x1);
                }
                kubVar.x1 = null;
                kubVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                nu9 nu9Var2 = ttbVar.b.x1;
                if (nu9Var2 != null) {
                    nu9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
