// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7c implements td {
    public final /* synthetic */ o7c a;

    public /* synthetic */ m7c(o7c o7cVar) {
        this.a = o7cVar;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        r7c r7cVar = this.a.a;
        Iterator it = r7cVar.e.iterator();
        while (it.hasNext()) {
            r7cVar.Z(((Integer) it.next()).intValue());
        }
        r7cVar.e.clear();
        r7cVar.a0();
    }
}
