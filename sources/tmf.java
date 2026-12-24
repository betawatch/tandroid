// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tmf {
    public final qmf a;
    public final Integer b;

    public /* synthetic */ tmf(zob zobVar) {
        this.a = (qmf) zobVar.b;
        this.b = (Integer) zobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tmf)) {
            return false;
        }
        tmf tmfVar = (tmf) obj;
        return p9f.a(this.a, tmfVar.a) && p9f.a(this.b, tmfVar.b) && p9f.a(null, null) && p9f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
