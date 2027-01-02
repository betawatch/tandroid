// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dsg implements Serializable {
    public final Object a;

    public dsg(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dsg) {
            return dji.a(this.a, ((dsg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return tm6.p("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
