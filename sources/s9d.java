// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s9d implements yo {
    public final byte a;

    public s9d(q10 q10Var) {
        this.a = q10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s9d) || !ghf.a(Integer.valueOf(this.a), Integer.valueOf(((s9d) obj).a)) || !ghf.a(1, 1) || !ghf.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return ghf.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
