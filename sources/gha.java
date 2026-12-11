// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gha {
    public static final fha Companion = new fha();
    public static final y76[] d = {null, null, e1f.a(new ko8())};
    public final kha a;
    public final xzb b;
    public final Map c;

    public /* synthetic */ gha(int i, kha khaVar, xzb xzbVar, Map map) {
        if (1 != (i & 1)) {
            b5f.a(i, 1, eha.a.d());
            throw null;
        }
        this.a = khaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = xzbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static gha a(gha ghaVar, kha khaVar, xzb xzbVar, Map map, int i) {
        if ((i & 1) != 0) {
            khaVar = ghaVar.a;
        }
        if ((i & 2) != 0) {
            xzbVar = ghaVar.b;
        }
        if ((i & 4) != 0) {
            map = ghaVar.c;
        }
        ghaVar.getClass();
        khaVar.getClass();
        return new gha(khaVar, xzbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gha)) {
            return false;
        }
        gha ghaVar = (gha) obj;
        return fx5.a(this.a, ghaVar.a) && fx5.a(this.b, ghaVar.b) && fx5.a(this.c, ghaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        xzb xzbVar = this.b;
        int hashCode2 = (hashCode + (xzbVar == null ? 0 : xzbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public gha(kha khaVar, xzb xzbVar, Map map) {
        khaVar.getClass();
        this.a = khaVar;
        this.b = xzbVar;
        this.c = map;
    }
}
