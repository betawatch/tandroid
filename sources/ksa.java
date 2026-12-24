// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ksa {
    public static final jsa Companion = new jsa();
    public static final mf6[] d = {null, null, ngf.a(new ux8())};
    public final osa a;
    public final jcc b;
    public final Map c;

    public /* synthetic */ ksa(int i, osa osaVar, jcc jccVar, Map map) {
        if (1 != (i & 1)) {
            wkf.a(i, 1, isa.a.d());
            throw null;
        }
        this.a = osaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = jccVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static ksa a(ksa ksaVar, osa osaVar, jcc jccVar, Map map, int i) {
        if ((i & 1) != 0) {
            osaVar = ksaVar.a;
        }
        if ((i & 2) != 0) {
            jccVar = ksaVar.b;
        }
        if ((i & 4) != 0) {
            map = ksaVar.c;
        }
        ksaVar.getClass();
        osaVar.getClass();
        return new ksa(osaVar, jccVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksa)) {
            return false;
        }
        ksa ksaVar = (ksa) obj;
        return q46.a(this.a, ksaVar.a) && q46.a(this.b, ksaVar.b) && q46.a(this.c, ksaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        jcc jccVar = this.b;
        int hashCode2 = (hashCode + (jccVar == null ? 0 : jccVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public ksa(osa osaVar, jcc jccVar, Map map) {
        osaVar.getClass();
        this.a = osaVar;
        this.b = jccVar;
        this.c = map;
    }
}
