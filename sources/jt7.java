// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jt7 {
    public final tt7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final jt7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public jt7(lq4 lq4Var, tt7 tt7Var, int i, int i2, int i3, jt7 jt7Var, mhe mheVar) {
        this.a = tt7Var;
        this.b = i;
        tt7 tt7Var2 = tt7.h;
        int i4 = (tt7Var == tt7Var2 || jt7Var == null) ? i2 : jt7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = jt7Var;
        boolean z = false;
        int i5 = jt7Var != null ? jt7Var.f : 0;
        if ((tt7Var == tt7Var2 && jt7Var == null && i4 != 0) || (jt7Var != null && i4 != jt7Var.c)) {
            z = true;
        }
        i5 = (jt7Var == null || tt7Var != jt7Var.a || z) ? i5 + tt7Var.a(mheVar) + 4 : i5;
        int ordinal = tt7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) lq4Var.b).substring(i, i3 + i).getBytes(((mz3) lq4Var.c).a[i2].charset()).length << 3;
                if (z) {
                    i5 += 12;
                }
            } else if (ordinal == 6) {
                i5 += 13;
            }
        } else {
            i5 += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = i5;
    }
}
