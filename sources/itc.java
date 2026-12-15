// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class itc extends ltc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ jtc c;

    public itc(jtc jtcVar) {
        this.c = jtcVar;
    }

    @Override // ltc, ktc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        ltc ltcVar = (ltc) this.c.e;
        if (ltcVar != null) {
            ltcVar.b();
        }
    }

    @Override // ktc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        jtc jtcVar = this.c;
        if (i == ((ArrayList) jtcVar.c).size()) {
            ltc ltcVar = (ltc) jtcVar.e;
            if (ltcVar != null) {
                ltcVar.c();
            }
            this.b = 0;
            this.a = false;
            jtcVar.b = false;
        }
    }
}
