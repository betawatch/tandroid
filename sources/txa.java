// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class txa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxa b;

    public /* synthetic */ txa(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                vxaVar.o0 = false;
                break;
            case 1:
                vxaVar.o0 = false;
                break;
            case 2:
                vxaVar.T.setVisibility(4);
                break;
            case 3:
                vxaVar.D0 = vxaVar.C0;
                vxaVar.d(vxaVar.f0);
                break;
            default:
                vxaVar.E0 = 1.0f;
                FrameLayout frameLayout = vxaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(vxaVar.E0);
                vxaVar.invalidate();
                break;
        }
    }
}
