// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lbe {
    public final pof a;
    public final Boolean b;
    public final qvf c;

    public /* synthetic */ lbe(b0e b0eVar) {
        this.a = (pof) b0eVar.b;
        this.b = (Boolean) b0eVar.c;
        this.c = (qvf) b0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lbe)) {
            return false;
        }
        lbe lbeVar = (lbe) obj;
        return p9f.a(this.a, lbeVar.a) && p9f.a(this.b, lbeVar.b) && p9f.a(null, null) && p9f.a(this.c, lbeVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
