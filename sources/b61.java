// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class b61 extends cz7 implements Serializable {
    public final wu4 a;
    public final cz7 b;

    public b61(wu4 wu4Var, cz7 cz7Var) {
        this.a = wu4Var;
        this.b = cz7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        wu4 wu4Var = this.a;
        return this.b.compare(wu4Var.apply(obj), wu4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b61)) {
            return false;
        }
        b61 b61Var = (b61) obj;
        return this.a.equals(b61Var.a) && this.b.equals(b61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
