// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oab extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pab b;

    public /* synthetic */ oab(pab pabVar, byte b) {
        this.a = b;
        this.b = pabVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pab pabVar = this.b;
        switch (b) {
            case 0:
                pabVar.s.setVisibility(8);
                break;
            case 1:
                pabVar.s.setVisibility(8);
                break;
            default:
                pabVar.s.setVisibility(8);
                break;
        }
    }
}
