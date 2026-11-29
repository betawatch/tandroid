// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ji7 {
    public final ti7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ji7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public ji7(bj4 bj4Var, ti7 ti7Var, int i, int i2, int i3, ji7 ji7Var, zgc zgcVar) {
        this.a = ti7Var;
        this.b = i;
        ti7 ti7Var2 = ti7.h;
        int i4 = (ti7Var == ti7Var2 || ji7Var == null) ? i2 : ji7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = ji7Var;
        boolean z = false;
        int i5 = ji7Var != null ? ji7Var.f : 0;
        if ((ti7Var == ti7Var2 && ji7Var == null && i4 != 0) || (ji7Var != null && i4 != ji7Var.c)) {
            z = true;
        }
        i5 = (ji7Var == null || ti7Var != ji7Var.a || z) ? i5 + ti7Var.a(zgcVar) + 4 : i5;
        int ordinal = ti7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) bj4Var.b).substring(i, i3 + i).getBytes(((gu3) bj4Var.c).a[i2].charset()).length << 3;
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
