// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ktb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mtb b;

    public /* synthetic */ ktb(mtb mtbVar, byte b) {
        this.a = b;
        this.b = mtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mtb mtbVar = this.b;
        switch (b) {
            case 0:
                nub nubVar = mtbVar.a;
                ef1 ef1Var = nubVar.G0;
                if (ef1Var != null) {
                    ef1Var.g(false);
                }
                if (nubVar.U1 && nubVar.V1 && nubVar.F0 != null) {
                    nubVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(nubVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                mtbVar.a.J(1, true);
                break;
            case 2:
                mtbVar.a.J(1, true);
                break;
            default:
                mtbVar.a.J(1, true);
                break;
        }
    }
}
