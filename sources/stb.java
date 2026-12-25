// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class stb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ utb b;

    public /* synthetic */ stb(utb utbVar, byte b) {
        this.a = b;
        this.b = utbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        utb utbVar = this.b;
        switch (b) {
            case 0:
                uub uubVar = utbVar.a;
                jf1 jf1Var = uubVar.G0;
                if (jf1Var != null) {
                    jf1Var.g(false);
                }
                if (uubVar.U1 && uubVar.V1 && uubVar.F0 != null) {
                    uubVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(uubVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                utbVar.a.J(1, true);
                break;
            case 2:
                utbVar.a.J(1, true);
                break;
            default:
                utbVar.a.J(1, true);
                break;
        }
    }
}
