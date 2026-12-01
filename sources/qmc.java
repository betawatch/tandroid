// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class qmc {
    public final rmc a = new rmc();

    public final void a() {
        rmc rmcVar = this.a;
        if (!rmcVar.d) {
            rmcVar.d = true;
            synchronized (rmcVar.a) {
                Iterator it = rmcVar.b.values().iterator();
                while (it.hasNext()) {
                    rmc.a((AutoCloseable) it.next());
                }
                Iterator it2 = rmcVar.c.iterator();
                while (it2.hasNext()) {
                    rmc.a((AutoCloseable) it2.next());
                }
                rmcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
