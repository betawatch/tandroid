// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cac implements vd {
    public final /* synthetic */ eac a;

    public /* synthetic */ cac(eac eacVar) {
        this.a = eacVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        hac hacVar = this.a.a;
        Iterator it = hacVar.e.iterator();
        while (it.hasNext()) {
            hacVar.a0(((Integer) it.next()).intValue());
        }
        hacVar.e.clear();
        hacVar.b0();
    }
}
