// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q3e {
    public final ugf a;
    public final Boolean b;
    public final vnf c;

    public /* synthetic */ q3e(myd mydVar) {
        this.a = (ugf) mydVar.b;
        this.b = (Boolean) mydVar.c;
        this.c = (vnf) mydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q3e)) {
            return false;
        }
        q3e q3eVar = (q3e) obj;
        return p1f.a(this.a, q3eVar.a) && p1f.a(this.b, q3eVar.b) && p1f.a(null, null) && p1f.a(this.c, q3eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
