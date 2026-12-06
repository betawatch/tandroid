// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oz9 extends pz9 implements Iterator {
    public nz9 a;
    public boolean b = true;
    public final /* synthetic */ qz9 c;

    public oz9(qz9 qz9Var) {
        this.c = qz9Var;
    }

    @Override // pz9
    public final void a(nz9 nz9Var) {
        nz9 nz9Var2 = this.a;
        if (nz9Var == nz9Var2) {
            nz9 nz9Var3 = nz9Var2.d;
            this.a = nz9Var3;
            this.b = nz9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        nz9 nz9Var = this.a;
        return (nz9Var == null || nz9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            nz9 nz9Var = this.c.a;
            this.a = nz9Var;
            return nz9Var;
        }
        nz9 nz9Var2 = this.a;
        nz9 nz9Var3 = nz9Var2 != null ? nz9Var2.c : null;
        this.a = nz9Var3;
        return nz9Var3;
    }
}
