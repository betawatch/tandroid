// default package

import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tia {
    public static final sia Companion = new sia();
    public static final w86[] d = {null, null, i3f.a(new np8())};
    public final xia a;
    public final v1c b;
    public final Map c;

    public /* synthetic */ tia(int i, xia xiaVar, v1c v1cVar, Map map) {
        if (1 != (i & 1)) {
            f7f.a(i, 1, ria.a.d());
            throw null;
        }
        this.a = xiaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = v1cVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static tia a(tia tiaVar, xia xiaVar, v1c v1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            xiaVar = tiaVar.a;
        }
        if ((i & 2) != 0) {
            v1cVar = tiaVar.b;
        }
        if ((i & 4) != 0) {
            map = tiaVar.c;
        }
        tiaVar.getClass();
        xiaVar.getClass();
        return new tia(xiaVar, v1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tia)) {
            return false;
        }
        tia tiaVar = (tia) obj;
        return dy5.a(this.a, tiaVar.a) && dy5.a(this.b, tiaVar.b) && dy5.a(this.c, tiaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        v1c v1cVar = this.b;
        int hashCode2 = (hashCode + (v1cVar == null ? 0 : v1cVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public tia(xia xiaVar, v1c v1cVar, Map map) {
        xiaVar.getClass();
        this.a = xiaVar;
        this.b = v1cVar;
        this.c = map;
    }
}
