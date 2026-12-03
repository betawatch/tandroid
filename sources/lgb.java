// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngb b;

    public /* synthetic */ lgb(ngb ngbVar, byte b) {
        this.a = b;
        this.b = ngbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                nhb nhbVar = ngbVar.a;
                gd1 gd1Var = nhbVar.D0;
                if (gd1Var != null) {
                    gd1Var.g(false);
                }
                if (nhbVar.R1 && nhbVar.S1 && nhbVar.C0 != null) {
                    nhbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(nhbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                ngbVar.a.J(1, true);
                break;
            case 2:
                ngbVar.a.J(1, true);
                break;
            default:
                ngbVar.a.J(1, true);
                break;
        }
    }
}
