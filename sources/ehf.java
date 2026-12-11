// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ehf {
    public final bhf a;
    public final Integer b;

    public /* synthetic */ ehf(qec qecVar) {
        this.a = (bhf) qecVar.b;
        this.b = (Integer) qecVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ehf)) {
            return false;
        }
        ehf ehfVar = (ehf) obj;
        return d4f.a(this.a, ehfVar.a) && d4f.a(this.b, ehfVar.b) && d4f.a(null, null) && d4f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
