// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class gvb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wub b;

    public /* synthetic */ gvb(wub wubVar, byte b) {
        this.a = b;
        this.b = wubVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wub wubVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nvb nvbVar = wubVar.b;
                ev9 ev9Var = nvbVar.x1;
                if (ev9Var != null) {
                    ev9Var.b();
                    nvbVar.w.removeView(nvbVar.x1);
                }
                nvbVar.x1 = null;
                nvbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                ev9 ev9Var2 = wubVar.b.x1;
                if (ev9Var2 != null) {
                    ev9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
