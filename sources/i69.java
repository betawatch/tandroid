// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m69 b;

    public /* synthetic */ i69(m69 m69Var, byte b) {
        this.a = b;
        this.b = m69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m69 m69Var = this.b;
        switch (b) {
            case 0:
                m69Var.g();
                m69Var.a.H(m69Var);
                break;
            case 1:
                dg0 dg0Var = m69Var.j0;
                if (dg0Var != null) {
                    dg0Var.d();
                    m69Var.j0 = null;
                }
                Bitmap bitmap = m69Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    m69Var.l0 = null;
                }
                m69Var.g0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    b5f b5fVar = new b5f();
                    b5fVar.a = 256;
                    m69Var.j0 = new dg0(new pod(context, b5fVar));
                } catch (Throwable th) {
                    if4.g(th, true);
                }
                m69Var.k0 = new n59((byte) 0);
                break;
            default:
                if (!m69Var.W && !m69Var.V && m69Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(m69Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new bf8((Object) m69Var, (Object) cameraView, (byte) 16));
                    m69Var.b = cameraView;
                    m69Var.addView(cameraView, 0, n0f.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
