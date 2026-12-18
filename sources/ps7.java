// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ps7 {
    public final zs7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ps7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public ps7(pp4 pp4Var, zs7 zs7Var, int i, int i2, int i3, ps7 ps7Var, jxc jxcVar) {
        this.a = zs7Var;
        this.b = i;
        zs7 zs7Var2 = zs7.h;
        int i4 = (zs7Var == zs7Var2 || ps7Var == null) ? i2 : ps7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = ps7Var;
        boolean z = false;
        int i5 = ps7Var != null ? ps7Var.f : 0;
        if ((zs7Var == zs7Var2 && ps7Var == null && i4 != 0) || (ps7Var != null && i4 != ps7Var.c)) {
            z = true;
        }
        i5 = (ps7Var == null || zs7Var != ps7Var.a || z) ? i5 + zs7Var.a(jxcVar) + 4 : i5;
        int ordinal = zs7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) pp4Var.b).substring(i, i3 + i).getBytes(((ly3) pp4Var.c).a[i2].charset()).length << 3;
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
