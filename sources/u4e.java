// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u4e {
    public static final u4e b;
    public static final String c;
    public final r06 a;

    static {
        uv4 uv4Var = r06.b;
        b = new u4e(up9.e);
        String str = ufe.a;
        c = "0";
    }

    public u4e(up9 up9Var) {
        this.a = r06.q(up9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            r06 r06Var = this.a;
            if (i2 >= r06Var.size()) {
                return false;
            }
            t4e t4eVar = (t4e) r06Var.get(i2);
            boolean[] zArr = t4eVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (t4eVar.b.c == i) {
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
        if (obj == null || u4e.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((u4e) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
