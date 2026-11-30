// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bod implements Serializable {
    public final Object a;

    public bod(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bod) {
            return r9f.a(this.a, ((bod) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return uv6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
