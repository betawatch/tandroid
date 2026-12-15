// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uia {
    public static final tia Companion = new tia();
    public static final x86[] d = {null, null, k3f.a(new op8())};
    public final yia a;
    public final x1c b;
    public final Map c;

    public /* synthetic */ uia(int i, yia yiaVar, x1c x1cVar, Map map) {
        if (1 != (i & 1)) {
            h7f.a(i, 1, sia.a.d());
            throw null;
        }
        this.a = yiaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = x1cVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static uia a(uia uiaVar, yia yiaVar, x1c x1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            yiaVar = uiaVar.a;
        }
        if ((i & 2) != 0) {
            x1cVar = uiaVar.b;
        }
        if ((i & 4) != 0) {
            map = uiaVar.c;
        }
        uiaVar.getClass();
        yiaVar.getClass();
        return new uia(yiaVar, x1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uia)) {
            return false;
        }
        uia uiaVar = (uia) obj;
        return ey5.a(this.a, uiaVar.a) && ey5.a(this.b, uiaVar.b) && ey5.a(this.c, uiaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        x1c x1cVar = this.b;
        int hashCode2 = (hashCode + (x1cVar == null ? 0 : x1cVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public uia(yia yiaVar, x1c x1cVar, Map map) {
        yiaVar.getClass();
        this.a = yiaVar;
        this.b = x1cVar;
        this.c = map;
    }
}
