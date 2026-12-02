// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ogb b;

    public /* synthetic */ mgb(ogb ogbVar, byte b) {
        this.a = b;
        this.b = ogbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ogb ogbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = ogbVar.a;
                gd1 gd1Var = ohbVar.D0;
                if (gd1Var != null) {
                    gd1Var.g(false);
                }
                if (ohbVar.R1 && ohbVar.S1 && ohbVar.C0 != null) {
                    ohbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(ohbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                ogbVar.a.J(1, true);
                break;
            case 2:
                ogbVar.a.J(1, true);
                break;
            default:
                ogbVar.a.J(1, true);
                break;
        }
    }
}
