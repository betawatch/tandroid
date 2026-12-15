// default package

import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9c implements vd {
    public final /* synthetic */ v9c a;

    public /* synthetic */ t9c(v9c v9cVar) {
        this.a = v9cVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        y9c y9cVar = this.a.a;
        Iterator it = y9cVar.e.iterator();
        while (it.hasNext()) {
            y9cVar.a0(((Integer) it.next()).intValue());
        }
        y9cVar.e.clear();
        y9cVar.b0();
    }
}
