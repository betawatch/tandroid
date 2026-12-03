// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class cpc extends fpc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ dpc c;

    public cpc(dpc dpcVar) {
        this.c = dpcVar;
    }

    @Override // fpc, epc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        fpc fpcVar = (fpc) this.c.e;
        if (fpcVar != null) {
            fpcVar.b();
        }
    }

    @Override // epc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        dpc dpcVar = this.c;
        if (i == ((ArrayList) dpcVar.c).size()) {
            fpc fpcVar = (fpc) dpcVar.e;
            if (fpcVar != null) {
                fpcVar.c();
            }
            this.b = 0;
            this.a = false;
            dpcVar.b = false;
        }
    }
}
