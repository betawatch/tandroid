// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bhd implements po {
    public static final bhd c;
    public final boolean a;
    public final String b;

    static {
        bec becVar = new bec((byte) 10, false);
        becVar.b = Boolean.FALSE;
        c = new bhd(becVar);
    }

    public bhd(bec becVar) {
        this.a = ((Boolean) becVar.b).booleanValue();
        this.b = (String) becVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bhd)) {
            return false;
        }
        bhd bhdVar = (bhd) obj;
        return o3f.a(null, null) && this.a == bhdVar.a && o3f.a(this.b, bhdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
