// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd1 b;

    public /* synthetic */ fd1(nd1 nd1Var, byte b) {
        this.a = b;
        this.b = nd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        nd1 nd1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = nd1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(nd1Var.d.getCameraSession());
                }
                cn.g3(new fd1(nd1Var, (byte) 5));
                break;
            case 1:
                float f = nd1Var.d0;
                float f2 = nd1Var.S ? 1.0f : 0.0f;
                nd1Var.e0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = nd1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nd1Var.d0, nd1Var.e0);
                    nd1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new gd1(nd1Var, b3));
                    nd1Var.c0.setDuration((long) (Math.abs(nd1Var.d0 - nd1Var.e0) * 300.0f));
                    nd1Var.c0.setInterpolator(k93.f);
                    nd1Var.c0.start();
                    h8b h8bVar = nd1Var.f0;
                    if (h8bVar != null) {
                        h8bVar.d();
                    }
                    boolean z = nd1Var.S;
                    float f3 = nd1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    h8b h8bVar2 = new h8b(new rt4(f3 * 500.0f));
                    nd1Var.f0 = h8bVar2;
                    h8bVar2.b(new hd1(nd1Var, b3));
                    nd1Var.f0.m = new i8b(500.0f);
                    nd1Var.f0.m.a(1.0f);
                    nd1Var.f0.m.b(500.0f);
                    nd1Var.f0.h();
                    break;
                }
                break;
            case 2:
                if (!nd1Var.isFinishing()) {
                    nd1Var.W = null;
                    nd1Var.S = false;
                    nd1Var.i0.run();
                    if (!nd1Var.S) {
                        cn.h3(new fd1(nd1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = nd1Var.d;
                if (cameraView2 != null) {
                    nd1Var.o0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                nd1Var.finishFragment();
                break;
            case 5:
                md1 md1Var = nd1Var.R;
                if (md1Var != null) {
                    md1Var.C(nd1Var.W);
                }
                nd1Var.finishFragment();
                break;
            case 6:
                nd1Var.k0();
                break;
            case 7:
                nd1Var.Z = new ef9((byte) 0);
                Context context = a.b;
                ejf ejfVar = new ejf();
                ejfVar.a = 256;
                nd1Var.a0 = new vh0(new u2e(context, ejfVar));
                break;
            default:
                if (nd1Var.h.getTag() != null) {
                    nd1Var.h.setTag(null);
                    nd1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(k93.f).start();
                    break;
                }
                break;
        }
    }
}
