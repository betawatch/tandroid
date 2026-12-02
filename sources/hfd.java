// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
