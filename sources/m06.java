// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m06 implements mw7 {
    public final hu7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public m06(hu7 hu7Var) {
        this.a = hu7Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hu7 hu7Var = this.a;
            if (!hasNext) {
                hu7Var.close();
                return;
            }
            hu7Var.f((cs7) it.next());
        }
    }

    @Override // mw7
    public final void f(cs7 cs7Var) {
        if (jgf.a(cs7Var)) {
            this.b.add(cs7Var);
        }
    }

    @Override // mw7
    public final void g(int i, ByteBuffer byteBuffer, x21 x21Var) {
        this.a.g(i, byteBuffer, x21Var);
    }

    @Override // mw7
    public final int j(ew4 ew4Var) {
        hu7 hu7Var = this.a;
        int j = hu7Var.j(ew4Var);
        if (ns7.m(ew4Var.t)) {
            hu7Var.f(new iu7(ew4Var.G));
        }
        return j;
    }
}
