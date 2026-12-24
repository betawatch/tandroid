// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hjf {
    public final xif a;
    public final Integer b;

    public /* synthetic */ hjf(e6b e6bVar) {
        this.a = (xif) e6bVar.b;
        this.b = (Integer) e6bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hjf)) {
            return false;
        }
        hjf hjfVar = (hjf) obj;
        return tjf.a(this.a, hjfVar.a) && tjf.a(this.b, hjfVar.b) && tjf.a(null, null) && tjf.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
