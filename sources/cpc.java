// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
