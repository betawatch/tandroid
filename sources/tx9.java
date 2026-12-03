// default package

import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tx9 extends wx9 implements Iterator {
    public ux9 a;
    public ux9 b;
    public final /* synthetic */ byte c;

    public tx9(ux9 ux9Var, ux9 ux9Var2, byte b) {
        this.c = b;
        this.a = ux9Var2;
        this.b = ux9Var;
    }

    @Override // wx9
    public final void a(ux9 ux9Var) {
        ux9 ux9Var2;
        ux9 ux9Var3 = this.a;
        ux9 ux9Var4 = null;
        if (ux9Var3 == ux9Var && ux9Var == this.b) {
            this.b = null;
            this.a = null;
            ux9Var3 = null;
        }
        ux9 ux9Var5 = ux9Var3;
        if (ux9Var3 == ux9Var) {
            switch (this.c) {
                case 0:
                    ux9Var2 = ux9Var3.d;
                    break;
                default:
                    ux9Var2 = ux9Var3.c;
                    break;
            }
            ux9Var5 = ux9Var2;
            this.a = ux9Var5;
        }
        ux9 ux9Var6 = this.b;
        if (ux9Var6 == ux9Var) {
            if (ux9Var6 != ux9Var5 && ux9Var5 != null) {
                ux9Var4 = b(ux9Var6);
            }
            this.b = ux9Var4;
        }
    }

    public final ux9 b(ux9 ux9Var) {
        switch (this.c) {
            case 0:
                return ux9Var.c;
            default:
                return ux9Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ux9 ux9Var = this.b;
        ux9 ux9Var2 = this.a;
        this.b = (ux9Var == ux9Var2 || ux9Var2 == null) ? null : b(ux9Var);
        return ux9Var;
    }
}
