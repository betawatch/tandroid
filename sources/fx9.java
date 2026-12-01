// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fx9 extends gx9 implements Iterator {
    public ex9 a;
    public boolean b = true;
    public final /* synthetic */ hx9 c;

    public fx9(hx9 hx9Var) {
        this.c = hx9Var;
    }

    @Override // gx9
    public final void a(ex9 ex9Var) {
        ex9 ex9Var2 = this.a;
        if (ex9Var == ex9Var2) {
            ex9 ex9Var3 = ex9Var2.d;
            this.a = ex9Var3;
            this.b = ex9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        ex9 ex9Var = this.a;
        return (ex9Var == null || ex9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            ex9 ex9Var = this.c.a;
            this.a = ex9Var;
            return ex9Var;
        }
        ex9 ex9Var2 = this.a;
        ex9 ex9Var3 = ex9Var2 != null ? ex9Var2.c : null;
        this.a = ex9Var3;
        return ex9Var3;
    }
}
