// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mtc extends ptc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ ntc c;

    public mtc(ntc ntcVar) {
        this.c = ntcVar;
    }

    @Override // ptc, otc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        ptc ptcVar = (ptc) this.c.e;
        if (ptcVar != null) {
            ptcVar.b();
        }
    }

    @Override // otc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        ntc ntcVar = this.c;
        if (i == ((ArrayList) ntcVar.c).size()) {
            ptc ptcVar = (ptc) ntcVar.e;
            if (ptcVar != null) {
                ptcVar.c();
            }
            this.b = 0;
            this.a = false;
            ntcVar.b = false;
        }
    }
}
