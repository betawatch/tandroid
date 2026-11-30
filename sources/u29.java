// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x29 b;

    public /* synthetic */ u29(x29 x29Var, byte b) {
        this.a = b;
        this.b = x29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x29 x29Var = this.b;
        switch (b) {
            case 0:
                x29Var.g();
                x29Var.a.z(x29Var);
                break;
            case 1:
                af0 af0Var = x29Var.j0;
                if (af0Var != null) {
                    af0Var.d();
                    x29Var.j0 = null;
                }
                Bitmap bitmap = x29Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    x29Var.l0 = null;
                }
                x29Var.g0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    g1f g1fVar = new g1f();
                    g1fVar.a = 256;
                    x29Var.j0 = new af0(new rkd(context, g1fVar));
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
                x29Var.k0 = new h44((byte) 27);
                break;
            default:
                if (!x29Var.W && !x29Var.V && x29Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(x29Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new rb8((Object) x29Var, (Object) cameraView, (byte) 17));
                    x29Var.b = cameraView;
                    x29Var.addView(cameraView, 0, rwe.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
