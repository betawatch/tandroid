// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hca {
    public static final gca Companion = new gca();
    public static final e46[] d = {null, null, kve.a(new fj8())};
    public final lca a;
    public final qub b;
    public final Map c;

    public /* synthetic */ hca(int i, lca lcaVar, qub qubVar, Map map) {
        if (1 != (i & 1)) {
            fze.a(i, 1, fca.a.d());
            throw null;
        }
        this.a = lcaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = qubVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static hca a(hca hcaVar, lca lcaVar, qub qubVar, Map map, int i) {
        if ((i & 1) != 0) {
            lcaVar = hcaVar.a;
        }
        if ((i & 2) != 0) {
            qubVar = hcaVar.b;
        }
        if ((i & 4) != 0) {
            map = hcaVar.c;
        }
        hcaVar.getClass();
        lcaVar.getClass();
        return new hca(lcaVar, qubVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hca)) {
            return false;
        }
        hca hcaVar = (hca) obj;
        return pt5.a(this.a, hcaVar.a) && pt5.a(this.b, hcaVar.b) && pt5.a(this.c, hcaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        qub qubVar = this.b;
        int hashCode2 = (hashCode + (qubVar == null ? 0 : qubVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public hca(lca lcaVar, qub qubVar, Map map) {
        lcaVar.getClass();
        this.a = lcaVar;
        this.b = qubVar;
        this.c = map;
    }
}
