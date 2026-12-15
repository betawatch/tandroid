// default package

import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class orc {
    public final prc a = new prc();

    public final void a() {
        prc prcVar = this.a;
        if (!prcVar.d) {
            prcVar.d = true;
            synchronized (prcVar.a) {
                Iterator it = prcVar.b.values().iterator();
                while (it.hasNext()) {
                    prc.a((AutoCloseable) it.next());
                }
                Iterator it2 = prcVar.c.iterator();
                while (it2.hasNext()) {
                    prc.a((AutoCloseable) it2.next());
                }
                prcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
