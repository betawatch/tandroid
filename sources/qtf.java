// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qtf {
    public final ntf a;
    public final Integer b;

    public /* synthetic */ qtf(iga igaVar) {
        this.a = (ntf) igaVar.b;
        this.b = (Integer) igaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qtf)) {
            return false;
        }
        qtf qtfVar = (qtf) obj;
        return ghf.a(this.a, qtfVar.a) && ghf.a(this.b, qtfVar.b) && ghf.a(null, null) && ghf.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
