// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iga {
    public static final hga Companion = new hga();
    public static final o66[] d = {null, null, m0f.a(new gn8())};
    public final mga a;
    public final bzb b;
    public final Map c;

    public /* synthetic */ iga(int i, mga mgaVar, bzb bzbVar, Map map) {
        if (1 != (i & 1)) {
            l4f.a(i, 1, gga.a.d());
            throw null;
        }
        this.a = mgaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bzbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static iga a(iga igaVar, mga mgaVar, bzb bzbVar, Map map, int i) {
        if ((i & 1) != 0) {
            mgaVar = igaVar.a;
        }
        if ((i & 2) != 0) {
            bzbVar = igaVar.b;
        }
        if ((i & 4) != 0) {
            map = igaVar.c;
        }
        igaVar.getClass();
        mgaVar.getClass();
        return new iga(mgaVar, bzbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iga)) {
            return false;
        }
        iga igaVar = (iga) obj;
        return yv5.a(this.a, igaVar.a) && yv5.a(this.b, igaVar.b) && yv5.a(this.c, igaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        bzb bzbVar = this.b;
        int hashCode2 = (hashCode + (bzbVar == null ? 0 : bzbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public iga(mga mgaVar, bzb bzbVar, Map map) {
        mgaVar.getClass();
        this.a = mgaVar;
        this.b = bzbVar;
        this.c = map;
    }
}
