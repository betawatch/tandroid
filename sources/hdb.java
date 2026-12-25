// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hdb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jdb b;

    public /* synthetic */ hdb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jdbVar.o0 = false;
                break;
            case 1:
                jdbVar.o0 = false;
                break;
            case 2:
                jdbVar.T.setVisibility(4);
                break;
            case 3:
                jdbVar.D0 = jdbVar.C0;
                jdbVar.d(jdbVar.f0);
                break;
            default:
                jdbVar.E0 = 1.0f;
                FrameLayout frameLayout = jdbVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(jdbVar.E0);
                jdbVar.invalidate();
                break;
        }
    }
}
