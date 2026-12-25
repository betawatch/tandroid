// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kra {
    public static final jra Companion = new jra();
    public static final jf6[] d = {null, null, hff.a(new uw8())};
    public final ora a;
    public final yac b;
    public final Map c;

    public /* synthetic */ kra(int i, ora oraVar, yac yacVar, Map map) {
        if (1 != (i & 1)) {
            pjf.a(i, 1, ira.a.d());
            throw null;
        }
        this.a = oraVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = yacVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static kra a(kra kraVar, ora oraVar, yac yacVar, Map map, int i) {
        if ((i & 1) != 0) {
            oraVar = kraVar.a;
        }
        if ((i & 2) != 0) {
            yacVar = kraVar.b;
        }
        if ((i & 4) != 0) {
            map = kraVar.c;
        }
        kraVar.getClass();
        oraVar.getClass();
        return new kra(oraVar, yacVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kra)) {
            return false;
        }
        kra kraVar = (kra) obj;
        return n46.a(this.a, kraVar.a) && n46.a(this.b, kraVar.b) && n46.a(this.c, kraVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        yac yacVar = this.b;
        int hashCode2 = (hashCode + (yacVar == null ? 0 : yacVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public kra(ora oraVar, yac yacVar, Map map) {
        oraVar.getClass();
        this.a = oraVar;
        this.b = yacVar;
        this.c = map;
    }
}
