// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class llb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vlb b;

    public /* synthetic */ llb(vlb vlbVar, byte b) {
        this.a = b;
        this.b = vlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vlb vlbVar = this.b;
        switch (b) {
            case 0:
                opd opdVar = vlbVar.W;
                if (opdVar != null) {
                    vlbVar.W = null;
                    vlbVar.removeView(opdVar);
                    break;
                }
                break;
            default:
                tlb tlbVar = vlbVar.d0;
                if (tlbVar != null) {
                    if (tlbVar.r != null) {
                        MediaController.x().c(vlbVar.d0.r);
                        gk4.I(vlbVar.a).b(vlbVar.d0.b, false);
                        vlbVar.d0.getClass();
                    }
                    vlbVar.d0.a();
                    vlbVar.d0 = null;
                }
                vlbVar.h0.a();
                vlbVar.h0 = null;
                break;
        }
    }
}
