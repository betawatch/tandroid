// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l16 implements tx7 {
    public final pv7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public l16(pv7 pv7Var) {
        this.a = pv7Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            pv7 pv7Var = this.a;
            if (!hasNext) {
                pv7Var.close();
                return;
            }
            pv7Var.g((kt7) it.next());
        }
    }

    @Override // tx7
    public final void g(kt7 kt7Var) {
        if (f2h.a(kt7Var)) {
            this.b.add(kt7Var);
        }
    }

    @Override // tx7
    public final void h(int i, ByteBuffer byteBuffer, r31 r31Var) {
        this.a.h(i, byteBuffer, r31Var);
    }

    @Override // tx7
    public final int k(cx4 cx4Var) {
        pv7 pv7Var = this.a;
        int k = pv7Var.k(cx4Var);
        if (vt7.m(cx4Var.t)) {
            pv7Var.g(new qv7(cx4Var.G));
        }
        return k;
    }
}
