// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfb b;

    public /* synthetic */ tfb(vfb vfbVar, byte b) {
        this.a = b;
        this.b = vfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vfb vfbVar = this.b;
        switch (b) {
            case 0:
                vgb vgbVar = vfbVar.a;
                uc1 uc1Var = vgbVar.D0;
                if (uc1Var != null) {
                    uc1Var.g(false);
                }
                if (vgbVar.R1 && vgbVar.S1 && vgbVar.C0 != null) {
                    vgbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(vgbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                vfbVar.a.J(1, true);
                break;
            case 2:
                vfbVar.a.J(1, true);
                break;
            default:
                vfbVar.a.J(1, true);
                break;
        }
    }
}
