// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class k7c {
    public static final k7c b;
    public static final String c;
    public final or5 a;

    static {
        mr5 mr5Var = or5.b;
        b = new k7c(de9.e);
        String str = mhc.a;
        c = "0";
    }

    public k7c(de9 de9Var) {
        this.a = or5.q(de9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            or5 or5Var = this.a;
            if (i2 >= or5Var.size()) {
                return false;
            }
            j7c j7cVar = (j7c) or5Var.get(i2);
            boolean[] zArr = j7cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (j7cVar.b.c == i) {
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
        if (obj == null || k7c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((k7c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
