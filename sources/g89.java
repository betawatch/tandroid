// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j89 b;

    public /* synthetic */ g89(j89 j89Var, byte b) {
        this.a = b;
        this.b = j89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j89 j89Var = this.b;
        switch (b) {
            case 0:
                j89Var.g();
                j89Var.a.b(j89Var);
                break;
            case 1:
                jg0 jg0Var = j89Var.j0;
                if (jg0Var != null) {
                    jg0Var.d();
                    j89Var.j0 = null;
                }
                Bitmap bitmap = j89Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    j89Var.l0 = null;
                }
                j89Var.g0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    f7f f7fVar = new f7f();
                    f7fVar.a = 256;
                    j89Var.j0 = new jg0(new tqd(context, f7fVar));
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
                j89Var.k0 = new hx8((byte) 3);
                break;
            default:
                if (!j89Var.W && !j89Var.V && j89Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(j89Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new me8((Object) j89Var, (Object) cameraView, (byte) 18));
                    j89Var.b = cameraView;
                    j89Var.addView(cameraView, 0, x2f.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
