// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ayd implements Serializable {
    public final Object a;

    public ayd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ayd) {
            return qjf.a(this.a, ((ayd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ho4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
