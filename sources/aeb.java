// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class aeb {
    public final String a;
    public final pv5 b;
    public final pv5 c;
    public final pv5 d;

    public aeb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = pv5.b(hashMap);
        this.c = pv5.b(hashMap2);
        this.d = pv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aeb)) {
            return false;
        }
        aeb aebVar = (aeb) obj;
        return Objects.equals(this.a, aebVar.a) && this.b.equals(aebVar.b) && this.c.equals(aebVar.c) && this.d.equals(aebVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
