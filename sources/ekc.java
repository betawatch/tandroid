// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ekc {
    public final fkc a = new fkc();

    public final void a() {
        fkc fkcVar = this.a;
        if (!fkcVar.d) {
            fkcVar.d = true;
            synchronized (fkcVar.a) {
                Iterator it = fkcVar.b.values().iterator();
                while (it.hasNext()) {
                    fkc.a((AutoCloseable) it.next());
                }
                Iterator it2 = fkcVar.c.iterator();
                while (it2.hasNext()) {
                    fkc.a((AutoCloseable) it2.next());
                }
                fkcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
