// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d8c {
    public static final d8c b;
    public static final String c;
    public final js5 a;

    static {
        hs5 hs5Var = js5.b;
        b = new d8c(te9.e);
        String str = hic.a;
        c = "0";
    }

    public d8c(te9 te9Var) {
        this.a = js5.q(te9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            js5 js5Var = this.a;
            if (i2 >= js5Var.size()) {
                return false;
            }
            c8c c8cVar = (c8c) js5Var.get(i2);
            boolean[] zArr = c8cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (c8cVar.b.c == i) {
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
        if (obj == null || d8c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((d8c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
