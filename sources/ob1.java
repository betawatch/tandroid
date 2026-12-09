// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb1 b;

    public /* synthetic */ ob1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = wb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(wb1Var.d.getCameraSession());
                }
                bm.f3(new ob1(wb1Var, (byte) 5));
                break;
            case 1:
                float f = wb1Var.a0;
                float f2 = wb1Var.P ? 1.0f : 0.0f;
                wb1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = wb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(wb1Var.a0, wb1Var.b0);
                    wb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new pb1(wb1Var, b3));
                    wb1Var.Z.setDuration((long) (Math.abs(wb1Var.a0 - wb1Var.b0) * 300.0f));
                    wb1Var.Z.setInterpolator(t63.f);
                    wb1Var.Z.start();
                    fya fyaVar = wb1Var.c0;
                    if (fyaVar != null) {
                        fyaVar.d();
                    }
                    boolean z = wb1Var.P;
                    float f3 = wb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    fya fyaVar2 = new fya(new fo4(f3 * 500.0f));
                    wb1Var.c0 = fyaVar2;
                    fyaVar2.b(new qb1(wb1Var, b3));
                    wb1Var.c0.m = new gya(500.0f);
                    wb1Var.c0.m.a(1.0f);
                    wb1Var.c0.m.b(500.0f);
                    wb1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!wb1Var.isFinishing()) {
                    wb1Var.T = null;
                    wb1Var.P = false;
                    wb1Var.f0.run();
                    if (!wb1Var.P) {
                        bm.g3(new ob1(wb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = wb1Var.d;
                if (cameraView2 != null) {
                    wb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                wb1Var.finishFragment();
                break;
            case 5:
                vb1 vb1Var = wb1Var.O;
                if (vb1Var != null) {
                    vb1Var.C(wb1Var.T);
                }
                wb1Var.finishFragment();
                break;
            case 6:
                wb1Var.d0();
                break;
            case 7:
                wb1Var.W = new wl8((byte) 4);
                Context context = a.b;
                v5f v5fVar = new v5f();
                v5fVar.a = 256;
                wb1Var.X = new ig0(new ipd(context, v5fVar));
                break;
            default:
                if (wb1Var.h.getTag() != null) {
                    wb1Var.h.setTag(null);
                    wb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(t63.f).start();
                    break;
                }
                break;
        }
    }
}
