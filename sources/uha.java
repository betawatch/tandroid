// default package

import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uha {
    public static final tha Companion = new tha();
    public static final c96[] d = {null, null, oqh.a(new fp8())};
    public final yha a;
    public final pme b;
    public final Map c;

    public /* synthetic */ uha(int i, yha yhaVar, pme pmeVar, Map map) {
        if (1 != (i & 1)) {
            xuh.a(i, 1, sha.a.d());
            throw null;
        }
        this.a = yhaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = pmeVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static uha a(uha uhaVar, yha yhaVar, pme pmeVar, Map map, int i) {
        if ((i & 1) != 0) {
            yhaVar = uhaVar.a;
        }
        if ((i & 2) != 0) {
            pmeVar = uhaVar.b;
        }
        if ((i & 4) != 0) {
            map = uhaVar.c;
        }
        uhaVar.getClass();
        yhaVar.getClass();
        return new uha(yhaVar, pmeVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uha)) {
            return false;
        }
        uha uhaVar = (uha) obj;
        return uy5.a(this.a, uhaVar.a) && uy5.a(this.b, uhaVar.b) && uy5.a(this.c, uhaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        pme pmeVar = this.b;
        int hashCode2 = (hashCode + (pmeVar == null ? 0 : pmeVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public uha(yha yhaVar, pme pmeVar, Map map) {
        yhaVar.getClass();
        this.a = yhaVar;
        this.b = pmeVar;
        this.c = map;
    }
}
