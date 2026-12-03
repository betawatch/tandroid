// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lk7 {
    public final vk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final lk7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public lk7(qk4 qk4Var, vk7 vk7Var, int i, int i2, int i3, lk7 lk7Var, yjc yjcVar) {
        this.a = vk7Var;
        this.b = i;
        vk7 vk7Var2 = vk7.h;
        int i4 = (vk7Var == vk7Var2 || lk7Var == null) ? i2 : lk7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = lk7Var;
        boolean z = false;
        int i5 = lk7Var != null ? lk7Var.f : 0;
        if ((vk7Var == vk7Var2 && lk7Var == null && i4 != 0) || (lk7Var != null && i4 != lk7Var.c)) {
            z = true;
        }
        i5 = (lk7Var == null || vk7Var != lk7Var.a || z) ? i5 + vk7Var.a(yjcVar) + 4 : i5;
        int ordinal = vk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) qk4Var.b).substring(i, i3 + i).getBytes(((av3) qk4Var.c).a[i2].charset()).length << 3;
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
