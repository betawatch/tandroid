// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lea {
    public static final kea Companion = new kea();
    public static final k56[] d = {null, null, xxe.a(new il8())};
    public final pea a;
    public final qwb b;
    public final Map c;

    public /* synthetic */ lea(int i, pea peaVar, qwb qwbVar, Map map) {
        if (1 != (i & 1)) {
            q1f.a(i, 1, jea.a.d());
            throw null;
        }
        this.a = peaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = qwbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static lea a(lea leaVar, pea peaVar, qwb qwbVar, Map map, int i) {
        if ((i & 1) != 0) {
            peaVar = leaVar.a;
        }
        if ((i & 2) != 0) {
            qwbVar = leaVar.b;
        }
        if ((i & 4) != 0) {
            map = leaVar.c;
        }
        leaVar.getClass();
        peaVar.getClass();
        return new lea(peaVar, qwbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lea)) {
            return false;
        }
        lea leaVar = (lea) obj;
        return vu5.a(this.a, leaVar.a) && vu5.a(this.b, leaVar.b) && vu5.a(this.c, leaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        qwb qwbVar = this.b;
        int hashCode2 = (hashCode + (qwbVar == null ? 0 : qwbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public lea(pea peaVar, qwb qwbVar, Map map) {
        peaVar.getClass();
        this.a = peaVar;
        this.b = qwbVar;
        this.c = map;
    }
}
