// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gx9 extends hx9 implements Iterator {
    public fx9 a;
    public boolean b = true;
    public final /* synthetic */ ix9 c;

    public gx9(ix9 ix9Var) {
        this.c = ix9Var;
    }

    @Override // hx9
    public final void a(fx9 fx9Var) {
        fx9 fx9Var2 = this.a;
        if (fx9Var == fx9Var2) {
            fx9 fx9Var3 = fx9Var2.d;
            this.a = fx9Var3;
            this.b = fx9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        fx9 fx9Var = this.a;
        return (fx9Var == null || fx9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            fx9 fx9Var = this.c.a;
            this.a = fx9Var;
            return fx9Var;
        }
        fx9 fx9Var2 = this.a;
        fx9 fx9Var3 = fx9Var2 != null ? fx9Var2.c : null;
        this.a = fx9Var3;
        return fx9Var3;
    }
}
