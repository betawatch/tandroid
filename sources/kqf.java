// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class kqf {
    public final lqf a = new lqf();

    public final void a() {
        lqf lqfVar = this.a;
        if (!lqfVar.d) {
            lqfVar.d = true;
            synchronized (lqfVar.a) {
                Iterator it = lqfVar.b.values().iterator();
                while (it.hasNext()) {
                    lqf.a((AutoCloseable) it.next());
                }
                Iterator it2 = lqfVar.c.iterator();
                while (it2.hasNext()) {
                    lqf.a((AutoCloseable) it2.next());
                }
                lqfVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
