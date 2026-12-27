// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j16 implements fx7 {
    public final bv7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public j16(bv7 bv7Var) {
        this.a = bv7Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            bv7 bv7Var = this.a;
            if (!hasNext) {
                bv7Var.close();
                return;
            }
            bv7Var.g((ws7) it.next());
        }
    }

    @Override // fx7
    public final void g(ws7 ws7Var) {
        if (r0h.a(ws7Var)) {
            this.b.add(ws7Var);
        }
    }

    @Override // fx7
    public final void h(int i, ByteBuffer byteBuffer, q31 q31Var) {
        this.a.h(i, byteBuffer, q31Var);
    }

    @Override // fx7
    public final int k(bx4 bx4Var) {
        bv7 bv7Var = this.a;
        int k = bv7Var.k(bx4Var);
        if (ht7.m(bx4Var.t)) {
            bv7Var.g(new cv7(bx4Var.G));
        }
        return k;
    }
}
