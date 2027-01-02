// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bvf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cvf b;

    public /* synthetic */ bvf(cvf cvfVar, byte b) {
        this.a = b;
        this.b = cvfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cvf cvfVar = this.b;
        switch (b) {
            case 0:
                cvfVar.b.setVisibility(8);
                break;
            default:
                cvfVar.c.setVisibility(8);
                break;
        }
    }
}
