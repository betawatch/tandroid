// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bpc extends epc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ cpc c;

    public bpc(cpc cpcVar) {
        this.c = cpcVar;
    }

    @Override // epc, dpc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        epc epcVar = (epc) this.c.e;
        if (epcVar != null) {
            epcVar.b();
        }
    }

    @Override // dpc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        cpc cpcVar = this.c;
        if (i == ((ArrayList) cpcVar.c).size()) {
            epc epcVar = (epc) cpcVar.e;
            if (epcVar != null) {
                epcVar.c();
            }
            this.b = 0;
            this.a = false;
            cpcVar.b = false;
        }
    }
}
