// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb1 b;

    public /* synthetic */ jb1(rb1 rb1Var, byte b) {
        this.a = b;
        this.b = rb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        rb1 rb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = rb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(rb1Var.d.getCameraSession());
                }
                ul.e3(new jb1(rb1Var, (byte) 5));
                break;
            case 1:
                float f = rb1Var.a0;
                float f2 = rb1Var.P ? 1.0f : 0.0f;
                rb1Var.b0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = rb1Var.Z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(rb1Var.a0, rb1Var.b0);
                    rb1Var.Z = ofFloat;
                    ofFloat.addUpdateListener(new kb1(rb1Var, b3));
                    rb1Var.Z.setDuration((long) (Math.abs(rb1Var.a0 - rb1Var.b0) * 300.0f));
                    rb1Var.Z.setInterpolator(n63.f);
                    rb1Var.Z.start();
                    jxa jxaVar = rb1Var.c0;
                    if (jxaVar != null) {
                        jxaVar.d();
                    }
                    boolean z = rb1Var.P;
                    float f3 = rb1Var.d0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    jxa jxaVar2 = new jxa(new ao4(f3 * 500.0f));
                    rb1Var.c0 = jxaVar2;
                    jxaVar2.b(new lb1(rb1Var, b3));
                    rb1Var.c0.m = new kxa(500.0f);
                    rb1Var.c0.m.a(1.0f);
                    rb1Var.c0.m.b(500.0f);
                    rb1Var.c0.h();
                    break;
                }
                break;
            case 2:
                if (!rb1Var.isFinishing()) {
                    rb1Var.T = null;
                    rb1Var.P = false;
                    rb1Var.f0.run();
                    if (!rb1Var.P) {
                        ul.f3(new jb1(rb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = rb1Var.d;
                if (cameraView2 != null) {
                    rb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                rb1Var.finishFragment();
                break;
            case 5:
                qb1 qb1Var = rb1Var.O;
                if (qb1Var != null) {
                    qb1Var.C(rb1Var.T);
                }
                rb1Var.finishFragment();
                break;
            case 6:
                rb1Var.d0();
                break;
            case 7:
                rb1Var.W = new n59((byte) 0);
                Context context = a.b;
                b5f b5fVar = new b5f();
                b5fVar.a = 256;
                rb1Var.X = new dg0(new pod(context, b5fVar));
                break;
            default:
                if (rb1Var.h.getTag() != null) {
                    rb1Var.h.setTag(null);
                    rb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(n63.f).start();
                    break;
                }
                break;
        }
    }
}
