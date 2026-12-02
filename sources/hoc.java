// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
