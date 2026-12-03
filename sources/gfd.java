// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gfd implements jo {
    public static final gfd c;
    public final boolean a;
    public final String b;

    static {
        pib pibVar = new pib((byte) 12, false);
        pibVar.b = Boolean.FALSE;
        c = new gfd(pibVar);
    }

    public gfd(pib pibVar) {
        this.a = ((Boolean) pibVar.b).booleanValue();
        this.b = (String) pibVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gfd)) {
            return false;
        }
        gfd gfdVar = (gfd) obj;
        return p1f.a(null, null) && this.a == gfdVar.a && p1f.a(this.b, gfdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
