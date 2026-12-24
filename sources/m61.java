// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class m61 extends h48 implements Serializable {
    public final kw4 a;
    public final h48 b;

    public m61(kw4 kw4Var, h48 h48Var) {
        this.a = kw4Var;
        this.b = h48Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        kw4 kw4Var = this.a;
        return this.b.compare(kw4Var.apply(obj), kw4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m61)) {
            return false;
        }
        m61 m61Var = (m61) obj;
        return this.a.equals(m61Var.a) && this.b.equals(m61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
