// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class soc {
    public final /* synthetic */ bpc a;
    public final /* synthetic */ epc b;

    public soc(epc epcVar, bpc bpcVar) {
        this.b = epcVar;
        this.a = bpcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        epc epcVar = this.b;
        uoc uocVar = epcVar.n;
        if (z) {
            gn9 adapter = uocVar.getAdapter();
            smb smbVar = epcVar.w;
            if (adapter == smbVar) {
                return;
            } else {
                uocVar.setAdapter(smbVar);
            }
        } else {
            gn9 adapter2 = uocVar.getAdapter();
            dpc dpcVar = epcVar.s;
            if (adapter2 == dpcVar) {
                return;
            } else {
                uocVar.setAdapter(dpcVar);
            }
        }
        if (uocVar.getAdapter().b() > 0) {
            epcVar.r.h1(0, cm.M(58.0f) + (-uocVar.getPaddingTop()) + epcVar.I, false);
        }
    }
}
