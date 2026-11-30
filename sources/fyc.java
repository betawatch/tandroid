// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class fyc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fyc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jyc jycVar = (jyc) obj;
                jycVar.n = null;
                jycVar.d.setVisibility(jycVar.x ? 4 : 0);
                jycVar.f.setVisibility(jycVar.y ? 0 : 4);
                break;
            case 1:
                ((w2d) obj).f0 = null;
                break;
            case 2:
                ((x3d) ((su) obj).b).c.setVisibility(4);
                break;
            default:
                ((g8d) obj).L = null;
                break;
        }
    }
}
