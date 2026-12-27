// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class um3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm3 b;

    public /* synthetic */ um3(vm3 vm3Var, byte b) {
        this.a = b;
        this.b = vm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vm3 vm3Var = this.b;
        switch (b) {
            case 0:
                no3 no3Var = vm3Var.f0;
                ValueAnimator valueAnimator = no3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                no3Var.o0 = null;
                break;
            default:
                vm3Var.x = false;
                vm3Var.invalidate();
                break;
        }
    }
}
