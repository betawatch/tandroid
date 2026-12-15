// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class atc extends dtc {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ btc c;

    public atc(btc btcVar) {
        this.c = btcVar;
    }

    @Override // dtc, ctc
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        dtc dtcVar = (dtc) this.c.e;
        if (dtcVar != null) {
            dtcVar.b();
        }
    }

    @Override // ctc
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        btc btcVar = this.c;
        if (i == ((ArrayList) btcVar.c).size()) {
            dtc dtcVar = (dtc) btcVar.e;
            if (dtcVar != null) {
                dtcVar.c();
            }
            this.b = 0;
            this.a = false;
            btcVar.b = false;
        }
    }
}
