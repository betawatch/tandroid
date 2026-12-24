// default package

import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class hvc {
    public final ivc a = new ivc();

    public final void a() {
        ivc ivcVar = this.a;
        if (!ivcVar.d) {
            ivcVar.d = true;
            synchronized (ivcVar.a) {
                Iterator it = ivcVar.b.values().iterator();
                while (it.hasNext()) {
                    ivc.a((AutoCloseable) it.next());
                }
                Iterator it2 = ivcVar.c.iterator();
                while (it2.hasNext()) {
                    ivc.a((AutoCloseable) it2.next());
                }
                ivcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
