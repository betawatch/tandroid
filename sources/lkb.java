// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nkb b;

    public /* synthetic */ lkb(nkb nkbVar, byte b) {
        this.a = b;
        this.b = nkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                nlb nlbVar = nkbVar.a;
                ud1 ud1Var = nlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (nlbVar.R1 && nlbVar.S1 && nlbVar.C0 != null) {
                    nlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(nlbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                nkbVar.a.J(1, true);
                break;
            case 2:
                nkbVar.a.J(1, true);
                break;
            default:
                nkbVar.a.J(1, true);
                break;
        }
    }
}
