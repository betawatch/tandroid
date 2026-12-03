// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hfd implements jo {
    public static final hfd c;
    public final boolean a;
    public final String b;

    static {
        qib qibVar = new qib((byte) 12, false);
        qibVar.b = Boolean.FALSE;
        c = new hfd(qibVar);
    }

    public hfd(qib qibVar) {
        this.a = ((Boolean) qibVar.b).booleanValue();
        this.b = (String) qibVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hfd)) {
            return false;
        }
        hfd hfdVar = (hfd) obj;
        return q1f.a(null, null) && this.a == hfdVar.a && q1f.a(this.b, hfdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
