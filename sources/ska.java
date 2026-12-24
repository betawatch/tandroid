// default package

import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ska {
    public static final rka Companion = new rka();
    public static final l96[] d = {null, null, r6f.a(new gr8())};
    public final wka a;
    public final m4c b;
    public final Map c;

    public /* synthetic */ ska(int i, wka wkaVar, m4c m4cVar, Map map) {
        if (1 != (i & 1)) {
            qaf.a(i, 1, qka.a.d());
            throw null;
        }
        this.a = wkaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = m4cVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static ska a(ska skaVar, wka wkaVar, m4c m4cVar, Map map, int i) {
        if ((i & 1) != 0) {
            wkaVar = skaVar.a;
        }
        if ((i & 2) != 0) {
            m4cVar = skaVar.b;
        }
        if ((i & 4) != 0) {
            map = skaVar.c;
        }
        skaVar.getClass();
        wkaVar.getClass();
        return new ska(wkaVar, m4cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ska)) {
            return false;
        }
        ska skaVar = (ska) obj;
        return ry5.a(this.a, skaVar.a) && ry5.a(this.b, skaVar.b) && ry5.a(this.c, skaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        m4c m4cVar = this.b;
        int hashCode2 = (hashCode + (m4cVar == null ? 0 : m4cVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public ska(wka wkaVar, m4c m4cVar, Map map) {
        wkaVar.getClass();
        this.a = wkaVar;
        this.b = m4cVar;
        this.c = map;
    }
}
