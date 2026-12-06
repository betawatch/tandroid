// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class iib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kib b;

    public /* synthetic */ iib(kib kibVar, byte b) {
        this.a = b;
        this.b = kibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                kjb kjbVar = kibVar.a;
                md1 md1Var = kjbVar.D0;
                if (md1Var != null) {
                    md1Var.g(false);
                }
                if (kjbVar.R1 && kjbVar.S1 && kjbVar.C0 != null) {
                    kjbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(kjbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                kibVar.a.J(1, true);
                break;
            case 2:
                kibVar.a.J(1, true);
                break;
            default:
                kibVar.a.J(1, true);
                break;
        }
    }
}
