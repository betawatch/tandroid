// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tp {
    public final int a;
    public final mp b;
    public final jp c;
    public final String d;

    public tp(mp mpVar, jp jpVar, String str) {
        this.b = mpVar;
        this.c = jpVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{mpVar, jpVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tp)) {
            return false;
        }
        tp tpVar = (tp) obj;
        return kxh.a(this.b, tpVar.b) && kxh.a(this.c, tpVar.c) && kxh.a(this.d, tpVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
