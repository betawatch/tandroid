// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kjf {
    public final hjf a;
    public final Integer b;

    public /* synthetic */ kjf(ugc ugcVar) {
        this.a = (hjf) ugcVar.b;
        this.b = (Integer) ugcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kjf)) {
            return false;
        }
        kjf kjfVar = (kjf) obj;
        return l6f.a(this.a, kjfVar.a) && l6f.a(this.b, kjfVar.b) && l6f.a(null, null) && l6f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
