// default package

import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bfa {
    public static final afa Companion = new afa();
    public static final f66[] d = {null, null, vye.a(new zl8())};
    public final ffa a;
    public final kxb b;
    public final Map c;

    public /* synthetic */ bfa(int i, ffa ffaVar, kxb kxbVar, Map map) {
        if (1 != (i & 1)) {
            o2f.a(i, 1, zea.a.d());
            throw null;
        }
        this.a = ffaVar;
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

    public static bfa a(bfa bfaVar, ffa ffaVar, kxb kxbVar, Map map, int i) {
        if ((i & 1) != 0) {
            ffaVar = bfaVar.a;
        }
        if ((i & 2) != 0) {
            kxbVar = bfaVar.b;
        }
        if ((i & 4) != 0) {
            map = bfaVar.c;
        }
        bfaVar.getClass();
        ffaVar.getClass();
        return new bfa(ffaVar, kxbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfa)) {
            return false;
        }
        bfa bfaVar = (bfa) obj;
        return qv5.a(this.a, bfaVar.a) && qv5.a(this.b, bfaVar.b) && qv5.a(this.c, bfaVar.c);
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

    public bfa(ffa ffaVar, kxb kxbVar, Map map) {
        ffaVar.getClass();
        this.a = ffaVar;
        this.b = kxbVar;
        this.c = map;
    }
}
