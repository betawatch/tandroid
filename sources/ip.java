// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ip {
    public final int a;
    public final bp b;
    public final yo c;
    public final String d;

    public ip(bp bpVar, yo yoVar, String str) {
        this.b = bpVar;
        this.c = yoVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{bpVar, yoVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip)) {
            return false;
        }
        ip ipVar = (ip) obj;
        return ghf.a(this.b, ipVar.b) && ghf.a(this.c, ipVar.c) && ghf.a(this.d, ipVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
