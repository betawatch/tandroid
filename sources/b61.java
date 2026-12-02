// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
