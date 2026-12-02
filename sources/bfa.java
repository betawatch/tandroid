// default package

import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bfa {
    public static final afa Companion = new afa();
    public static final e66[] d = {null, null, wye.a(new zl8())};
    public final ffa a;
    public final lxb b;
    public final Map c;

    public /* synthetic */ bfa(int i, ffa ffaVar, lxb lxbVar, Map map) {
        if (1 != (i & 1)) {
            p2f.a(i, 1, zea.a.d());
            throw null;
        }
        this.a = ffaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = lxbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static bfa a(bfa bfaVar, ffa ffaVar, lxb lxbVar, Map map, int i) {
        if ((i & 1) != 0) {
            ffaVar = bfaVar.a;
        }
        if ((i & 2) != 0) {
            lxbVar = bfaVar.b;
        }
        if ((i & 4) != 0) {
            map = bfaVar.c;
        }
        bfaVar.getClass();
        ffaVar.getClass();
        return new bfa(ffaVar, lxbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfa)) {
            return false;
        }
        bfa bfaVar = (bfa) obj;
        return pv5.a(this.a, bfaVar.a) && pv5.a(this.b, bfaVar.b) && pv5.a(this.c, bfaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        lxb lxbVar = this.b;
        int hashCode2 = (hashCode + (lxbVar == null ? 0 : lxbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public bfa(ffa ffaVar, lxb lxbVar, Map map) {
        ffaVar.getClass();
        this.a = ffaVar;
        this.b = lxbVar;
        this.c = map;
    }
}
