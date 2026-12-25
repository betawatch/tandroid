// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pr2 implements i23, Serializable {
    public final i23 a;
    public final g23 b;

    public pr2(g23 g23Var, i23 i23Var) {
        i23Var.getClass();
        this.a = i23Var;
        this.b = g23Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof pr2) {
            pr2 pr2Var = (pr2) obj;
            int i = 2;
            pr2 pr2Var2 = pr2Var;
            int i2 = 2;
            while (true) {
                i23 i23Var = pr2Var2.a;
                pr2Var2 = i23Var instanceof pr2 ? (pr2) i23Var : null;
                if (pr2Var2 == null) {
                    break;
                }
                i2++;
            }
            pr2 pr2Var3 = this;
            while (true) {
                i23 i23Var2 = pr2Var3.a;
                pr2Var3 = i23Var2 instanceof pr2 ? (pr2) i23Var2 : null;
                if (pr2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    g23 g23Var = this.b;
                    if (!n46.a(pr2Var.get(g23Var.getKey()), g23Var)) {
                        z = false;
                        break;
                    }
                    i23 i23Var3 = this.a;
                    if (!(i23Var3 instanceof pr2)) {
                        i23Var3.getClass();
                        g23 g23Var2 = (g23) i23Var3;
                        z = n46.a(pr2Var.get(g23Var2.getKey()), g23Var2);
                        break;
                    }
                    this = (pr2) i23Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // i23
    public final Object fold(Object obj, o15 o15Var) {
        return o15Var.invoke(this.a.fold(obj, o15Var), this.b);
    }

    @Override // i23
    public final g23 get(h23 h23Var) {
        h23Var.getClass();
        while (true) {
            g23 g23Var = this.b.get(h23Var);
            if (g23Var != null) {
                return g23Var;
            }
            i23 i23Var = this.a;
            if (!(i23Var instanceof pr2)) {
                return i23Var.get(h23Var);
            }
            this = (pr2) i23Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // i23
    public final i23 minusKey(h23 h23Var) {
        h23Var.getClass();
        g23 g23Var = this.b;
        g23 g23Var2 = g23Var.get(h23Var);
        i23 i23Var = this.a;
        if (g23Var2 != null) {
            return i23Var;
        }
        i23 minusKey = i23Var.minusKey(h23Var);
        return minusKey == i23Var ? this : minusKey == t94.a ? g23Var : new pr2(g23Var, minusKey);
    }

    @Override // i23
    public final i23 plus(i23 i23Var) {
        i23Var.getClass();
        return i23Var == t94.a ? this : (i23) i23Var.fold(this, new or2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new or2((byte) 0))) + ']';
    }
}
