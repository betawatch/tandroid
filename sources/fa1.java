// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na1 b;

    public /* synthetic */ fa1(na1 na1Var, byte b) {
        this.a = b;
        this.b = na1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        na1 na1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = na1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(na1Var.d.getCameraSession());
                }
                gl.d3(new fa1(na1Var, (byte) 5));
                break;
            case 1:
                float f = na1Var.a0;
                float f2 = na1Var.P ? 1.0f : 0.0f;
                na1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = na1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(na1Var.a0, na1Var.b0);
                    na1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new ga1(na1Var, b3));
                    na1Var.Z.setDuration((long) (Math.abs(na1Var.a0 - na1Var.b0) * 300.0f));
                    na1Var.Z.setInterpolator(t43.f);
                    na1Var.Z.start();
                    hsa hsaVar = na1Var.c0;
                    if (hsaVar != null) {
                        hsaVar.d();
                    }
                    boolean z = na1Var.P;
                    float f3 = na1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    hsa hsaVar2 = new hsa(new tl4(f3 * 500.0f));
                    na1Var.c0 = hsaVar2;
                    hsaVar2.b(new ha1(na1Var, b3));
                    na1Var.c0.m = new isa(500.0f);
                    na1Var.c0.m.a(1.0f);
                    na1Var.c0.m.b(500.0f);
                    na1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!na1Var.isFinishing()) {
                    na1Var.T = null;
                    na1Var.P = false;
                    na1Var.f0.run();
                    if (!na1Var.P) {
                        gl.e3(new fa1(na1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = na1Var.d;
                if (cameraView2 != null) {
                    na1Var.f0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                na1Var.finishFragment();
                break;
            case 5:
                ma1 ma1Var = na1Var.O;
                if (ma1Var != null) {
                    ma1Var.q(na1Var.T);
                }
                na1Var.finishFragment();
                break;
            case 6:
                na1Var.b0();
                break;
            case 7:
                na1Var.W = new jj3((byte) 29);
                Context context = a.b;
                nze nzeVar = new nze();
                nzeVar.a = 256;
                na1Var.X = new af0(new zid(context, nzeVar));
                break;
            default:
                if (na1Var.h.getTag() != null) {
                    na1Var.h.setTag(null);
                    na1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(t43.f).start();
                    break;
                }
                break;
        }
    }
}
