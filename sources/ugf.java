// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ugf {
    public final kgf a;
    public final Integer b;

    public /* synthetic */ ugf(hsa hsaVar) {
        this.a = (kgf) hsaVar.b;
        this.b = (Integer) hsaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ugf)) {
            return false;
        }
        ugf ugfVar = (ugf) obj;
        return ghf.a(this.a, ugfVar.a) && ghf.a(this.b, ugfVar.b) && ghf.a(null, null) && ghf.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
