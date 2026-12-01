// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class doc extends goc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ eoc c;

    public doc(eoc eocVar) {
        this.c = eocVar;
    }

    @Override // goc, foc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        goc gocVar = (goc) this.c.e;
        if (gocVar != null) {
            gocVar.b();
        }
    }

    @Override // foc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        eoc eocVar = this.c;
        if (i == ((ArrayList) eocVar.c).size()) {
            goc gocVar = (goc) eocVar.e;
            if (gocVar != null) {
                gocVar.c();
            }
            this.b = 0;
            this.a = false;
            eocVar.b = false;
        }
    }
}
