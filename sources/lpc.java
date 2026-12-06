// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class lpc {
    public final mpc a = new mpc();

    public final void a() {
        mpc mpcVar = this.a;
        if (!mpcVar.d) {
            mpcVar.d = true;
            synchronized (mpcVar.a) {
                Iterator it = mpcVar.b.values().iterator();
                while (it.hasNext()) {
                    mpc.a((AutoCloseable) it.next());
                }
                Iterator it2 = mpcVar.c.iterator();
                while (it2.hasNext()) {
                    mpc.a((AutoCloseable) it2.next());
                }
                mpcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
