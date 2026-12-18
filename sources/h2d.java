// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class h2d {
    public final i2d a = new i2d();

    public final void a() {
        i2d i2dVar = this.a;
        if (!i2dVar.d) {
            i2dVar.d = true;
            synchronized (i2dVar.a) {
                Iterator it = i2dVar.b.values().iterator();
                while (it.hasNext()) {
                    i2d.a((AutoCloseable) it.next());
                }
                Iterator it2 = i2dVar.c.iterator();
                while (it2.hasNext()) {
                    i2d.a((AutoCloseable) it2.next());
                }
                i2dVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
