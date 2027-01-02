// default package

import j$.util.Objects;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f61 extends qx7 implements Serializable {
    public final xs4 a;
    public final qx7 b;

    public f61(xs4 xs4Var, qx7 qx7Var) {
        this.a = xs4Var;
        this.b = qx7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        xs4 xs4Var = this.a;
        return this.b.compare(xs4Var.apply(obj), xs4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f61)) {
            return false;
        }
        f61 f61Var = (f61) obj;
        return this.a.equals(f61Var.a) && this.b.equals(f61Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
