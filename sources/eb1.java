// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb1 b;

    public /* synthetic */ eb1(mb1 mb1Var, byte b) {
        this.a = b;
        this.b = mb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        mb1 mb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = mb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(mb1Var.d.getCameraSession());
                }
                pl.e3(new eb1(mb1Var, (byte) 5));
                break;
            case 1:
                float f = mb1Var.a0;
                float f2 = mb1Var.P ? 1.0f : 0.0f;
                mb1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = mb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(mb1Var.a0, mb1Var.b0);
                    mb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new fb1(mb1Var, b3));
                    mb1Var.Z.setDuration((long) (Math.abs(mb1Var.a0 - mb1Var.b0) * 300.0f));
                    mb1Var.Z.setInterpolator(k63.f);
                    mb1Var.Z.start();
                    nva nvaVar = mb1Var.c0;
                    if (nvaVar != null) {
                        nvaVar.d();
                    }
                    boolean z = mb1Var.P;
                    float f3 = mb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    nva nvaVar2 = new nva(new qn4(f3 * 500.0f));
                    mb1Var.c0 = nvaVar2;
                    nvaVar2.b(new gb1(mb1Var, b3));
                    mb1Var.c0.m = new ova(500.0f);
                    mb1Var.c0.m.a(1.0f);
                    mb1Var.c0.m.b(500.0f);
                    mb1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!mb1Var.isFinishing()) {
                    mb1Var.T = null;
                    mb1Var.P = false;
                    mb1Var.f0.run();
                    if (!mb1Var.P) {
                        pl.f3(new eb1(mb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = mb1Var.d;
                if (cameraView2 != null) {
                    mb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                mb1Var.finishFragment();
                break;
            case 5:
                lb1 lb1Var = mb1Var.O;
                if (lb1Var != null) {
                    lb1Var.w(mb1Var.T);
                }
                mb1Var.finishFragment();
                break;
            case 6:
                mb1Var.d0();
                break;
            case 7:
                mb1Var.W = new gw8();
                Context context = a.b;
                g3f g3fVar = new g3f();
                g3fVar.a = 256;
                mb1Var.X = new yf0(new umd(context, g3fVar));
                break;
            default:
                if (mb1Var.h.getTag() != null) {
                    mb1Var.h.setTag(null);
                    mb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(k63.f).start();
                    break;
                }
                break;
        }
    }
}
