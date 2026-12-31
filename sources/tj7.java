// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tj7 {
    public final dk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final tj7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public tj7(gk4 gk4Var, dk7 dk7Var, int i, int i2, int i3, tj7 tj7Var, ilf ilfVar) {
        this.a = dk7Var;
        this.b = i;
        dk7 dk7Var2 = dk7.h;
        int i4 = (dk7Var == dk7Var2 || tj7Var == null) ? i2 : tj7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = tj7Var;
        boolean z = false;
        int i5 = tj7Var != null ? tj7Var.f : 0;
        if ((dk7Var == dk7Var2 && tj7Var == null && i4 != 0) || (tj7Var != null && i4 != tj7Var.c)) {
            z = true;
        }
        i5 = (tj7Var == null || dk7Var != tj7Var.a || z) ? i5 + dk7Var.a(ilfVar) + 4 : i5;
        int ordinal = dk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) gk4Var.c).substring(i, i3 + i).getBytes(((xu3) gk4Var.d).a[i2].charset()).length << 3;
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
