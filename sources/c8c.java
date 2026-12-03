// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class c8c {
    public static final c8c b;
    public static final String c;
    public final is5 a;

    static {
        gs5 gs5Var = is5.b;
        b = new c8c(se9.e);
        String str = gic.a;
        c = "0";
    }

    public c8c(se9 se9Var) {
        this.a = is5.q(se9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            is5 is5Var = this.a;
            if (i2 >= is5Var.size()) {
                return false;
            }
            b8c b8cVar = (b8c) is5Var.get(i2);
            boolean[] zArr = b8cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (b8cVar.b.c == i) {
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
        if (obj == null || c8c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((c8c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
