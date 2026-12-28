// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bc1 b;

    public /* synthetic */ tb1(bc1 bc1Var, byte b) {
        this.a = b;
        this.b = bc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        bc1 bc1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = bc1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(bc1Var.d.getCameraSession());
                }
                nm.h3(new tb1(bc1Var, (byte) 5));
                break;
            case 1:
                float f = bc1Var.d0;
                float f2 = bc1Var.S ? 1.0f : 0.0f;
                bc1Var.e0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = bc1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(bc1Var.d0, bc1Var.e0);
                    bc1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new ub1(bc1Var, b3));
                    bc1Var.c0.setDuration((long) (Math.abs(bc1Var.d0 - bc1Var.e0) * 300.0f));
                    bc1Var.c0.setInterpolator(h63.f);
                    bc1Var.c0.start();
                    xxa xxaVar = bc1Var.f0;
                    if (xxaVar != null) {
                        xxaVar.d();
                    }
                    boolean z = bc1Var.S;
                    float f3 = bc1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    xxa xxaVar2 = new xxa(new op4(f3 * 500.0f));
                    bc1Var.f0 = xxaVar2;
                    xxaVar2.b(new vb1(bc1Var, b3));
                    bc1Var.f0.m = new yxa(500.0f);
                    bc1Var.f0.m.a(1.0f);
                    bc1Var.f0.m.b(500.0f);
                    bc1Var.f0.h();
                    break;
                }
                break;
            case 2:
                if (!bc1Var.isFinishing()) {
                    bc1Var.W = null;
                    bc1Var.S = false;
                    bc1Var.i0.run();
                    if (!bc1Var.S) {
                        nm.i3(new tb1(bc1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = bc1Var.d;
                if (cameraView2 != null) {
                    bc1Var.p0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                bc1Var.finishFragment();
                break;
            case 5:
                ac1 ac1Var = bc1Var.R;
                if (ac1Var != null) {
                    ac1Var.D(bc1Var.W);
                }
                bc1Var.finishFragment();
                break;
            case 6:
                bc1Var.l0();
                break;
            case 7:
                bc1Var.Z = new f98((byte) 9);
                Context context = a.b;
                auh auhVar = new auh();
                auhVar.a = 256;
                bc1Var.a0 = new zg0(new sdg(context, auhVar));
                break;
            default:
                if (bc1Var.h.getTag() != null) {
                    bc1Var.h.setTag(null);
                    bc1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(h63.f).start();
                    break;
                }
                break;
        }
    }
}
