// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
