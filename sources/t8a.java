// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t8a {
    public static final s8a Companion = new s8a();
    public static final q36[] d = {null, null, g2i.a(new jj8())};
    public final x8a a;
    public final qye b;
    public final Map c;

    public /* synthetic */ t8a(int i, x8a x8aVar, qye qyeVar, Map map) {
        if (1 != (i & 1)) {
            y6i.a(i, 1, r8a.a.d());
            throw null;
        }
        this.a = x8aVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = qyeVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static t8a a(t8a t8aVar, x8a x8aVar, qye qyeVar, Map map, int i) {
        if ((i & 1) != 0) {
            x8aVar = t8aVar.a;
        }
        if ((i & 2) != 0) {
            qyeVar = t8aVar.b;
        }
        if ((i & 4) != 0) {
            map = t8aVar.c;
        }
        t8aVar.getClass();
        x8aVar.getClass();
        return new t8a(x8aVar, qyeVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t8a)) {
            return false;
        }
        t8a t8aVar = (t8a) obj;
        return mt5.a(this.a, t8aVar.a) && mt5.a(this.b, t8aVar.b) && mt5.a(this.c, t8aVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        qye qyeVar = this.b;
        int hashCode2 = (hashCode + (qyeVar == null ? 0 : qyeVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public t8a(x8a x8aVar, qye qyeVar, Map map) {
        x8aVar.getClass();
        this.a = x8aVar;
        this.b = qyeVar;
        this.c = map;
    }
}
