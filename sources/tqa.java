// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tqa {
    public static final sqa Companion = new sqa();
    public static final de6[] d = {null, null, aef.a(new hw8())};
    public final xqa a;
    public final hac b;
    public final Map c;

    public /* synthetic */ tqa(int i, xqa xqaVar, hac hacVar, Map map) {
        if (1 != (i & 1)) {
            jif.a(i, 1, rqa.a.d());
            throw null;
        }
        this.a = xqaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = hacVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static tqa a(tqa tqaVar, xqa xqaVar, hac hacVar, Map map, int i) {
        if ((i & 1) != 0) {
            xqaVar = tqaVar.a;
        }
        if ((i & 2) != 0) {
            hacVar = tqaVar.b;
        }
        if ((i & 4) != 0) {
            map = tqaVar.c;
        }
        tqaVar.getClass();
        xqaVar.getClass();
        return new tqa(xqaVar, hacVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tqa)) {
            return false;
        }
        tqa tqaVar = (tqa) obj;
        return j36.a(this.a, tqaVar.a) && j36.a(this.b, tqaVar.b) && j36.a(this.c, tqaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        hac hacVar = this.b;
        int hashCode2 = (hashCode + (hacVar == null ? 0 : hacVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public tqa(xqa xqaVar, hac hacVar, Map map) {
        xqaVar.getClass();
        this.a = xqaVar;
        this.b = hacVar;
        this.c = map;
    }
}
