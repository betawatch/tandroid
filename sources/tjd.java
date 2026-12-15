// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tjd implements xo {
    public static final tjd c;
    public final boolean a;
    public final String b;

    static {
        ugc ugcVar = new ugc((byte) 10, false);
        ugcVar.b = Boolean.FALSE;
        c = new tjd(ugcVar);
    }

    public tjd(ugc ugcVar) {
        this.a = ((Boolean) ugcVar.b).booleanValue();
        this.b = (String) ugcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tjd)) {
            return false;
        }
        tjd tjdVar = (tjd) obj;
        return l6f.a(null, null) && this.a == tjdVar.a && l6f.a(this.b, tjdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
