// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ukg implements Serializable {
    public final Object a;

    public ukg(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ukg) {
            return n7i.a(this.a, ((ukg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zt6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
