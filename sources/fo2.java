// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fo2 implements sy2, Serializable {
    public final sy2 a;
    public final qy2 b;

    public fo2(qy2 qy2Var, sy2 sy2Var) {
        sy2Var.getClass();
        this.a = sy2Var;
        this.b = qy2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof fo2) {
            fo2 fo2Var = (fo2) obj;
            int i = 2;
            fo2 fo2Var2 = fo2Var;
            int i2 = 2;
            while (true) {
                sy2 sy2Var = fo2Var2.a;
                fo2Var2 = sy2Var instanceof fo2 ? (fo2) sy2Var : null;
                if (fo2Var2 == null) {
                    break;
                }
                i2++;
            }
            fo2 fo2Var3 = this;
            while (true) {
                sy2 sy2Var2 = fo2Var3.a;
                fo2Var3 = sy2Var2 instanceof fo2 ? (fo2) sy2Var2 : null;
                if (fo2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    qy2 qy2Var = this.b;
                    if (!pt5.a(fo2Var.get(qy2Var.getKey()), qy2Var)) {
                        z = false;
                        break;
                    }
                    sy2 sy2Var3 = this.a;
                    if (!(sy2Var3 instanceof fo2)) {
                        sy2Var3.getClass();
                        qy2 qy2Var2 = (qy2) sy2Var3;
                        z = pt5.a(fo2Var.get(qy2Var2.getKey()), qy2Var2);
                        break;
                    }
                    this = (fo2) sy2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // sy2
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(this.a.fold(obj, kt4Var), this.b);
    }

    @Override // sy2
    public final qy2 get(ry2 ry2Var) {
        ry2Var.getClass();
        while (true) {
            qy2 qy2Var = this.b.get(ry2Var);
            if (qy2Var != null) {
                return qy2Var;
            }
            sy2 sy2Var = this.a;
            if (!(sy2Var instanceof fo2)) {
                return sy2Var.get(ry2Var);
            }
            this = (fo2) sy2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // sy2
    public final sy2 minusKey(ry2 ry2Var) {
        ry2Var.getClass();
        qy2 qy2Var = this.b;
        qy2 qy2Var2 = qy2Var.get(ry2Var);
        sy2 sy2Var = this.a;
        if (qy2Var2 != null) {
            return sy2Var;
        }
        sy2 minusKey = sy2Var.minusKey(ry2Var);
        return minusKey == sy2Var ? this : minusKey == z34.a ? qy2Var : new fo2(qy2Var, minusKey);
    }

    @Override // sy2
    public final sy2 plus(sy2 sy2Var) {
        sy2Var.getClass();
        return sy2Var == z34.a ? this : (sy2) sy2Var.fold(this, new eo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new eo2((byte) 0))) + ']';
    }
}
