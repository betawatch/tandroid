// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;

    public /* synthetic */ fb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = nb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(nb1Var.d.getCameraSession());
                }
                hm.c3(new fb1(nb1Var, (byte) 5));
                break;
            case 1:
                float f = nb1Var.a0;
                float f2 = nb1Var.P ? 1.0f : 0.0f;
                nb1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = nb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nb1Var.a0, nb1Var.b0);
                    nb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new gb1(nb1Var, b3));
                    nb1Var.Z.setDuration((long) (Math.abs(nb1Var.a0 - nb1Var.b0) * 300.0f));
                    nb1Var.Z.setInterpolator(r53.f);
                    nb1Var.Z.start();
                    qsa qsaVar = nb1Var.c0;
                    if (qsaVar != null) {
                        qsaVar.d();
                    }
                    boolean z = nb1Var.P;
                    float f3 = nb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    qsa qsaVar2 = new qsa(new bm4(f3 * 500.0f));
                    nb1Var.c0 = qsaVar2;
                    qsaVar2.b(new hb1(nb1Var, b3));
                    nb1Var.c0.m = new rsa(500.0f);
                    nb1Var.c0.m.a(1.0f);
                    nb1Var.c0.m.b(500.0f);
                    nb1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!nb1Var.isFinishing()) {
                    nb1Var.T = null;
                    nb1Var.P = false;
                    nb1Var.f0.run();
                    if (!nb1Var.P) {
                        hm.d3(new fb1(nb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = nb1Var.d;
                if (cameraView2 != null) {
                    nb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                nb1Var.finishFragment();
                break;
            case 5:
                mb1 mb1Var = nb1Var.O;
                if (mb1Var != null) {
                    mb1Var.s(nb1Var.T);
                }
                nb1Var.finishFragment();
                break;
            case 6:
                nb1Var.d0();
                break;
            case 7:
                nb1Var.W = new a54((byte) 27);
                Context context = a.b;
                zze zzeVar = new zze();
                zzeVar.a = 256;
                nb1Var.X = new ag0(new ljd(context, zzeVar));
                break;
            default:
                if (nb1Var.h.getTag() != null) {
                    nb1Var.h.setTag(null);
                    nb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(r53.f).start();
                    break;
                }
                break;
        }
    }
}
