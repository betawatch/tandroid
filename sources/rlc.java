// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rlc extends ulc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ slc c;

    public rlc(slc slcVar) {
        this.c = slcVar;
    }

    @Override // ulc, tlc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        ulc ulcVar = (ulc) this.c.e;
        if (ulcVar != null) {
            ulcVar.b();
        }
    }

    @Override // tlc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        slc slcVar = this.c;
        if (i == ((ArrayList) slcVar.c).size()) {
            ulc ulcVar = (ulc) slcVar.e;
            if (ulcVar != null) {
                ulcVar.c();
            }
            this.b = 0;
            this.a = false;
            slcVar.b = false;
        }
    }
}
