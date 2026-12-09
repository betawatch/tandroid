// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oha {
    public static final nha Companion = new nha();
    public static final a86[] d = {null, null, n1f.a(new uo8())};
    public final sha a;
    public final c0c b;
    public final Map c;

    public /* synthetic */ oha(int i, sha shaVar, c0c c0cVar, Map map) {
        if (1 != (i & 1)) {
            k5f.a(i, 1, mha.a.d());
            throw null;
        }
        this.a = shaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = c0cVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static oha a(oha ohaVar, sha shaVar, c0c c0cVar, Map map, int i) {
        if ((i & 1) != 0) {
            shaVar = ohaVar.a;
        }
        if ((i & 2) != 0) {
            c0cVar = ohaVar.b;
        }
        if ((i & 4) != 0) {
            map = ohaVar.c;
        }
        ohaVar.getClass();
        shaVar.getClass();
        return new oha(shaVar, c0cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oha)) {
            return false;
        }
        oha ohaVar = (oha) obj;
        return hx5.a(this.a, ohaVar.a) && hx5.a(this.b, ohaVar.b) && hx5.a(this.c, ohaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        c0c c0cVar = this.b;
        int hashCode2 = (hashCode + (c0cVar == null ? 0 : c0cVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public oha(sha shaVar, c0c c0cVar, Map map) {
        shaVar.getClass();
        this.a = shaVar;
        this.b = c0cVar;
        this.c = map;
    }
}
