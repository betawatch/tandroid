// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s46 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t46 b;
    public final /* synthetic */ u46 c;

    public /* synthetic */ s46(u46 u46Var, t46 t46Var, byte b) {
        this.a = b;
        this.c = u46Var;
        this.b = t46Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u46 u46Var = this.c;
        t46 t46Var = this.b;
        switch (b) {
            case 0:
                t46Var.f = null;
                u46Var.a();
                break;
            default:
                t46Var.f = null;
                u46Var.a();
                break;
        }
    }
}
