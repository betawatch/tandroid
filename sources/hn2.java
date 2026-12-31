// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hn2 implements ux2, Serializable {
    public final ux2 a;
    public final sx2 b;

    public hn2(sx2 sx2Var, ux2 ux2Var) {
        ux2Var.getClass();
        this.a = ux2Var;
        this.b = sx2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof hn2) {
            hn2 hn2Var = (hn2) obj;
            int i = 2;
            hn2 hn2Var2 = hn2Var;
            int i2 = 2;
            while (true) {
                ux2 ux2Var = hn2Var2.a;
                hn2Var2 = ux2Var instanceof hn2 ? (hn2) ux2Var : null;
                if (hn2Var2 == null) {
                    break;
                }
                i2++;
            }
            hn2 hn2Var3 = this;
            while (true) {
                ux2 ux2Var2 = hn2Var3.a;
                hn2Var3 = ux2Var2 instanceof hn2 ? (hn2) ux2Var2 : null;
                if (hn2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    sx2 sx2Var = this.b;
                    if (!lv5.a(hn2Var.get(sx2Var.getKey()), sx2Var)) {
                        z = false;
                        break;
                    }
                    ux2 ux2Var3 = this.a;
                    if (!(ux2Var3 instanceof hn2)) {
                        ux2Var3.getClass();
                        sx2 sx2Var2 = (sx2) ux2Var3;
                        z = lv5.a(hn2Var.get(sx2Var2.getKey()), sx2Var2);
                        break;
                    }
                    this = (hn2) ux2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ux2
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(this.a.fold(obj, vu4Var), this.b);
    }

    @Override // ux2
    public final sx2 get(tx2 tx2Var) {
        tx2Var.getClass();
        while (true) {
            sx2 sx2Var = this.b.get(tx2Var);
            if (sx2Var != null) {
                return sx2Var;
            }
            ux2 ux2Var = this.a;
            if (!(ux2Var instanceof hn2)) {
                return ux2Var.get(tx2Var);
            }
            this = (hn2) ux2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // ux2
    public final ux2 minusKey(tx2 tx2Var) {
        tx2Var.getClass();
        sx2 sx2Var = this.b;
        sx2 sx2Var2 = sx2Var.get(tx2Var);
        ux2 ux2Var = this.a;
        if (sx2Var2 != null) {
            return ux2Var;
        }
        ux2 minusKey = ux2Var.minusKey(tx2Var);
        return minusKey == ux2Var ? this : minusKey == c44.a ? sx2Var : new hn2(sx2Var, minusKey);
    }

    @Override // ux2
    public final ux2 plus(ux2 ux2Var) {
        ux2Var.getClass();
        return ux2Var == c44.a ? this : (ux2) ux2Var.fold(this, new gn2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new gn2((byte) 0))) + ']';
    }
}
