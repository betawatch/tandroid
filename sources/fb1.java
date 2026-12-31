// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;

    public /* synthetic */ fb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = nb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(nb1Var.d.getCameraSession());
                }
                pm.h3(new fb1(nb1Var, (byte) 5));
                break;
            case 1:
                float f = nb1Var.d0;
                float f2 = nb1Var.S ? 1.0f : 0.0f;
                nb1Var.e0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = nb1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nb1Var.d0, nb1Var.e0);
                    nb1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new gb1(nb1Var, b3));
                    nb1Var.c0.setDuration((long) (Math.abs(nb1Var.d0 - nb1Var.e0) * 300.0f));
                    nb1Var.c0.setInterpolator(t43.f);
                    nb1Var.c0.start();
                    ata ataVar = nb1Var.f0;
                    if (ataVar != null) {
                        ataVar.d();
                    }
                    boolean z = nb1Var.S;
                    float f3 = nb1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    ata ataVar2 = new ata(new dn4(f3 * 500.0f));
                    nb1Var.f0 = ataVar2;
                    ataVar2.b(new hb1(nb1Var, b3));
                    nb1Var.f0.m = new bta(500.0f);
                    nb1Var.f0.m.a(1.0f);
                    nb1Var.f0.m.b(500.0f);
                    nb1Var.f0.h();
                    break;
                }
                break;
            case 2:
                if (!nb1Var.isFinishing()) {
                    nb1Var.W = null;
                    nb1Var.S = false;
                    nb1Var.i0.run();
                    if (!nb1Var.S) {
                        pm.i3(new fb1(nb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = nb1Var.d;
                if (cameraView2 != null) {
                    nb1Var.o0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                nb1Var.finishFragment();
                break;
            case 5:
                mb1 mb1Var = nb1Var.R;
                if (mb1Var != null) {
                    mb1Var.C(nb1Var.W);
                }
                nb1Var.finishFragment();
                break;
            case 6:
                nb1Var.k0();
                break;
            case 7:
                nb1Var.Z = new fx6((byte) 15);
                Context context = a.b;
                i5i i5iVar = new i5i();
                i5iVar.a = 256;
                nb1Var.a0 = new tg0(new bpg(context, i5iVar));
                break;
            default:
                if (nb1Var.h.getTag() != null) {
                    nb1Var.h.setTag(null);
                    nb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(t43.f).start();
                    break;
                }
                break;
        }
    }
}
