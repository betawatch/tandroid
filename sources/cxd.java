// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class cxd {
    public static final int a(qs qsVar, Object obj, int i) {
        int i2 = qsVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = wr3.a(i2, i, qsVar.a);
            if (a < 0 || uu5.a(obj, qsVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && qsVar.a[i3] == i) {
                if (uu5.a(obj, qsVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && qsVar.a[i4] == i; i4--) {
                if (uu5.a(obj, qsVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            ag.b();
            return 0;
        }
    }
}
