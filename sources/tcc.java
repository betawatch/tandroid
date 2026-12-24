// default package

import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tcc implements vd {
    public final /* synthetic */ vcc a;

    public /* synthetic */ tcc(vcc vccVar) {
        this.a = vccVar;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ycc yccVar = this.a.a;
        Iterator it = yccVar.e.iterator();
        while (it.hasNext()) {
            yccVar.Z(((Integer) it.next()).intValue());
        }
        yccVar.e.clear();
        yccVar.a0();
    }
}
