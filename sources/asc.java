// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class asc {
    public final bsc a = new bsc();

    public final void a() {
        bsc bscVar = this.a;
        if (!bscVar.d) {
            bscVar.d = true;
            synchronized (bscVar.a) {
                Iterator it = bscVar.b.values().iterator();
                while (it.hasNext()) {
                    bsc.a((AutoCloseable) it.next());
                }
                Iterator it2 = bscVar.c.iterator();
                while (it2.hasNext()) {
                    bsc.a((AutoCloseable) it2.next());
                }
                bscVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
