// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class kef {
    public final lef a = new lef();

    public final void a() {
        lef lefVar = this.a;
        if (!lefVar.d) {
            lefVar.d = true;
            synchronized (lefVar.a) {
                Iterator it = lefVar.b.values().iterator();
                while (it.hasNext()) {
                    lef.a((AutoCloseable) it.next());
                }
                Iterator it2 = lefVar.c.iterator();
                while (it2.hasNext()) {
                    lef.a((AutoCloseable) it2.next());
                }
                lefVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
