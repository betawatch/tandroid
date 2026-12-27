// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd1 b;

    public /* synthetic */ bd1(jd1 jd1Var, byte b) {
        this.a = b;
        this.b = jd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = jd1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(jd1Var.d.getCameraSession());
                }
                an.h3(new bd1(jd1Var, (byte) 5));
                break;
            case 1:
                float f = jd1Var.d0;
                float f2 = jd1Var.S ? 1.0f : 0.0f;
                jd1Var.e0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = jd1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(jd1Var.d0, jd1Var.e0);
                    jd1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new cd1(jd1Var, b3));
                    jd1Var.c0.setDuration((long) (Math.abs(jd1Var.d0 - jd1Var.e0) * 300.0f));
                    jd1Var.c0.setInterpolator(d93.f);
                    jd1Var.c0.start();
                    z8b z8bVar = jd1Var.f0;
                    if (z8bVar != null) {
                        z8bVar.d();
                    }
                    boolean z = jd1Var.S;
                    float f3 = jd1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    z8b z8bVar2 = new z8b(new mt4(f3 * 500.0f));
                    jd1Var.f0 = z8bVar2;
                    z8bVar2.b(new dd1(jd1Var, b3));
                    jd1Var.f0.m = new a9b(500.0f);
                    jd1Var.f0.m.a(1.0f);
                    jd1Var.f0.m.b(500.0f);
                    jd1Var.f0.h();
                    break;
                }
                break;
            case 2:
                if (!jd1Var.isFinishing()) {
                    jd1Var.W = null;
                    jd1Var.S = false;
                    jd1Var.i0.run();
                    if (!jd1Var.S) {
                        an.i3(new bd1(jd1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = jd1Var.d;
                if (cameraView2 != null) {
                    jd1Var.p0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                jd1Var.finishFragment();
                break;
            case 5:
                id1 id1Var = jd1Var.R;
                if (id1Var != null) {
                    id1Var.t(jd1Var.W);
                }
                jd1Var.finishFragment();
                break;
            case 6:
                jd1Var.l0();
                break;
            case 7:
                jd1Var.Z = new kc5();
                Context context = a.b;
                t3h t3hVar = new t3h();
                t3hVar.a = 256;
                jd1Var.a0 = new sh0(new knf(context, t3hVar));
                break;
            default:
                if (jd1Var.h.getTag() != null) {
                    jd1Var.h.setTag(null);
                    jd1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(d93.f).start();
                    break;
                }
                break;
        }
    }
}
