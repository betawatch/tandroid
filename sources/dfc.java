// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dfc {
    public static final dfc b;
    public static final String c;
    public final lv5 a;

    static {
        jv5 jv5Var = lv5.b;
        b = new dfc(gk9.e);
        String str = spc.a;
        c = "0";
    }

    public dfc(gk9 gk9Var) {
        this.a = lv5.q(gk9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            lv5 lv5Var = this.a;
            if (i2 >= lv5Var.size()) {
                return false;
            }
            cfc cfcVar = (cfc) lv5Var.get(i2);
            boolean[] zArr = cfcVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (cfcVar.b.c == i) {
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dfc.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((dfc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
