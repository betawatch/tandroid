// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class qkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ skb b;

    public /* synthetic */ qkb(skb skbVar, byte b) {
        this.a = b;
        this.b = skbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        skb skbVar = this.b;
        switch (b) {
            case 0:
                rlb rlbVar = skbVar.a;
                w89 w89Var = rlbVar.G0;
                if (w89Var != null) {
                    w89Var.f(false);
                }
                if (rlbVar.U1 && rlbVar.V1 && rlbVar.F0 != null) {
                    rlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(rlbVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                skbVar.a.J(1, true);
                break;
            case 2:
                skbVar.a.J(1, true);
                break;
            default:
                skbVar.a.J(1, true);
                break;
        }
    }
}
