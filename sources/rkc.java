// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rkc implements we {
    public final /* synthetic */ tkc a;

    public /* synthetic */ rkc(tkc tkcVar) {
        this.a = tkcVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        wkc wkcVar = this.a.a;
        Iterator it = wkcVar.e.iterator();
        while (it.hasNext()) {
            wkcVar.g0(((Integer) it.next()).intValue());
        }
        wkcVar.e.clear();
        wkcVar.h0();
    }
}
