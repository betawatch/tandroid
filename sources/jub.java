// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lub b;

    public /* synthetic */ jub(lub lubVar, byte b) {
        this.a = b;
        this.b = lubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lub lubVar = this.b;
        switch (b) {
            case 0:
                lvb lvbVar = lubVar.a;
                ff1 ff1Var = lvbVar.G0;
                if (ff1Var != null) {
                    ff1Var.g(false);
                }
                if (lvbVar.U1 && lvbVar.V1 && lvbVar.F0 != null) {
                    lvbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(lvbVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                lubVar.a.J(1, true);
                break;
            case 2:
                lubVar.a.J(1, true);
                break;
            default:
                lubVar.a.J(1, true);
                break;
        }
    }
}
