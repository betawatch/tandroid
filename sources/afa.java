// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class afa {
    public static final zea Companion = new zea();
    public static final d66[] d = {null, null, vye.a(new yl8())};
    public final efa a;
    public final kxb b;
    public final Map c;

    public /* synthetic */ afa(int i, efa efaVar, kxb kxbVar, Map map) {
        if (1 != (i & 1)) {
            o2f.a(i, 1, yea.a.d());
            throw null;
        }
        this.a = efaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = kxbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static afa a(afa afaVar, efa efaVar, kxb kxbVar, Map map, int i) {
        if ((i & 1) != 0) {
            efaVar = afaVar.a;
        }
        if ((i & 2) != 0) {
            kxbVar = afaVar.b;
        }
        if ((i & 4) != 0) {
            map = afaVar.c;
        }
        afaVar.getClass();
        efaVar.getClass();
        return new afa(efaVar, kxbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afa)) {
            return false;
        }
        afa afaVar = (afa) obj;
        return ov5.a(this.a, afaVar.a) && ov5.a(this.b, afaVar.b) && ov5.a(this.c, afaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        kxb kxbVar = this.b;
        int hashCode2 = (hashCode + (kxbVar == null ? 0 : kxbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public afa(efa efaVar, kxb kxbVar, Map map) {
        efaVar.getClass();
        this.a = efaVar;
        this.b = kxbVar;
        this.c = map;
    }
}
