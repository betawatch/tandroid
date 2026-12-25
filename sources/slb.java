// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class slb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cmb b;

    public /* synthetic */ slb(cmb cmbVar, byte b) {
        this.a = b;
        this.b = cmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cmb cmbVar = this.b;
        switch (b) {
            case 0:
                m6c m6cVar = cmbVar.W;
                if (m6cVar != null) {
                    cmbVar.W = null;
                    cmbVar.removeView(m6cVar);
                    break;
                }
                break;
            default:
                amb ambVar = cmbVar.d0;
                if (ambVar != null) {
                    if (ambVar.r != null) {
                        MediaController.x().c(cmbVar.d0.r);
                        mk4.I(cmbVar.a).b(cmbVar.d0.b, false);
                        cmbVar.d0.getClass();
                    }
                    cmbVar.d0.a();
                    cmbVar.d0 = null;
                }
                cmbVar.h0.a();
                cmbVar.h0 = null;
                break;
        }
    }
}
