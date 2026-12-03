// default package

import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5c implements md {
    public final /* synthetic */ t5c a;

    public /* synthetic */ r5c(t5c t5cVar) {
        this.a = t5cVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        w5c w5cVar = this.a.a;
        Iterator it = w5cVar.e.iterator();
        while (it.hasNext()) {
            w5cVar.Z(((Integer) it.next()).intValue());
        }
        w5cVar.e.clear();
        w5cVar.a0();
    }
}
