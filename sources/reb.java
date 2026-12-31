// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class reb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ teb b;

    public /* synthetic */ reb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                efb efbVar = tebVar.m0;
                efbVar.b0 = 0.0f;
                efbVar.V();
                break;
            default:
                efb efbVar2 = tebVar.m0;
                efbVar2.a0 = 0.0f;
                efbVar2.d0 = 0.0f;
                efbVar2.V();
                break;
        }
    }
}
