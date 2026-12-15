// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb1 b;

    public /* synthetic */ rb1(zb1 zb1Var, byte b) {
        this.a = b;
        this.b = zb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        zb1 zb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = zb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(zb1Var.d.getCameraSession());
                }
                bm.f3(new rb1(zb1Var, (byte) 5));
                break;
            case 1:
                float f = zb1Var.a0;
                float f2 = zb1Var.P ? 1.0f : 0.0f;
                zb1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = zb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(zb1Var.a0, zb1Var.b0);
                    zb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new sb1(zb1Var, b3));
                    zb1Var.Z.setDuration((long) (Math.abs(zb1Var.a0 - zb1Var.b0) * 300.0f));
                    zb1Var.Z.setInterpolator(f73.f);
                    zb1Var.Z.start();
                    jza jzaVar = zb1Var.c0;
                    if (jzaVar != null) {
                        jzaVar.d();
                    }
                    boolean z = zb1Var.P;
                    float f3 = zb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    jza jzaVar2 = new jza(new so4(f3 * 500.0f));
                    zb1Var.c0 = jzaVar2;
                    jzaVar2.b(new tb1(zb1Var, b3));
                    zb1Var.c0.m = new kza(500.0f);
                    zb1Var.c0.m.a(1.0f);
                    zb1Var.c0.m.b(500.0f);
                    zb1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!zb1Var.isFinishing()) {
                    zb1Var.T = null;
                    zb1Var.P = false;
                    zb1Var.f0.run();
                    if (!zb1Var.P) {
                        bm.g3(new rb1(zb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = zb1Var.d;
                if (cameraView2 != null) {
                    zb1Var.i0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                zb1Var.finishFragment();
                break;
            case 5:
                yb1 yb1Var = zb1Var.O;
                if (yb1Var != null) {
                    yb1Var.I(zb1Var.T);
                }
                zb1Var.finishFragment();
                break;
            case 6:
                zb1Var.e0();
                break;
            case 7:
                zb1Var.W = new hx8((byte) 3);
                Context context = a.b;
                f7f f7fVar = new f7f();
                f7fVar.a = 256;
                zb1Var.X = new jg0(new tqd(context, f7fVar));
                break;
            default:
                if (zb1Var.h.getTag() != null) {
                    zb1Var.h.setTag(null);
                    zb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(f73.f).start();
                    break;
                }
                break;
        }
    }
}
