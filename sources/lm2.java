// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lm2 implements uw2, Serializable {
    public final uw2 a;
    public final sw2 b;

    public lm2(sw2 sw2Var, uw2 uw2Var) {
        uw2Var.getClass();
        this.a = uw2Var;
        this.b = sw2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof lm2) {
            lm2 lm2Var = (lm2) obj;
            int i = 2;
            lm2 lm2Var2 = lm2Var;
            int i2 = 2;
            while (true) {
                uw2 uw2Var = lm2Var2.a;
                lm2Var2 = uw2Var instanceof lm2 ? (lm2) uw2Var : null;
                if (lm2Var2 == null) {
                    break;
                }
                i2++;
            }
            lm2 lm2Var3 = this;
            while (true) {
                uw2 uw2Var2 = lm2Var3.a;
                lm2Var3 = uw2Var2 instanceof lm2 ? (lm2) uw2Var2 : null;
                if (lm2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    sw2 sw2Var = this.b;
                    if (!mt5.a(lm2Var.get(sw2Var.getKey()), sw2Var)) {
                        z = false;
                        break;
                    }
                    uw2 uw2Var3 = this.a;
                    if (!(uw2Var3 instanceof lm2)) {
                        uw2Var3.getClass();
                        sw2 sw2Var2 = (sw2) uw2Var3;
                        z = mt5.a(lm2Var.get(sw2Var2.getKey()), sw2Var2);
                        break;
                    }
                    this = (lm2) uw2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // uw2
    public final Object fold(Object obj, bt4 bt4Var) {
        return bt4Var.invoke(this.a.fold(obj, bt4Var), this.b);
    }

    @Override // uw2
    public final sw2 get(tw2 tw2Var) {
        tw2Var.getClass();
        while (true) {
            sw2 sw2Var = this.b.get(tw2Var);
            if (sw2Var != null) {
                return sw2Var;
            }
            uw2 uw2Var = this.a;
            if (!(uw2Var instanceof lm2)) {
                return uw2Var.get(tw2Var);
            }
            this = (lm2) uw2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // uw2
    public final uw2 minusKey(tw2 tw2Var) {
        tw2Var.getClass();
        sw2 sw2Var = this.b;
        sw2 sw2Var2 = sw2Var.get(tw2Var);
        uw2 uw2Var = this.a;
        if (sw2Var2 != null) {
            return uw2Var;
        }
        uw2 minusKey = uw2Var.minusKey(tw2Var);
        return minusKey == uw2Var ? this : minusKey == j24.a ? sw2Var : new lm2(sw2Var, minusKey);
    }

    @Override // uw2
    public final uw2 plus(uw2 uw2Var) {
        uw2Var.getClass();
        return uw2Var == j24.a ? this : (uw2) uw2Var.fold(this, new km2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new km2((byte) 0))) + ']';
    }
}
