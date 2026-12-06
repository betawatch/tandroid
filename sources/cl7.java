// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cl7 {
    public final ml7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final cl7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public cl7(dl4 dl4Var, ml7 ml7Var, int i, int i2, int i3, cl7 cl7Var, ulc ulcVar) {
        this.a = ml7Var;
        this.b = i;
        ml7 ml7Var2 = ml7.h;
        int i4 = (ml7Var == ml7Var2 || cl7Var == null) ? i2 : cl7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = cl7Var;
        boolean z = false;
        int i5 = cl7Var != null ? cl7Var.f : 0;
        if ((ml7Var == ml7Var2 && cl7Var == null && i4 != 0) || (cl7Var != null && i4 != cl7Var.c)) {
            z = true;
        }
        i5 = (cl7Var == null || ml7Var != cl7Var.a || z) ? i5 + ml7Var.a(ulcVar) + 4 : i5;
        int ordinal = ml7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) dl4Var.b).substring(i, i3 + i).getBytes(((fv3) dl4Var.c).a[i2].charset()).length << 3;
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
