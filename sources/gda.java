// default package

import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gda {
    public static final fda Companion = new fda();
    public static final v56[] d = {null, null, h2i.a(new dm8())};
    public final kda a;
    public final mye b;
    public final Map c;

    public /* synthetic */ gda(int i, kda kdaVar, mye myeVar, Map map) {
        if (1 != (i & 1)) {
            u6i.a(i, 1, eda.a.d());
            throw null;
        }
        this.a = kdaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = myeVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static gda a(gda gdaVar, kda kdaVar, mye myeVar, Map map, int i) {
        if ((i & 1) != 0) {
            kdaVar = gdaVar.a;
        }
        if ((i & 2) != 0) {
            myeVar = gdaVar.b;
        }
        if ((i & 4) != 0) {
            map = gdaVar.c;
        }
        gdaVar.getClass();
        kdaVar.getClass();
        return new gda(kdaVar, myeVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gda)) {
            return false;
        }
        gda gdaVar = (gda) obj;
        return lv5.a(this.a, gdaVar.a) && lv5.a(this.b, gdaVar.b) && lv5.a(this.c, gdaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        mye myeVar = this.b;
        int hashCode2 = (hashCode + (myeVar == null ? 0 : myeVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public gda(kda kdaVar, mye myeVar, Map map) {
        kdaVar.getClass();
        this.a = kdaVar;
        this.b = myeVar;
        this.c = map;
    }
}
