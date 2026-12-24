// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ewb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvb b;

    public /* synthetic */ ewb(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lwb lwbVar = uvbVar.b;
                ew9 ew9Var = lwbVar.x1;
                if (ew9Var != null) {
                    ew9Var.b();
                    lwbVar.w.removeView(lwbVar.x1);
                }
                lwbVar.x1 = null;
                lwbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                ew9 ew9Var2 = uvbVar.b.x1;
                if (ew9Var2 != null) {
                    ew9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
