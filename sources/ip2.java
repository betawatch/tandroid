// default package

import java.io.Serializable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ip2 implements a03, Serializable {
    public final a03 a;
    public final yz2 b;

    public ip2(yz2 yz2Var, a03 a03Var) {
        a03Var.getClass();
        this.a = a03Var;
        this.b = yz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ip2) {
            ip2 ip2Var = (ip2) obj;
            int i = 2;
            ip2 ip2Var2 = ip2Var;
            int i2 = 2;
            while (true) {
                a03 a03Var = ip2Var2.a;
                ip2Var2 = a03Var instanceof ip2 ? (ip2) a03Var : null;
                if (ip2Var2 == null) {
                    break;
                }
                i2++;
            }
            ip2 ip2Var3 = this;
            while (true) {
                a03 a03Var2 = ip2Var3.a;
                ip2Var3 = a03Var2 instanceof ip2 ? (ip2) a03Var2 : null;
                if (ip2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    yz2 yz2Var = this.b;
                    if (!ry5.a(ip2Var.get(yz2Var.getKey()), yz2Var)) {
                        z = false;
                        break;
                    }
                    a03 a03Var3 = this.a;
                    if (!(a03Var3 instanceof ip2)) {
                        a03Var3.getClass();
                        yz2 yz2Var2 = (yz2) a03Var3;
                        z = ry5.a(ip2Var.get(yz2Var2.getKey()), yz2Var2);
                        break;
                    }
                    this = (ip2) a03Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a03
    public final Object fold(Object obj, ow4 ow4Var) {
        return ow4Var.invoke(this.a.fold(obj, ow4Var), this.b);
    }

    @Override // a03
    public final yz2 get(zz2 zz2Var) {
        zz2Var.getClass();
        while (true) {
            yz2 yz2Var = this.b.get(zz2Var);
            if (yz2Var != null) {
                return yz2Var;
            }
            a03 a03Var = this.a;
            if (!(a03Var instanceof ip2)) {
                return a03Var.get(zz2Var);
            }
            this = (ip2) a03Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // a03
    public final a03 minusKey(zz2 zz2Var) {
        zz2Var.getClass();
        yz2 yz2Var = this.b;
        yz2 yz2Var2 = yz2Var.get(zz2Var);
        a03 a03Var = this.a;
        if (yz2Var2 != null) {
            return a03Var;
        }
        a03 minusKey = a03Var.minusKey(zz2Var);
        return minusKey == a03Var ? this : minusKey == t54.a ? yz2Var : new ip2(yz2Var, minusKey);
    }

    @Override // a03
    public final a03 plus(a03 a03Var) {
        a03Var.getClass();
        return a03Var == t54.a ? this : (a03) a03Var.fold(this, new hp2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new hp2((byte) 0))) + ']';
    }
}
