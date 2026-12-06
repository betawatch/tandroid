// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class msb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ osb c;

    public /* synthetic */ msb(osb osbVar, int i, byte b) {
        this.a = b;
        this.c = osbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        osb osbVar = this.c;
        switch (b) {
            case 0:
                osbVar.r = 0;
                osbVar.setBackgroundColor(i);
                osbVar.invalidate();
                break;
            default:
                osbVar.setBackgroundColor(i);
                osbVar.r = 0;
                osbVar.invalidate();
                break;
        }
    }
}
