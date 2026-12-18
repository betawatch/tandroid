// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class psb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsb b;

    public /* synthetic */ psb(rsb rsbVar, byte b) {
        this.a = b;
        this.b = rsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rsb rsbVar = this.b;
        switch (b) {
            case 0:
                qtb qtbVar = rsbVar.a;
                le1 le1Var = qtbVar.G0;
                if (le1Var != null) {
                    le1Var.h(false);
                }
                if (qtbVar.U1 && qtbVar.V1 && qtbVar.F0 != null) {
                    qtbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(qtbVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                rsbVar.a.J(1, true);
                break;
            case 2:
                rsbVar.a.J(1, true);
                break;
            default:
                rsbVar.a.J(1, true);
                break;
        }
    }
}
