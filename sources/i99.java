// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i99 extends ka {
    public final fa9 c;

    public i99(int i, fa9 fa9Var) {
        super(i, false);
        this.c = fa9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i99.class == obj.getClass()) {
            i99 i99Var = (i99) obj;
            int i = this.a;
            int i2 = i99Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                fa9 fa9Var = this.c;
                return fa9Var != null && fa9Var.equals(i99Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
