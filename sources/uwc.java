// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class uwc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ywc ywcVar = (ywc) obj;
                ywcVar.n = null;
                ywcVar.d.setVisibility(ywcVar.x ? 4 : 0);
                ywcVar.f.setVisibility(ywcVar.y ? 0 : 4);
                break;
            case 1:
                ((e1d) obj).f0 = null;
                break;
            case 2:
                ((g2d) ((su) obj).b).c.setVisibility(4);
                break;
            default:
                ((o6d) obj).L = null;
                break;
        }
    }
}
