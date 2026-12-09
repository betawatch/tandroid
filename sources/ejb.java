// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ejb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gjb b;

    public /* synthetic */ ejb(gjb gjbVar, byte b) {
        this.a = b;
        this.b = gjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gjb gjbVar = this.b;
        switch (b) {
            case 0:
                gkb gkbVar = gjbVar.a;
                rd1 rd1Var = gkbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (gkbVar.R1 && gkbVar.S1 && gkbVar.C0 != null) {
                    gkbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(gkbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                gjbVar.a.J(1, true);
                break;
            case 2:
                gjbVar.a.J(1, true);
                break;
            default:
                gjbVar.a.J(1, true);
                break;
        }
    }
}
