// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class um7 {
    public final en7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final um7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public um7(sm4 sm4Var, en7 en7Var, int i, int i2, int i3, um7 um7Var, l9f l9fVar) {
        this.a = en7Var;
        this.b = i;
        en7 en7Var2 = en7.h;
        int i4 = (en7Var == en7Var2 || um7Var == null) ? i2 : um7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = um7Var;
        boolean z = false;
        int i5 = um7Var != null ? um7Var.f : 0;
        if ((en7Var == en7Var2 && um7Var == null && i4 != 0) || (um7Var != null && i4 != um7Var.c)) {
            z = true;
        }
        i5 = (um7Var == null || en7Var != um7Var.a || z) ? i5 + en7Var.a(l9fVar) + 4 : i5;
        int ordinal = en7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) sm4Var.c).substring(i, i3 + i).getBytes(((mw3) sm4Var.d).a[i2].charset()).length << 3;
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
