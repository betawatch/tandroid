// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g5c {
    public static final g5c b;
    public static final String c;
    public final kq5 a;

    static {
        iq5 iq5Var = kq5.b;
        b = new g5c(bc9.e);
        String str = ifc.a;
        c = "0";
    }

    public g5c(bc9 bc9Var) {
        this.a = kq5.q(bc9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            kq5 kq5Var = this.a;
            if (i2 >= kq5Var.size()) {
                return false;
            }
            f5c f5cVar = (f5c) kq5Var.get(i2);
            boolean[] zArr = f5cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (f5cVar.b.c == i) {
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
        if (obj == null || g5c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((g5c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
