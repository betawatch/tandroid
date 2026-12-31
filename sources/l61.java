// default package

import j$.util.Objects;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l61 extends g08 implements Serializable {
    public final ru4 a;
    public final g08 b;

    public l61(ru4 ru4Var, g08 g08Var) {
        this.a = ru4Var;
        this.b = g08Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ru4 ru4Var = this.a;
        return this.b.compare(ru4Var.apply(obj), ru4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l61)) {
            return false;
        }
        l61 l61Var = (l61) obj;
        return this.a.equals(l61Var.a) && this.b.equals(l61Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
