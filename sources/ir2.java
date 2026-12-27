// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ir2 implements b23, Serializable {
    public final b23 a;
    public final z13 b;

    public ir2(z13 z13Var, b23 b23Var) {
        b23Var.getClass();
        this.a = b23Var;
        this.b = z13Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ir2) {
            ir2 ir2Var = (ir2) obj;
            int i = 2;
            ir2 ir2Var2 = ir2Var;
            int i2 = 2;
            while (true) {
                b23 b23Var = ir2Var2.a;
                ir2Var2 = b23Var instanceof ir2 ? (ir2) b23Var : null;
                if (ir2Var2 == null) {
                    break;
                }
                i2++;
            }
            ir2 ir2Var3 = this;
            while (true) {
                b23 b23Var2 = ir2Var3.a;
                ir2Var3 = b23Var2 instanceof ir2 ? (ir2) b23Var2 : null;
                if (ir2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    z13 z13Var = this.b;
                    if (!g46.a(ir2Var.get(z13Var.getKey()), z13Var)) {
                        z = false;
                        break;
                    }
                    b23 b23Var3 = this.a;
                    if (!(b23Var3 instanceof ir2)) {
                        b23Var3.getClass();
                        z13 z13Var2 = (z13) b23Var3;
                        z = g46.a(ir2Var.get(z13Var2.getKey()), z13Var2);
                        break;
                    }
                    this = (ir2) b23Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // b23
    public final Object fold(Object obj, j15 j15Var) {
        return j15Var.invoke(this.a.fold(obj, j15Var), this.b);
    }

    @Override // b23
    public final z13 get(a23 a23Var) {
        a23Var.getClass();
        while (true) {
            z13 z13Var = this.b.get(a23Var);
            if (z13Var != null) {
                return z13Var;
            }
            b23 b23Var = this.a;
            if (!(b23Var instanceof ir2)) {
                return b23Var.get(a23Var);
            }
            this = (ir2) b23Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // b23
    public final b23 minusKey(a23 a23Var) {
        a23Var.getClass();
        z13 z13Var = this.b;
        z13 z13Var2 = z13Var.get(a23Var);
        b23 b23Var = this.a;
        if (z13Var2 != null) {
            return b23Var;
        }
        b23 minusKey = b23Var.minusKey(a23Var);
        return minusKey == b23Var ? this : minusKey == o94.a ? z13Var : new ir2(z13Var, minusKey);
    }

    @Override // b23
    public final b23 plus(b23 b23Var) {
        b23Var.getClass();
        return b23Var == o94.a ? this : (b23) b23Var.fold(this, new hr2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new hr2((byte) 0))) + ']';
    }
}
