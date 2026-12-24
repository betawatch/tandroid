// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;

    public /* synthetic */ ah9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                eh9Var.g();
                eh9Var.a.C(eh9Var);
                break;
            case 1:
                vh0 vh0Var = eh9Var.m0;
                if (vh0Var != null) {
                    vh0Var.d();
                    eh9Var.m0 = null;
                }
                Bitmap bitmap = eh9Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    eh9Var.o0 = null;
                }
                eh9Var.j0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    nkf nkfVar = new nkf();
                    nkfVar.a = 256;
                    eh9Var.m0 = new vh0(new d4e(context, nkfVar));
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
                eh9Var.n0 = new eg9((byte) 0);
                break;
            default:
                if (!eh9Var.c0 && !eh9Var.b0 && eh9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(eh9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ol8((Object) eh9Var, (Object) cameraView, (byte) 20));
                    eh9Var.b = cameraView;
                    eh9Var.addView(cameraView, 0, mgf.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
