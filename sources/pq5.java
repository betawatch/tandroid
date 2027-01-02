// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pq5 implements al7 {
    public final wi7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public pq5(wi7 wi7Var) {
        this.a = wi7Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            wi7 wi7Var = this.a;
            if (!hasNext) {
                wi7Var.close();
                return;
            }
            wi7Var.g((rg7) it.next());
        }
    }

    @Override // al7
    public final void g(rg7 rg7Var) {
        if (x4i.a(rg7Var)) {
            this.b.add(rg7Var);
        }
    }

    @Override // al7
    public final void h(int i, ByteBuffer byteBuffer, z11 z11Var) {
        this.a.h(i, byteBuffer, z11Var);
    }

    @Override // al7
    public final int k(wo4 wo4Var) {
        wi7 wi7Var = this.a;
        int k = wi7Var.k(wo4Var);
        if (ch7.m(wo4Var.t)) {
            wi7Var.g(new xi7(wo4Var.G));
        }
        return k;
    }
}
