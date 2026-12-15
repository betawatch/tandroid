// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ijf {
    public final fjf a;
    public final Integer b;

    public /* synthetic */ ijf(sgc sgcVar) {
        this.a = (fjf) sgcVar.b;
        this.b = (Integer) sgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ijf)) {
            return false;
        }
        ijf ijfVar = (ijf) obj;
        return j6f.a(this.a, ijfVar.a) && j6f.a(this.b, ijfVar.b) && j6f.a(null, null) && j6f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
