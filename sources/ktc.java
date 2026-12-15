// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ktc extends ntc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ ltc c;

    public ktc(ltc ltcVar) {
        this.c = ltcVar;
    }

    @Override // ntc, mtc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        ntc ntcVar = (ntc) this.c.e;
        if (ntcVar != null) {
            ntcVar.b();
        }
    }

    @Override // mtc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        ltc ltcVar = this.c;
        if (i == ((ArrayList) ltcVar.c).size()) {
            ntc ntcVar = (ntc) ltcVar.e;
            if (ntcVar != null) {
                ntcVar.c();
            }
            this.b = 0;
            this.a = false;
            ltcVar.b = false;
        }
    }
}
