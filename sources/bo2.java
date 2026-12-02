// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class bo2 implements qy2, Serializable {
    public final qy2 a;
    public final oy2 b;

    public bo2(oy2 oy2Var, qy2 qy2Var) {
        qy2Var.getClass();
        this.a = qy2Var;
        this.b = oy2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof bo2) {
            bo2 bo2Var = (bo2) obj;
            int i = 2;
            bo2 bo2Var2 = bo2Var;
            int i2 = 2;
            while (true) {
                qy2 qy2Var = bo2Var2.a;
                bo2Var2 = qy2Var instanceof bo2 ? (bo2) qy2Var : null;
                if (bo2Var2 == null) {
                    break;
                }
                i2++;
            }
            bo2 bo2Var3 = this;
            while (true) {
                qy2 qy2Var2 = bo2Var3.a;
                bo2Var3 = qy2Var2 instanceof bo2 ? (bo2) qy2Var2 : null;
                if (bo2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    oy2 oy2Var = this.b;
                    if (!uu5.a(bo2Var.get(oy2Var.getKey()), oy2Var)) {
                        z = false;
                        break;
                    }
                    qy2 qy2Var3 = this.a;
                    if (!(qy2Var3 instanceof bo2)) {
                        qy2Var3.getClass();
                        oy2 oy2Var2 = (oy2) qy2Var3;
                        z = uu5.a(bo2Var.get(oy2Var2.getKey()), oy2Var2);
                        break;
                    }
                    this = (bo2) qy2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qy2
    public final Object fold(Object obj, gu4 gu4Var) {
        return gu4Var.invoke(this.a.fold(obj, gu4Var), this.b);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        py2Var.getClass();
        while (true) {
            oy2 oy2Var = this.b.get(py2Var);
            if (oy2Var != null) {
                return oy2Var;
            }
            qy2 qy2Var = this.a;
            if (!(qy2Var instanceof bo2)) {
                return qy2Var.get(py2Var);
            }
            this = (bo2) qy2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        py2Var.getClass();
        oy2 oy2Var = this.b;
        oy2 oy2Var2 = oy2Var.get(py2Var);
        qy2 qy2Var = this.a;
        if (oy2Var2 != null) {
            return qy2Var;
        }
        qy2 minusKey = qy2Var.minusKey(py2Var);
        return minusKey == qy2Var ? this : minusKey == c44.a ? oy2Var : new bo2(oy2Var, minusKey);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        qy2Var.getClass();
        return qy2Var == c44.a ? this : (qy2) qy2Var.fold(this, new ao2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new ao2((byte) 0))) + ']';
    }
}
