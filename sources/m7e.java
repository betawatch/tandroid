// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m7e implements Serializable {
    public final Object a;

    public m7e(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m7e) {
            return stf.a(this.a, ((m7e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return yz6.m("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
