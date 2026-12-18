// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oq2 implements i13, Serializable {
    public final i13 a;
    public final g13 b;

    public oq2(g13 g13Var, i13 i13Var) {
        i13Var.getClass();
        this.a = i13Var;
        this.b = g13Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof oq2) {
            oq2 oq2Var = (oq2) obj;
            int i = 2;
            oq2 oq2Var2 = oq2Var;
            int i2 = 2;
            while (true) {
                i13 i13Var = oq2Var2.a;
                oq2Var2 = i13Var instanceof oq2 ? (oq2) i13Var : null;
                if (oq2Var2 == null) {
                    break;
                }
                i2++;
            }
            oq2 oq2Var3 = this;
            while (true) {
                i13 i13Var2 = oq2Var3.a;
                oq2Var3 = i13Var2 instanceof oq2 ? (oq2) i13Var2 : null;
                if (oq2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    g13 g13Var = this.b;
                    if (!j36.a(oq2Var.get(g13Var.getKey()), g13Var)) {
                        z = false;
                        break;
                    }
                    i13 i13Var3 = this.a;
                    if (!(i13Var3 instanceof oq2)) {
                        i13Var3.getClass();
                        g13 g13Var2 = (g13) i13Var3;
                        z = j36.a(oq2Var.get(g13Var2.getKey()), g13Var2);
                        break;
                    }
                    this = (oq2) i13Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // i13
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(this.a.fold(obj, l05Var), this.b);
    }

    @Override // i13
    public final g13 get(h13 h13Var) {
        h13Var.getClass();
        while (true) {
            g13 g13Var = this.b.get(h13Var);
            if (g13Var != null) {
                return g13Var;
            }
            i13 i13Var = this.a;
            if (!(i13Var instanceof oq2)) {
                return i13Var.get(h13Var);
            }
            this = (oq2) i13Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // i13
    public final i13 minusKey(h13 h13Var) {
        h13Var.getClass();
        g13 g13Var = this.b;
        g13 g13Var2 = g13Var.get(h13Var);
        i13 i13Var = this.a;
        if (g13Var2 != null) {
            return i13Var;
        }
        i13 minusKey = i13Var.minusKey(h13Var);
        return minusKey == i13Var ? this : minusKey == o84.a ? g13Var : new oq2(g13Var, minusKey);
    }

    @Override // i13
    public final i13 plus(i13 i13Var) {
        i13Var.getClass();
        return i13Var == o84.a ? this : (i13) i13Var.fold(this, new nq2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new nq2((byte) 0))) + ']';
    }
}
