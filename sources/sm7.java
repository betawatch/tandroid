// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sm7 {
    public final cn7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final sm7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public sm7(tl4 tl4Var, cn7 cn7Var, int i, int i2, int i3, sm7 sm7Var, ync yncVar) {
        this.a = cn7Var;
        this.b = i;
        cn7 cn7Var2 = cn7.h;
        int i4 = (cn7Var == cn7Var2 || sm7Var == null) ? i2 : sm7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = sm7Var;
        boolean z = false;
        int i5 = sm7Var != null ? sm7Var.f : 0;
        if ((cn7Var == cn7Var2 && sm7Var == null && i4 != 0) || (sm7Var != null && i4 != sm7Var.c)) {
            z = true;
        }
        i5 = (sm7Var == null || cn7Var != sm7Var.a || z) ? i5 + cn7Var.a(yncVar) + 4 : i5;
        int ordinal = cn7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) tl4Var.b).substring(i, i3 + i).getBytes(((vv3) tl4Var.c).a[i2].charset()).length << 3;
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
