// default package

import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hda {
    public static final gda Companion = new gda();
    public static final m46[] d = {null, null, swe.a(new dk8())};
    public final lda a;
    public final lvb b;
    public final Map c;

    public /* synthetic */ hda(int i, lda ldaVar, lvb lvbVar, Map map) {
        if (1 != (i & 1)) {
            n0f.a(i, 1, fda.a.d());
            throw null;
        }
        this.a = ldaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = lvbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static hda a(hda hdaVar, lda ldaVar, lvb lvbVar, Map map, int i) {
        if ((i & 1) != 0) {
            ldaVar = hdaVar.a;
        }
        if ((i & 2) != 0) {
            lvbVar = hdaVar.b;
        }
        if ((i & 4) != 0) {
            map = hdaVar.c;
        }
        hdaVar.getClass();
        ldaVar.getClass();
        return new hda(ldaVar, lvbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hda)) {
            return false;
        }
        hda hdaVar = (hda) obj;
        return xt5.a(this.a, hdaVar.a) && xt5.a(this.b, hdaVar.b) && xt5.a(this.c, hdaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        lvb lvbVar = this.b;
        int hashCode2 = (hashCode + (lvbVar == null ? 0 : lvbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public hda(lda ldaVar, lvb lvbVar, Map map) {
        ldaVar.getClass();
        this.a = ldaVar;
        this.b = lvbVar;
        this.c = map;
    }
}
