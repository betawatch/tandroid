// default package

import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class csa {
    public static final bsa Companion = new bsa();
    public static final ef6[] d = {null, null, wzg.a(new px8())};
    public final gsa a;
    public final nvd b;
    public final Map c;

    public /* synthetic */ csa(int i, gsa gsaVar, nvd nvdVar, Map map) {
        if (1 != (i & 1)) {
            e4h.a(i, 1, asa.a.d());
            throw null;
        }
        this.a = gsaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = nvdVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static csa a(csa csaVar, gsa gsaVar, nvd nvdVar, Map map, int i) {
        if ((i & 1) != 0) {
            gsaVar = csaVar.a;
        }
        if ((i & 2) != 0) {
            nvdVar = csaVar.b;
        }
        if ((i & 4) != 0) {
            map = csaVar.c;
        }
        csaVar.getClass();
        gsaVar.getClass();
        return new csa(gsaVar, nvdVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof csa)) {
            return false;
        }
        csa csaVar = (csa) obj;
        return i46.a(this.a, csaVar.a) && i46.a(this.b, csaVar.b) && i46.a(this.c, csaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        nvd nvdVar = this.b;
        int hashCode2 = (hashCode + (nvdVar == null ? 0 : nvdVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public csa(gsa gsaVar, nvd nvdVar, Map map) {
        gsaVar.getClass();
        this.a = gsaVar;
        this.b = nvdVar;
        this.c = map;
    }
}
