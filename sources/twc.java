// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class twc extends wwc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ uwc c;

    public twc(uwc uwcVar) {
        this.c = uwcVar;
    }

    @Override // wwc, vwc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        wwc wwcVar = (wwc) this.c.e;
        if (wwcVar != null) {
            wwcVar.b();
        }
    }

    @Override // vwc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        uwc uwcVar = this.c;
        if (i == ((ArrayList) uwcVar.c).size()) {
            wwc wwcVar = (wwc) uwcVar.e;
            if (wwcVar != null) {
                wwcVar.c();
            }
            this.b = 0;
            this.a = false;
            uwcVar.b = false;
        }
    }
}
