// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u49 b;

    public /* synthetic */ p49(u49 u49Var, byte b) {
        this.a = b;
        this.b = u49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u49 u49Var = this.b;
        switch (b) {
            case 0:
                u49Var.g();
                u49Var.a.A(u49Var);
                break;
            case 1:
                yf0 yf0Var = u49Var.j0;
                if (yf0Var != null) {
                    yf0Var.d();
                    u49Var.j0 = null;
                }
                Bitmap bitmap = u49Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    u49Var.l0 = null;
                }
                u49Var.g0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    g3f g3fVar = new g3f();
                    g3fVar.a = 256;
                    u49Var.j0 = new yf0(new umd(context, g3fVar));
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
                u49Var.k0 = new gw8();
                break;
            default:
                if (!u49Var.W && !u49Var.V && u49Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(u49Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new md8((Object) u49Var, (Object) cameraView, (byte) 17));
                    u49Var.b = cameraView;
                    u49Var.addView(cameraView, 0, sye.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
