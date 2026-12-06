// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class pjb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjb b;

    public /* synthetic */ pjb(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                dkb dkbVar = rjbVar.i0;
                dkbVar.Y = 0.0f;
                dkbVar.V();
                break;
            default:
                dkb dkbVar2 = rjbVar.i0;
                dkbVar2.X = 0.0f;
                dkbVar2.a0 = 0.0f;
                dkbVar2.V();
                break;
        }
    }
}
