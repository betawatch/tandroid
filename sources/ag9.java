// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dg9 b;

    public /* synthetic */ ag9(dg9 dg9Var, byte b) {
        this.a = b;
        this.b = dg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dg9 dg9Var = this.b;
        switch (b) {
            case 0:
                dg9Var.g();
                dg9Var.a.C(dg9Var);
                break;
            case 1:
                vh0 vh0Var = dg9Var.m0;
                if (vh0Var != null) {
                    vh0Var.d();
                    dg9Var.m0 = null;
                }
                Bitmap bitmap = dg9Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    dg9Var.o0 = null;
                }
                dg9Var.j0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    ejf ejfVar = new ejf();
                    ejfVar.a = 256;
                    dg9Var.m0 = new vh0(new u2e(context, ejfVar));
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
                dg9Var.n0 = new ef9((byte) 0);
                break;
            default:
                if (!dg9Var.c0 && !dg9Var.b0 && dg9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(dg9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new nk8((Object) dg9Var, (Object) cameraView, (byte) 20));
                    dg9Var.b = cameraView;
                    dg9Var.addView(cameraView, 0, eff.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
