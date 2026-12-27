// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nk9 extends na {
    public final kl9 c;

    public nk9(int i, kl9 kl9Var) {
        super(i, false);
        this.c = kl9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nk9.class == obj.getClass()) {
            nk9 nk9Var = (nk9) obj;
            int i = this.a;
            int i2 = nk9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                kl9 kl9Var = this.c;
                return kl9Var != null && kl9Var.equals(nk9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
