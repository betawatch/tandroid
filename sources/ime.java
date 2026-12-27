// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ime {
    public final jme a = new jme();

    public final void a() {
        jme jmeVar = this.a;
        if (!jmeVar.d) {
            jmeVar.d = true;
            synchronized (jmeVar.a) {
                Iterator it = jmeVar.b.values().iterator();
                while (it.hasNext()) {
                    jme.a((AutoCloseable) it.next());
                }
                Iterator it2 = jmeVar.c.iterator();
                while (it2.hasNext()) {
                    jme.a((AutoCloseable) it2.next());
                }
                jmeVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
