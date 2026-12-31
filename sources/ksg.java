// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ksg implements Serializable {
    public final Object a;

    public ksg(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ksg) {
            return kgi.a(this.a, ((ksg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zo6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
