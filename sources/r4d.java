// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class r4d {
    public final s4d a = new s4d();

    public final void a() {
        s4d s4dVar = this.a;
        if (!s4dVar.d) {
            s4dVar.d = true;
            synchronized (s4dVar.a) {
                Iterator it = s4dVar.b.values().iterator();
                while (it.hasNext()) {
                    s4d.a((AutoCloseable) it.next());
                }
                Iterator it2 = s4dVar.c.iterator();
                while (it2.hasNext()) {
                    s4d.a((AutoCloseable) it2.next());
                }
                s4dVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
