// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
