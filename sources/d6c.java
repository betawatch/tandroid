// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d6c {
    public static final d6c b;
    public static final String c;
    public final sq5 a;

    static {
        qq5 qq5Var = sq5.b;
        b = new d6c(yc9.e);
        String str = egc.a;
        c = "0";
    }

    public d6c(yc9 yc9Var) {
        this.a = sq5.q(yc9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            sq5 sq5Var = this.a;
            if (i2 >= sq5Var.size()) {
                return false;
            }
            c6c c6cVar = (c6c) sq5Var.get(i2);
            boolean[] zArr = c6cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (c6cVar.b.c == i) {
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
        if (obj == null || d6c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((d6c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
