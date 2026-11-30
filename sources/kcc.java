// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kcc {
    public static jcc a(Object obj) {
        gv4 gv4Var = (gv4) obj;
        jcc jccVar = gv4Var.unknownFields;
        if (jccVar != jcc.f) {
            return jccVar;
        }
        jcc jccVar2 = new jcc(0, new int[8], new Object[8], true);
        gv4Var.unknownFields = jccVar2;
        return jccVar2;
    }

    public static boolean b(int i, cf0 cf0Var, Object obj) {
        el2 el2Var = (el2) cf0Var.d;
        int i2 = cf0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            cf0Var.B(0);
            ((jcc) obj).c(i3 << 3, Long.valueOf(el2Var.n()));
            return true;
        }
        if (i4 == 1) {
            cf0Var.B(1);
            ((jcc) obj).c((i3 << 3) | 1, Long.valueOf(el2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((jcc) obj).c((i3 << 3) | 2, cf0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw bt5.b();
            }
            cf0Var.B(5);
            ((jcc) obj).c((i3 << 3) | 5, Integer.valueOf(el2Var.j()));
            return true;
        }
        jcc jccVar = new jcc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new bt5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (cf0Var.c() != Integer.MAX_VALUE && b(i7, cf0Var, jccVar)) {
        }
        if (i6 != cf0Var.a) {
            throw new bt5("Protocol message end-group tag did not match expected tag.");
        }
        if (jccVar.e) {
            jccVar.e = false;
        }
        ((jcc) obj).c(i5 | 3, jccVar);
        return true;
    }
}
