// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cmc extends fmc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ dmc c;

    public cmc(dmc dmcVar) {
        this.c = dmcVar;
    }

    @Override // fmc, emc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        fmc fmcVar = (fmc) this.c.e;
        if (fmcVar != null) {
            fmcVar.b();
        }
    }

    @Override // emc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        dmc dmcVar = this.c;
        if (i == ((ArrayList) dmcVar.c).size()) {
            fmc fmcVar = (fmc) dmcVar.e;
            if (fmcVar != null) {
                fmcVar.c();
            }
            this.b = 0;
            this.a = false;
            dmcVar.b = false;
        }
    }
}
