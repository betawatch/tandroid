// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pbf {
    public final mbf a;
    public final Integer b;

    public /* synthetic */ pbf(nmb nmbVar) {
        this.a = (mbf) nmbVar.b;
        this.b = (Integer) nmbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pbf)) {
            return false;
        }
        pbf pbfVar = (pbf) obj;
        return fye.a(this.a, pbfVar.a) && fye.a(this.b, pbfVar.b) && fye.a(null, null) && fye.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
