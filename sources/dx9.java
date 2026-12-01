// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dx9 extends gx9 implements Iterator {
    public ex9 a;
    public ex9 b;
    public final /* synthetic */ byte c;

    public dx9(ex9 ex9Var, ex9 ex9Var2, byte b) {
        this.c = b;
        this.a = ex9Var2;
        this.b = ex9Var;
    }

    @Override // gx9
    public final void a(ex9 ex9Var) {
        ex9 ex9Var2;
        ex9 ex9Var3 = this.a;
        ex9 ex9Var4 = null;
        if (ex9Var3 == ex9Var && ex9Var == this.b) {
            this.b = null;
            this.a = null;
            ex9Var3 = null;
        }
        ex9 ex9Var5 = ex9Var3;
        if (ex9Var3 == ex9Var) {
            switch (this.c) {
                case 0:
                    ex9Var2 = ex9Var3.d;
                    break;
                default:
                    ex9Var2 = ex9Var3.c;
                    break;
            }
            ex9Var5 = ex9Var2;
            this.a = ex9Var5;
        }
        ex9 ex9Var6 = this.b;
        if (ex9Var6 == ex9Var) {
            if (ex9Var6 != ex9Var5 && ex9Var5 != null) {
                ex9Var4 = b(ex9Var6);
            }
            this.b = ex9Var4;
        }
    }

    public final ex9 b(ex9 ex9Var) {
        switch (this.c) {
            case 0:
                return ex9Var.c;
            default:
                return ex9Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ex9 ex9Var = this.b;
        ex9 ex9Var2 = this.a;
        this.b = (ex9Var == ex9Var2 || ex9Var2 == null) ? null : b(ex9Var);
        return ex9Var;
    }
}
