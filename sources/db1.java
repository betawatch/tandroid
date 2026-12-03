// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb1 b;

    public /* synthetic */ db1(lb1 lb1Var, byte b) {
        this.a = b;
        this.b = lb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        lb1 lb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = lb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(lb1Var.d.getCameraSession());
                }
                ol.d3(new db1(lb1Var, (byte) 5));
                break;
            case 1:
                float f = lb1Var.a0;
                float f2 = lb1Var.P ? 1.0f : 0.0f;
                lb1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = lb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(lb1Var.a0, lb1Var.b0);
                    lb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new eb1(lb1Var, b3));
                    lb1Var.Z.setDuration((long) (Math.abs(lb1Var.a0 - lb1Var.b0) * 300.0f));
                    lb1Var.Z.setInterpolator(j63.f);
                    lb1Var.Z.start();
                    mva mvaVar = lb1Var.c0;
                    if (mvaVar != null) {
                        mvaVar.d();
                    }
                    boolean z = lb1Var.P;
                    float f3 = lb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    mva mvaVar2 = new mva(new on4(f3 * 500.0f));
                    lb1Var.c0 = mvaVar2;
                    mvaVar2.b(new fb1(lb1Var, b3));
                    lb1Var.c0.m = new nva(500.0f);
                    lb1Var.c0.m.a(1.0f);
                    lb1Var.c0.m.b(500.0f);
                    lb1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!lb1Var.isFinishing()) {
                    lb1Var.T = null;
                    lb1Var.P = false;
                    lb1Var.f0.run();
                    if (!lb1Var.P) {
                        ol.e3(new db1(lb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = lb1Var.d;
                if (cameraView2 != null) {
                    lb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                lb1Var.finishFragment();
                break;
            case 5:
                kb1 kb1Var = lb1Var.O;
                if (kb1Var != null) {
                    kb1Var.w(lb1Var.T);
                }
                lb1Var.finishFragment();
                break;
            case 6:
                lb1Var.d0();
                break;
            case 7:
                lb1Var.W = new fw8();
                Context context = a.b;
                g3f g3fVar = new g3f();
                g3fVar.a = 256;
                lb1Var.X = new xf0(new umd(context, g3fVar));
                break;
            default:
                if (lb1Var.h.getTag() != null) {
                    lb1Var.h.setTag(null);
                    lb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(j63.f).start();
                    break;
                }
                break;
        }
    }
}
