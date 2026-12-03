// default package

import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class po2 implements kz2, Serializable {
    public final kz2 a;
    public final iz2 b;

    public po2(iz2 iz2Var, kz2 kz2Var) {
        kz2Var.getClass();
        this.a = kz2Var;
        this.b = iz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof po2) {
            po2 po2Var = (po2) obj;
            int i = 2;
            po2 po2Var2 = po2Var;
            int i2 = 2;
            while (true) {
                kz2 kz2Var = po2Var2.a;
                po2Var2 = kz2Var instanceof po2 ? (po2) kz2Var : null;
                if (po2Var2 == null) {
                    break;
                }
                i2++;
            }
            po2 po2Var3 = this;
            while (true) {
                kz2 kz2Var2 = po2Var3.a;
                po2Var3 = kz2Var2 instanceof po2 ? (po2) kz2Var2 : null;
                if (po2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    iz2 iz2Var = this.b;
                    if (!qv5.a(po2Var.get(iz2Var.getKey()), iz2Var)) {
                        z = false;
                        break;
                    }
                    kz2 kz2Var3 = this.a;
                    if (!(kz2Var3 instanceof po2)) {
                        kz2Var3.getClass();
                        iz2 iz2Var2 = (iz2) kz2Var3;
                        z = qv5.a(po2Var.get(iz2Var2.getKey()), iz2Var2);
                        break;
                    }
                    this = (po2) kz2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kz2
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(this.a.fold(obj, bv4Var), this.b);
    }

    @Override // kz2
    public final iz2 get(jz2 jz2Var) {
        jz2Var.getClass();
        while (true) {
            iz2 iz2Var = this.b.get(jz2Var);
            if (iz2Var != null) {
                return iz2Var;
            }
            kz2 kz2Var = this.a;
            if (!(kz2Var instanceof po2)) {
                return kz2Var.get(jz2Var);
            }
            this = (po2) kz2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // kz2
    public final kz2 minusKey(jz2 jz2Var) {
        jz2Var.getClass();
        iz2 iz2Var = this.b;
        iz2 iz2Var2 = iz2Var.get(jz2Var);
        kz2 kz2Var = this.a;
        if (iz2Var2 != null) {
            return kz2Var;
        }
        kz2 minusKey = kz2Var.minusKey(jz2Var);
        return minusKey == kz2Var ? this : minusKey == y44.a ? iz2Var : new po2(iz2Var, minusKey);
    }

    @Override // kz2
    public final kz2 plus(kz2 kz2Var) {
        kz2Var.getClass();
        return kz2Var == y44.a ? this : (kz2) kz2Var.fold(this, new oo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new oo2((byte) 0))) + ']';
    }
}
