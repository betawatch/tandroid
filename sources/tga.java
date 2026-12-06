// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tga {
    public static final sga Companion = new sga();
    public static final t66[] d = {null, null, q0f.a(new nn8())};
    public final xga a;
    public final izb b;
    public final Map c;

    public /* synthetic */ tga(int i, xga xgaVar, izb izbVar, Map map) {
        if (1 != (i & 1)) {
            p4f.a(i, 1, rga.a.d());
            throw null;
        }
        this.a = xgaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = izbVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static tga a(tga tgaVar, xga xgaVar, izb izbVar, Map map, int i) {
        if ((i & 1) != 0) {
            xgaVar = tgaVar.a;
        }
        if ((i & 2) != 0) {
            izbVar = tgaVar.b;
        }
        if ((i & 4) != 0) {
            map = tgaVar.c;
        }
        tgaVar.getClass();
        xgaVar.getClass();
        return new tga(xgaVar, izbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tga)) {
            return false;
        }
        tga tgaVar = (tga) obj;
        return dw5.a(this.a, tgaVar.a) && dw5.a(this.b, tgaVar.b) && dw5.a(this.c, tgaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        izb izbVar = this.b;
        int hashCode2 = (hashCode + (izbVar == null ? 0 : izbVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public tga(xga xgaVar, izb izbVar, Map map) {
        xgaVar.getClass();
        this.a = xgaVar;
        this.b = izbVar;
        this.c = map;
    }
}
