// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lac {
    public static final lac b;
    public static final String c;
    public final bu5 a;

    static {
        zt5 zt5Var = bu5.b;
        b = new lac(dh9.e);
        String str = nkc.a;
        c = "0";
    }

    public lac(dh9 dh9Var) {
        this.a = bu5.q(dh9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            bu5 bu5Var = this.a;
            if (i2 >= bu5Var.size()) {
                return false;
            }
            kac kacVar = (kac) bu5Var.get(i2);
            boolean[] zArr = kacVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (kacVar.b.c == i) {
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
        if (obj == null || lac.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((lac) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
