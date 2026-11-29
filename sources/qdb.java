// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sdb b;

    public /* synthetic */ qdb(sdb sdbVar, byte b) {
        this.a = b;
        this.b = sdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                seb sebVar = sdbVar.a;
                d19 d19Var = sebVar.D0;
                if (d19Var != null) {
                    d19Var.f(false);
                }
                if (sebVar.R1 && sebVar.S1 && sebVar.C0 != null) {
                    sebVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(sebVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                sdbVar.a.J(1, true);
                break;
            case 2:
                sdbVar.a.J(1, true);
                break;
            default:
                sdbVar.a.J(1, true);
                break;
        }
    }
}
