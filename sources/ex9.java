// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ex9 extends hx9 implements Iterator {
    public fx9 a;
    public fx9 b;
    public final /* synthetic */ byte c;

    public ex9(fx9 fx9Var, fx9 fx9Var2, byte b) {
        this.c = b;
        this.a = fx9Var2;
        this.b = fx9Var;
    }

    @Override // hx9
    public final void a(fx9 fx9Var) {
        fx9 fx9Var2;
        fx9 fx9Var3 = this.a;
        fx9 fx9Var4 = null;
        if (fx9Var3 == fx9Var && fx9Var == this.b) {
            this.b = null;
            this.a = null;
            fx9Var3 = null;
        }
        fx9 fx9Var5 = fx9Var3;
        if (fx9Var3 == fx9Var) {
            switch (this.c) {
                case 0:
                    fx9Var2 = fx9Var3.d;
                    break;
                default:
                    fx9Var2 = fx9Var3.c;
                    break;
            }
            fx9Var5 = fx9Var2;
            this.a = fx9Var5;
        }
        fx9 fx9Var6 = this.b;
        if (fx9Var6 == fx9Var) {
            if (fx9Var6 != fx9Var5 && fx9Var5 != null) {
                fx9Var4 = b(fx9Var6);
            }
            this.b = fx9Var4;
        }
    }

    public final fx9 b(fx9 fx9Var) {
        switch (this.c) {
            case 0:
                return fx9Var.c;
            default:
                return fx9Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        fx9 fx9Var = this.b;
        fx9 fx9Var2 = this.a;
        this.b = (fx9Var == fx9Var2 || fx9Var2 == null) ? null : b(fx9Var);
        return fx9Var;
    }
}
