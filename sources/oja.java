// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oja {
    public static final nja Companion = new nja();
    public static final g96[] d = {null, null, huh.a(new xq8())};
    public final sja a;
    public final qpe b;
    public final Map c;

    public /* synthetic */ oja(int i, sja sjaVar, qpe qpeVar, Map map) {
        if (1 != (i & 1)) {
            lyh.a(i, 1, mja.a.d());
            throw null;
        }
        this.a = sjaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = qpeVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static oja a(oja ojaVar, sja sjaVar, qpe qpeVar, Map map, int i) {
        if ((i & 1) != 0) {
            sjaVar = ojaVar.a;
        }
        if ((i & 2) != 0) {
            qpeVar = ojaVar.b;
        }
        if ((i & 4) != 0) {
            map = ojaVar.c;
        }
        ojaVar.getClass();
        sjaVar.getClass();
        return new oja(sjaVar, qpeVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oja)) {
            return false;
        }
        oja ojaVar = (oja) obj;
        return vy5.a(this.a, ojaVar.a) && vy5.a(this.b, ojaVar.b) && vy5.a(this.c, ojaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        qpe qpeVar = this.b;
        int hashCode2 = (hashCode + (qpeVar == null ? 0 : qpeVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public oja(sja sjaVar, qpe qpeVar, Map map) {
        sjaVar.getClass();
        this.a = sjaVar;
        this.b = qpeVar;
        this.c = map;
    }
}
