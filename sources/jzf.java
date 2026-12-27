// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jzf {
    public final d3h a;
    public final Boolean b;
    public final o7h c;

    public /* synthetic */ jzf(ymf ymfVar) {
        this.a = (d3h) ymfVar.b;
        this.b = (Boolean) ymfVar.c;
        this.c = (o7h) ymfVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jzf)) {
            return false;
        }
        jzf jzfVar = (jzf) obj;
        return m1h.a(this.a, jzfVar.a) && m1h.a(this.b, jzfVar.b) && m1h.a(null, null) && m1h.a(this.c, jzfVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
