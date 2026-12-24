// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sub b;

    public /* synthetic */ qub(sub subVar, byte b) {
        this.a = b;
        this.b = subVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sub subVar = this.b;
        switch (b) {
            case 0:
                svb svbVar = subVar.a;
                lf1 lf1Var = svbVar.G0;
                if (lf1Var != null) {
                    lf1Var.g(false);
                }
                if (svbVar.U1 && svbVar.V1 && svbVar.F0 != null) {
                    svbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(svbVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                subVar.a.J(1, true);
                break;
            case 2:
                subVar.a.J(1, true);
                break;
            default:
                subVar.a.J(1, true);
                break;
        }
    }
}
