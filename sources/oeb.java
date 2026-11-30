// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qeb b;

    public /* synthetic */ oeb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qfb qfbVar = qebVar.a;
                jc1 jc1Var = qfbVar.D0;
                if (jc1Var != null) {
                    jc1Var.g(false);
                }
                if (qfbVar.R1 && qfbVar.S1 && qfbVar.C0 != null) {
                    qfbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(qfbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                qebVar.a.J(1, true);
                break;
            case 2:
                qebVar.a.J(1, true);
                break;
            default:
                qebVar.a.J(1, true);
                break;
        }
    }
}
