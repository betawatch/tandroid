// default package

import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class qkc {
    public final rkc a = new rkc();

    public final void a() {
        rkc rkcVar = this.a;
        if (!rkcVar.d) {
            rkcVar.d = true;
            synchronized (rkcVar.a) {
                Iterator it = rkcVar.b.values().iterator();
                while (it.hasNext()) {
                    rkc.a((AutoCloseable) it.next());
                }
                Iterator it2 = rkcVar.c.iterator();
                while (it2.hasNext()) {
                    rkc.a((AutoCloseable) it2.next());
                }
                rkcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
