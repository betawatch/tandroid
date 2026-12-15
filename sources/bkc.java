// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bkc {
    public static akc a(Object obj) {
        az4 az4Var = (az4) obj;
        akc akcVar = az4Var.unknownFields;
        if (akcVar != akc.f) {
            return akcVar;
        }
        akc akcVar2 = new akc(0, new int[8], new Object[8], true);
        az4Var.unknownFields = akcVar2;
        return akcVar2;
    }

    public static boolean b(int i, lg0 lg0Var, Object obj) {
        hn2 hn2Var = (hn2) lg0Var.d;
        int i2 = lg0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            lg0Var.B(0);
            ((akc) obj).c(i3 << 3, Long.valueOf(hn2Var.n()));
            return true;
        }
        if (i4 == 1) {
            lg0Var.B(1);
            ((akc) obj).c((i3 << 3) | 1, Long.valueOf(hn2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((akc) obj).c((i3 << 3) | 2, lg0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw my5.b();
            }
            lg0Var.B(5);
            ((akc) obj).c((i3 << 3) | 5, Integer.valueOf(hn2Var.j()));
            return true;
        }
        akc akcVar = new akc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new my5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (lg0Var.c() != Integer.MAX_VALUE && b(i7, lg0Var, akcVar)) {
        }
        if (i6 != lg0Var.a) {
            throw new my5("Protocol message end-group tag did not match expected tag.");
        }
        if (akcVar.e) {
            akcVar.e = false;
        }
        ((akc) obj).c(i5 | 3, akcVar);
        return true;
    }
}
