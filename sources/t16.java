// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t16 implements xx7 {
    public final tv7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public t16(tv7 tv7Var) {
        this.a = tv7Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            tv7 tv7Var = this.a;
            if (!hasNext) {
                tv7Var.close();
                return;
            }
            tv7Var.g((ot7) it.next());
        }
    }

    @Override // xx7
    public final void g(ot7 ot7Var) {
        if (wif.a(ot7Var)) {
            this.b.add(ot7Var);
        }
    }

    @Override // xx7
    public final void h(int i, ByteBuffer byteBuffer, x31 x31Var) {
        this.a.h(i, byteBuffer, x31Var);
    }

    @Override // xx7
    public final int k(ix4 ix4Var) {
        tv7 tv7Var = this.a;
        int k = tv7Var.k(ix4Var);
        if (zt7.m(ix4Var.t)) {
            tv7Var.g(new uv7(ix4Var.G));
        }
        return k;
    }
}
