// default package

import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mea {
    public static final lea Companion = new lea();
    public static final j56[] d = {null, null, yxe.a(new jl8())};
    public final qea a;
    public final swb b;
    public final Map c;

    public /* synthetic */ mea(int i, qea qeaVar, swb swbVar, Map map) {
        if (1 != (i & 1)) {
            r1f.a(i, 1, kea.a.d());
            throw null;
        }
        this.a = qeaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = swbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static mea a(mea meaVar, qea qeaVar, swb swbVar, Map map, int i) {
        if ((i & 1) != 0) {
            qeaVar = meaVar.a;
        }
        if ((i & 2) != 0) {
            swbVar = meaVar.b;
        }
        if ((i & 4) != 0) {
            map = meaVar.c;
        }
        meaVar.getClass();
        qeaVar.getClass();
        return new mea(qeaVar, swbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mea)) {
            return false;
        }
        mea meaVar = (mea) obj;
        return uu5.a(this.a, meaVar.a) && uu5.a(this.b, meaVar.b) && uu5.a(this.c, meaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        swb swbVar = this.b;
        int hashCode2 = (hashCode + (swbVar == null ? 0 : swbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public mea(qea qeaVar, swb swbVar, Map map) {
        qeaVar.getClass();
        this.a = qeaVar;
        this.b = swbVar;
        this.c = map;
    }
}
