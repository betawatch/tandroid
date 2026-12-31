// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class mdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odb b;

    public /* synthetic */ mdb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                neb nebVar = odbVar.a;
                n39 n39Var = nebVar.G0;
                if (n39Var != null) {
                    n39Var.f(false);
                }
                if (nebVar.U1 && nebVar.V1 && nebVar.F0 != null) {
                    nebVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(nebVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                odbVar.a.J(1, true);
                break;
            case 2:
                odbVar.a.J(1, true);
                break;
            default:
                odbVar.a.J(1, true);
                break;
        }
    }
}
