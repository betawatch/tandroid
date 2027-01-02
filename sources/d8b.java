// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class d8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8b b;

    public /* synthetic */ d8b(f8b f8bVar, byte b) {
        this.a = b;
        this.b = f8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f8b f8bVar = this.b;
        switch (b) {
            case 0:
                e9b e9bVar = f8bVar.a;
                e09 e09Var = e9bVar.G0;
                if (e09Var != null) {
                    e09Var.f(false);
                }
                if (e9bVar.U1 && e9bVar.V1 && e9bVar.F0 != null) {
                    e9bVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(e9bVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                f8bVar.a.J(1, true);
                break;
            case 2:
                f8bVar.a.J(1, true);
                break;
            default:
                f8bVar.a.J(1, true);
                break;
        }
    }
}
