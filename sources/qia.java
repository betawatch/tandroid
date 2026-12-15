// default package

import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qia {
    public static final pia Companion = new pia();
    public static final u86[] d = {null, null, y2f.a(new kp8())};
    public final uia a;
    public final o1c b;
    public final Map c;

    public /* synthetic */ qia(int i, uia uiaVar, o1c o1cVar, Map map) {
        if (1 != (i & 1)) {
            v6f.a(i, 1, oia.a.d());
            throw null;
        }
        this.a = uiaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = o1cVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static qia a(qia qiaVar, uia uiaVar, o1c o1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            uiaVar = qiaVar.a;
        }
        if ((i & 2) != 0) {
            o1cVar = qiaVar.b;
        }
        if ((i & 4) != 0) {
            map = qiaVar.c;
        }
        qiaVar.getClass();
        uiaVar.getClass();
        return new qia(uiaVar, o1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qia)) {
            return false;
        }
        qia qiaVar = (qia) obj;
        return by5.a(this.a, qiaVar.a) && by5.a(this.b, qiaVar.b) && by5.a(this.c, qiaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        o1c o1cVar = this.b;
        int hashCode2 = (hashCode + (o1cVar == null ? 0 : o1cVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public qia(uia uiaVar, o1c o1cVar, Map map) {
        uiaVar.getClass();
        this.a = uiaVar;
        this.b = o1cVar;
        this.c = map;
    }
}
