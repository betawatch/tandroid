// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class skb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ukb b;

    public /* synthetic */ skb(ukb ukbVar, byte b) {
        this.a = b;
        this.b = ukbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ukb ukbVar = this.b;
        switch (b) {
            case 0:
                ulb ulbVar = ukbVar.a;
                ud1 ud1Var = ulbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (ulbVar.R1 && ulbVar.S1 && ulbVar.C0 != null) {
                    ulbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(ulbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                ukbVar.a.J(1, true);
                break;
            case 2:
                ukbVar.a.J(1, true);
                break;
            default:
                ukbVar.a.J(1, true);
                break;
        }
    }
}
