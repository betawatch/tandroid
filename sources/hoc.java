// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
