// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class asd implements Serializable {
    public final Object a;

    public asd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof asd) {
            return rdf.a(this.a, ((asd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return xg4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
