// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kp2 implements d03, Serializable {
    public final d03 a;
    public final b03 b;

    public kp2(b03 b03Var, d03 d03Var) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = b03Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof kp2) {
            kp2 kp2Var = (kp2) obj;
            int i = 2;
            kp2 kp2Var2 = kp2Var;
            int i2 = 2;
            while (true) {
                d03 d03Var = kp2Var2.a;
                kp2Var2 = d03Var instanceof kp2 ? (kp2) d03Var : null;
                if (kp2Var2 == null) {
                    break;
                }
                i2++;
            }
            kp2 kp2Var3 = this;
            while (true) {
                d03 d03Var2 = kp2Var3.a;
                kp2Var3 = d03Var2 instanceof kp2 ? (kp2) d03Var2 : null;
                if (kp2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    b03 b03Var = this.b;
                    if (!ey5.a(kp2Var.get(b03Var.getKey()), b03Var)) {
                        z = false;
                        break;
                    }
                    d03 d03Var3 = this.a;
                    if (!(d03Var3 instanceof kp2)) {
                        d03Var3.getClass();
                        b03 b03Var2 = (b03) d03Var3;
                        z = ey5.a(kp2Var.get(b03Var2.getKey()), b03Var2);
                        break;
                    }
                    this = (kp2) d03Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // d03
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(this.a.fold(obj, hw4Var), this.b);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        c03Var.getClass();
        while (true) {
            b03 b03Var = this.b.get(c03Var);
            if (b03Var != null) {
                return b03Var;
            }
            d03 d03Var = this.a;
            if (!(d03Var instanceof kp2)) {
                return d03Var.get(c03Var);
            }
            this = (kp2) d03Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        c03Var.getClass();
        b03 b03Var = this.b;
        b03 b03Var2 = b03Var.get(c03Var);
        d03 d03Var = this.a;
        if (b03Var2 != null) {
            return d03Var;
        }
        d03 minusKey = d03Var.minusKey(c03Var);
        return minusKey == d03Var ? this : minusKey == v54.a ? b03Var : new kp2(b03Var, minusKey);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        d03Var.getClass();
        return d03Var == v54.a ? this : (d03) d03Var.fold(this, new jp2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new jp2((byte) 0))) + ']';
    }
}
