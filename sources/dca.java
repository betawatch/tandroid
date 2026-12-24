// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dca implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hca b;

    public /* synthetic */ dca(hca hcaVar, byte b) {
        this.a = b;
        this.b = hcaVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        hca hcaVar = this.b;
        switch (b) {
            case 0:
                gca gcaVar = (gca) obj;
                hcaVar.L = null;
                hcaVar.I = gcaVar;
                hcaVar.H = gcaVar != null;
                hcaVar.a();
                hcaVar.invalidate();
                bub bubVar = hcaVar.b;
                if (bubVar != null) {
                    bubVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                gca gcaVar2 = hcaVar.I;
                if (gcaVar2 != null || eVar == null) {
                    gcaVar2.c(eVar);
                    break;
                }
        }
    }
}
