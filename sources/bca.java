// default package

import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bca {
    public static final aca Companion = new aca();
    public static final j36[] d = {null, null, rue.a(new vi8())};
    public final fca a;
    public final eub b;
    public final Map c;

    public /* synthetic */ bca(int i, fca fcaVar, eub eubVar, Map map) {
        if (1 != (i & 1)) {
            tye.a(i, 1, zba.a.d());
            throw null;
        }
        this.a = fcaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = eubVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static bca a(bca bcaVar, fca fcaVar, eub eubVar, Map map, int i) {
        if ((i & 1) != 0) {
            fcaVar = bcaVar.a;
        }
        if ((i & 2) != 0) {
            eubVar = bcaVar.b;
        }
        if ((i & 4) != 0) {
            map = bcaVar.c;
        }
        bcaVar.getClass();
        fcaVar.getClass();
        return new bca(fcaVar, eubVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bca)) {
            return false;
        }
        bca bcaVar = (bca) obj;
        return us5.a(this.a, bcaVar.a) && us5.a(this.b, bcaVar.b) && us5.a(this.c, bcaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        eub eubVar = this.b;
        int hashCode2 = (hashCode + (eubVar == null ? 0 : eubVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public bca(fca fcaVar, eub eubVar, Map map) {
        fcaVar.getClass();
        this.a = fcaVar;
        this.b = eubVar;
        this.c = map;
    }
}
