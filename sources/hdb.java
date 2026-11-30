// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jdb b;

    public /* synthetic */ hdb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jeb jebVar = jdbVar.a;
                v09 v09Var = jebVar.D0;
                if (v09Var != null) {
                    v09Var.f(false);
                }
                if (jebVar.R1 && jebVar.S1 && jebVar.C0 != null) {
                    jebVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(jebVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                jdbVar.a.J(1, true);
                break;
            case 2:
                jdbVar.a.J(1, true);
                break;
            default:
                jdbVar.a.J(1, true);
                break;
        }
    }
}
