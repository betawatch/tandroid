// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class gqd implements Serializable {
    public final Object a;

    public gqd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gqd) {
            return vbf.a(this.a, ((gqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jg4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
