// default package

import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oo2 implements jz2, Serializable {
    public final jz2 a;
    public final hz2 b;

    public oo2(hz2 hz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = hz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof oo2) {
            oo2 oo2Var = (oo2) obj;
            int i = 2;
            oo2 oo2Var2 = oo2Var;
            int i2 = 2;
            while (true) {
                jz2 jz2Var = oo2Var2.a;
                oo2Var2 = jz2Var instanceof oo2 ? (oo2) jz2Var : null;
                if (oo2Var2 == null) {
                    break;
                }
                i2++;
            }
            oo2 oo2Var3 = this;
            while (true) {
                jz2 jz2Var2 = oo2Var3.a;
                oo2Var3 = jz2Var2 instanceof oo2 ? (oo2) jz2Var2 : null;
                if (oo2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    hz2 hz2Var = this.b;
                    if (!ov5.a(oo2Var.get(hz2Var.getKey()), hz2Var)) {
                        z = false;
                        break;
                    }
                    jz2 jz2Var3 = this.a;
                    if (!(jz2Var3 instanceof oo2)) {
                        jz2Var3.getClass();
                        hz2 hz2Var2 = (hz2) jz2Var3;
                        z = ov5.a(oo2Var.get(hz2Var2.getKey()), hz2Var2);
                        break;
                    }
                    this = (oo2) jz2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // jz2
    public final Object fold(Object obj, zu4 zu4Var) {
        return zu4Var.invoke(this.a.fold(obj, zu4Var), this.b);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        iz2Var.getClass();
        while (true) {
            hz2 hz2Var = this.b.get(iz2Var);
            if (hz2Var != null) {
                return hz2Var;
            }
            jz2 jz2Var = this.a;
            if (!(jz2Var instanceof oo2)) {
                return jz2Var.get(iz2Var);
            }
            this = (oo2) jz2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        iz2Var.getClass();
        hz2 hz2Var = this.b;
        hz2 hz2Var2 = hz2Var.get(iz2Var);
        jz2 jz2Var = this.a;
        if (hz2Var2 != null) {
            return jz2Var;
        }
        jz2 minusKey = jz2Var.minusKey(iz2Var);
        return minusKey == jz2Var ? this : minusKey == x44.a ? hz2Var : new oo2(hz2Var, minusKey);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        jz2Var.getClass();
        return jz2Var == x44.a ? this : (jz2) jz2Var.fold(this, new no2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new no2((byte) 0))) + ']';
    }
}
