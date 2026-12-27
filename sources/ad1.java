// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id1 b;

    public /* synthetic */ ad1(id1 id1Var, byte b) {
        this.a = b;
        this.b = id1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = id1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(id1Var.d.getCameraSession());
                }
                an.h3(new ad1(id1Var, (byte) 5));
                break;
            case 1:
                float f = id1Var.d0;
                float f2 = id1Var.S ? 1.0f : 0.0f;
                id1Var.e0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = id1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(id1Var.d0, id1Var.e0);
                    id1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new bd1(id1Var, b3));
                    id1Var.c0.setDuration((long) (Math.abs(id1Var.d0 - id1Var.e0) * 300.0f));
                    id1Var.c0.setInterpolator(c93.f);
                    id1Var.c0.start();
                    a8b a8bVar = id1Var.f0;
                    if (a8bVar != null) {
                        a8bVar.d();
                    }
                    boolean z = id1Var.S;
                    float f3 = id1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    a8b a8bVar2 = new a8b(new lt4(f3 * 500.0f));
                    id1Var.f0 = a8bVar2;
                    a8bVar2.b(new cd1(id1Var, b3));
                    id1Var.f0.m = new b8b(500.0f);
                    id1Var.f0.m.a(1.0f);
                    id1Var.f0.m.b(500.0f);
                    id1Var.f0.h();
                    break;
                }
                break;
            case 2:
                if (!id1Var.isFinishing()) {
                    id1Var.W = null;
                    id1Var.S = false;
                    id1Var.i0.run();
                    if (!id1Var.S) {
                        an.i3(new ad1(id1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = id1Var.d;
                if (cameraView2 != null) {
                    id1Var.p0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                id1Var.finishFragment();
                break;
            case 5:
                hd1 hd1Var = id1Var.R;
                if (hd1Var != null) {
                    hd1Var.t(id1Var.W);
                }
                id1Var.finishFragment();
                break;
            case 6:
                id1Var.l0();
                break;
            case 7:
                id1Var.Z = new jc5();
                Context context = a.b;
                e2h e2hVar = new e2h();
                e2hVar.a = 256;
                id1Var.a0 = new sh0(new vlf(context, e2hVar));
                break;
            default:
                if (id1Var.h.getTag() != null) {
                    id1Var.h.setTag(null);
                    id1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(c93.f).start();
                    break;
                }
                break;
        }
    }
}
