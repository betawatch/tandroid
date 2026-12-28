// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uo2 implements hz2, Serializable {
    public final hz2 a;
    public final fz2 b;

    public uo2(fz2 fz2Var, hz2 hz2Var) {
        hz2Var.getClass();
        this.a = hz2Var;
        this.b = fz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof uo2) {
            uo2 uo2Var = (uo2) obj;
            int i = 2;
            uo2 uo2Var2 = uo2Var;
            int i2 = 2;
            while (true) {
                hz2 hz2Var = uo2Var2.a;
                uo2Var2 = hz2Var instanceof uo2 ? (uo2) hz2Var : null;
                if (uo2Var2 == null) {
                    break;
                }
                i2++;
            }
            uo2 uo2Var3 = this;
            while (true) {
                hz2 hz2Var2 = uo2Var3.a;
                uo2Var3 = hz2Var2 instanceof uo2 ? (uo2) hz2Var2 : null;
                if (uo2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    fz2 fz2Var = this.b;
                    if (!uy5.a(uo2Var.get(fz2Var.getKey()), fz2Var)) {
                        z = false;
                        break;
                    }
                    hz2 hz2Var3 = this.a;
                    if (!(hz2Var3 instanceof uo2)) {
                        hz2Var3.getClass();
                        fz2 fz2Var2 = (fz2) hz2Var3;
                        z = uy5.a(uo2Var.get(fz2Var2.getKey()), fz2Var2);
                        break;
                    }
                    this = (uo2) hz2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hz2
    public final Object fold(Object obj, kx4 kx4Var) {
        return kx4Var.invoke(this.a.fold(obj, kx4Var), this.b);
    }

    @Override // hz2
    public final fz2 get(gz2 gz2Var) {
        gz2Var.getClass();
        while (true) {
            fz2 fz2Var = this.b.get(gz2Var);
            if (fz2Var != null) {
                return fz2Var;
            }
            hz2 hz2Var = this.a;
            if (!(hz2Var instanceof uo2)) {
                return hz2Var.get(gz2Var);
            }
            this = (uo2) hz2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // hz2
    public final hz2 minusKey(gz2 gz2Var) {
        gz2Var.getClass();
        fz2 fz2Var = this.b;
        fz2 fz2Var2 = fz2Var.get(gz2Var);
        hz2 hz2Var = this.a;
        if (fz2Var2 != null) {
            return hz2Var;
        }
        hz2 minusKey = hz2Var.minusKey(gz2Var);
        return minusKey == hz2Var ? this : minusKey == z54.a ? fz2Var : new uo2(fz2Var, minusKey);
    }

    @Override // hz2
    public final hz2 plus(hz2 hz2Var) {
        hz2Var.getClass();
        return hz2Var == z54.a ? this : (hz2) hz2Var.fold(this, new to2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new to2((byte) 0))) + ']';
    }
}
