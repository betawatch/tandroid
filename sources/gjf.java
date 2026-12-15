// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gjf {
    public final djf a;
    public final Integer b;

    public /* synthetic */ gjf(qgc qgcVar) {
        this.a = (djf) qgcVar.b;
        this.b = (Integer) qgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gjf)) {
            return false;
        }
        gjf gjfVar = (gjf) obj;
        return h6f.a(this.a, gjfVar.a) && h6f.a(this.b, gjfVar.b) && h6f.a(null, null) && h6f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
