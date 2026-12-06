// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cuc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ duc b;

    public /* synthetic */ cuc(duc ducVar, byte b) {
        this.a = b;
        this.b = ducVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        duc ducVar = this.b;
        switch (b) {
            case 0:
                ducVar.b.setVisibility(8);
                break;
            default:
                ducVar.c.setVisibility(8);
                break;
        }
    }
}
