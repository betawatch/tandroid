// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class in2 implements xx2, Serializable {
    public final xx2 a;
    public final vx2 b;

    public in2(vx2 vx2Var, xx2 xx2Var) {
        xx2Var.getClass();
        this.a = xx2Var;
        this.b = vx2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof in2) {
            in2 in2Var = (in2) obj;
            int i = 2;
            in2 in2Var2 = in2Var;
            int i2 = 2;
            while (true) {
                xx2 xx2Var = in2Var2.a;
                in2Var2 = xx2Var instanceof in2 ? (in2) xx2Var : null;
                if (in2Var2 == null) {
                    break;
                }
                i2++;
            }
            in2 in2Var3 = this;
            while (true) {
                xx2 xx2Var2 = in2Var3.a;
                in2Var3 = xx2Var2 instanceof in2 ? (in2) xx2Var2 : null;
                if (in2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    vx2 vx2Var = this.b;
                    if (!xt5.a(in2Var.get(vx2Var.getKey()), vx2Var)) {
                        z = false;
                        break;
                    }
                    xx2 xx2Var3 = this.a;
                    if (!(xx2Var3 instanceof in2)) {
                        xx2Var3.getClass();
                        vx2 vx2Var2 = (vx2) xx2Var3;
                        z = xt5.a(in2Var.get(vx2Var2.getKey()), vx2Var2);
                        break;
                    }
                    this = (in2) xx2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // xx2
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(this.a.fold(obj, kt4Var), this.b);
    }

    @Override // xx2
    public final vx2 get(wx2 wx2Var) {
        wx2Var.getClass();
        while (true) {
            vx2 vx2Var = this.b.get(wx2Var);
            if (vx2Var != null) {
                return vx2Var;
            }
            xx2 xx2Var = this.a;
            if (!(xx2Var instanceof in2)) {
                return xx2Var.get(wx2Var);
            }
            this = (in2) xx2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // xx2
    public final xx2 minusKey(wx2 wx2Var) {
        wx2Var.getClass();
        vx2 vx2Var = this.b;
        vx2 vx2Var2 = vx2Var.get(wx2Var);
        xx2 xx2Var = this.a;
        if (vx2Var2 != null) {
            return xx2Var;
        }
        xx2 minusKey = xx2Var.minusKey(wx2Var);
        return minusKey == xx2Var ? this : minusKey == g34.a ? vx2Var : new in2(vx2Var, minusKey);
    }

    @Override // xx2
    public final xx2 plus(xx2 xx2Var) {
        xx2Var.getClass();
        return xx2Var == g34.a ? this : (xx2) xx2Var.fold(this, new hn2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new hn2((byte) 0))) + ']';
    }
}
