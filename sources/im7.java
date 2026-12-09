// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class im7 {
    public final sm7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final im7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public im7(hl4 hl4Var, sm7 sm7Var, int i, int i2, int i3, im7 im7Var, omc omcVar) {
        this.a = sm7Var;
        this.b = i;
        sm7 sm7Var2 = sm7.h;
        int i4 = (sm7Var == sm7Var2 || im7Var == null) ? i2 : im7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = im7Var;
        boolean z = false;
        int i5 = im7Var != null ? im7Var.f : 0;
        if ((sm7Var == sm7Var2 && im7Var == null && i4 != 0) || (im7Var != null && i4 != im7Var.c)) {
            z = true;
        }
        i5 = (im7Var == null || sm7Var != im7Var.a || z) ? i5 + sm7Var.a(omcVar) + 4 : i5;
        int ordinal = sm7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) hl4Var.b).substring(i, i3 + i).getBytes(((jv3) hl4Var.c).a[i2].charset()).length << 3;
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
