// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dra {
    public static final cra Companion = new cra();
    public static final cf6[] d = {null, null, iyg.a(new pw8())};
    public final hra a;
    public final aud b;
    public final Map c;

    public /* synthetic */ dra(int i, hra hraVar, aud audVar, Map map) {
        if (1 != (i & 1)) {
            q2h.a(i, 1, bra.a.d());
            throw null;
        }
        this.a = hraVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = audVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static dra a(dra draVar, hra hraVar, aud audVar, Map map, int i) {
        if ((i & 1) != 0) {
            hraVar = draVar.a;
        }
        if ((i & 2) != 0) {
            audVar = draVar.b;
        }
        if ((i & 4) != 0) {
            map = draVar.c;
        }
        draVar.getClass();
        hraVar.getClass();
        return new dra(hraVar, audVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dra)) {
            return false;
        }
        dra draVar = (dra) obj;
        return g46.a(this.a, draVar.a) && g46.a(this.b, draVar.b) && g46.a(this.c, draVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        aud audVar = this.b;
        int hashCode2 = (hashCode + (audVar == null ? 0 : audVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public dra(hra hraVar, aud audVar, Map map) {
        hraVar.getClass();
        this.a = hraVar;
        this.b = audVar;
        this.c = map;
    }
}
