// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;

    public /* synthetic */ ra1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = za1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(za1Var.d.getCameraSession());
                }
                gl.d3(new ra1(za1Var, (byte) 5));
                break;
            case 1:
                float f = za1Var.a0;
                float f2 = za1Var.P ? 1.0f : 0.0f;
                za1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = za1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(za1Var.a0, za1Var.b0);
                    za1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new sa1(za1Var, b3));
                    za1Var.Z.setDuration((long) (Math.abs(za1Var.a0 - za1Var.b0) * 300.0f));
                    za1Var.Z.setInterpolator(q53.f);
                    za1Var.Z.start();
                    tua tuaVar = za1Var.c0;
                    if (tuaVar != null) {
                        tuaVar.d();
                    }
                    boolean z = za1Var.P;
                    float f3 = za1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    tua tuaVar2 = new tua(new wm4(f3 * 500.0f));
                    za1Var.c0 = tuaVar2;
                    tuaVar2.b(new ta1(za1Var, b3));
                    za1Var.c0.m = new uua(500.0f);
                    za1Var.c0.m.a(1.0f);
                    za1Var.c0.m.b(500.0f);
                    za1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!za1Var.isFinishing()) {
                    za1Var.T = null;
                    za1Var.P = false;
                    za1Var.f0.run();
                    if (!za1Var.P) {
                        gl.e3(new ra1(za1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = za1Var.d;
                if (cameraView2 != null) {
                    za1Var.g0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                za1Var.finishFragment();
                break;
            case 5:
                ya1 ya1Var = za1Var.O;
                if (ya1Var != null) {
                    ya1Var.v(za1Var.T);
                }
                za1Var.finishFragment();
                break;
            case 6:
                za1Var.c0();
                break;
            case 7:
                za1Var.W = new fo3((byte) 28);
                Context context = a.b;
                i2f i2fVar = new i2f();
                i2fVar.a = 256;
                za1Var.X = new kf0(new uld(context, i2fVar));
                break;
            default:
                if (za1Var.h.getTag() != null) {
                    za1Var.h.setTag(null);
                    za1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(q53.f).start();
                    break;
                }
                break;
        }
    }
}
