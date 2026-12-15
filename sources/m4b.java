// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m4b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ m4b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.l0 = false;
                break;
            case 1:
                p4bVar.l0 = false;
                break;
            case 2:
                p4bVar.Q.setVisibility(4);
                break;
            case 3:
                p4bVar.A0 = p4bVar.z0;
                p4bVar.d(p4bVar.c0);
                break;
            default:
                p4bVar.B0 = 1.0f;
                FrameLayout frameLayout = p4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(p4bVar.B0);
                p4bVar.invalidate();
                break;
        }
    }
}
