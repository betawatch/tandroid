// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ sub(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                gvb gvbVar = uubVar.m0;
                gvbVar.b0 = 0.0f;
                gvbVar.V();
                break;
            default:
                gvb gvbVar2 = uubVar.m0;
                gvbVar2.a0 = 0.0f;
                gvbVar2.d0 = 0.0f;
                gvbVar2.V();
                break;
        }
    }
}
