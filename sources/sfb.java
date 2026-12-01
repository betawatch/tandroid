// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ufb b;

    public /* synthetic */ sfb(ufb ufbVar, byte b) {
        this.a = b;
        this.b = ufbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ugb ugbVar = ufbVar.a;
                uc1 uc1Var = ugbVar.D0;
                if (uc1Var != null) {
                    uc1Var.g(false);
                }
                if (ugbVar.R1 && ugbVar.S1 && ugbVar.C0 != null) {
                    ugbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(ugbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                ufbVar.a.J(1, true);
                break;
            case 2:
                ufbVar.a.J(1, true);
                break;
            default:
                ufbVar.a.J(1, true);
                break;
        }
    }
}
