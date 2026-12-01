// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hoc extends koc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ ioc c;

    public hoc(ioc iocVar) {
        this.c = iocVar;
    }

    @Override // koc, joc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        koc kocVar = (koc) this.c.e;
        if (kocVar != null) {
            kocVar.b();
        }
    }

    @Override // joc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        ioc iocVar = this.c;
        if (i == ((ArrayList) iocVar.c).size()) {
            koc kocVar = (koc) iocVar.e;
            if (kocVar != null) {
                kocVar.c();
            }
            this.b = 0;
            this.a = false;
            iocVar.b = false;
        }
    }
}
