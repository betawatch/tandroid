// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd1 b;

    public /* synthetic */ hd1(pd1 pd1Var, byte b) {
        this.a = b;
        this.b = pd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        pd1 pd1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = pd1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(pd1Var.d.getCameraSession());
                }
                cn.g3(new hd1(pd1Var, (byte) 5));
                break;
            case 1:
                float f = pd1Var.d0;
                float f2 = pd1Var.S ? 1.0f : 0.0f;
                pd1Var.e0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = pd1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pd1Var.d0, pd1Var.e0);
                    pd1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new id1(pd1Var, b3));
                    pd1Var.c0.setDuration((long) (Math.abs(pd1Var.d0 - pd1Var.e0) * 300.0f));
                    pd1Var.c0.setInterpolator(m93.f);
                    pd1Var.c0.start();
                    g9b g9bVar = pd1Var.f0;
                    if (g9bVar != null) {
                        g9bVar.d();
                    }
                    boolean z = pd1Var.S;
                    float f3 = pd1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    g9b g9bVar2 = new g9b(new tt4(f3 * 500.0f));
                    pd1Var.f0 = g9bVar2;
                    g9bVar2.b(new jd1(pd1Var, b3));
                    pd1Var.f0.m = new h9b(500.0f);
                    pd1Var.f0.m.a(1.0f);
                    pd1Var.f0.m.b(500.0f);
                    pd1Var.f0.h();
                    break;
                }
                break;
            case 2:
                if (!pd1Var.isFinishing()) {
                    pd1Var.W = null;
                    pd1Var.S = false;
                    pd1Var.i0.run();
                    if (!pd1Var.S) {
                        cn.h3(new hd1(pd1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = pd1Var.d;
                if (cameraView2 != null) {
                    pd1Var.o0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                pd1Var.finishFragment();
                break;
            case 5:
                od1 od1Var = pd1Var.R;
                if (od1Var != null) {
                    od1Var.C(pd1Var.W);
                }
                pd1Var.finishFragment();
                break;
            case 6:
                pd1Var.k0();
                break;
            case 7:
                pd1Var.Z = new eg9((byte) 0);
                Context context = a.b;
                nkf nkfVar = new nkf();
                nkfVar.a = 256;
                pd1Var.a0 = new vh0(new d4e(context, nkfVar));
                break;
            default:
                if (pd1Var.h.getTag() != null) {
                    pd1Var.h.setTag(null);
                    pd1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(m93.f).start();
                    break;
                }
                break;
        }
    }
}
