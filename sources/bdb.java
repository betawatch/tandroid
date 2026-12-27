// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bdb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ddb b;

    public /* synthetic */ bdb(ddb ddbVar, byte b) {
        this.a = b;
        this.b = ddbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ddb ddbVar = this.b;
        switch (b) {
            case 0:
                ddbVar.o0 = false;
                break;
            case 1:
                ddbVar.o0 = false;
                break;
            case 2:
                ddbVar.T.setVisibility(4);
                break;
            case 3:
                ddbVar.D0 = ddbVar.C0;
                ddbVar.d(ddbVar.f0);
                break;
            default:
                ddbVar.E0 = 1.0f;
                FrameLayout frameLayout = ddbVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(ddbVar.E0);
                ddbVar.invalidate();
                break;
        }
    }
}
