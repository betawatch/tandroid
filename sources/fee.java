// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fee {
    public static eee a(Object obj) {
        c45 c45Var = (c45) obj;
        eee eeeVar = c45Var.unknownFields;
        if (eeeVar != eee.f) {
            return eeeVar;
        }
        eee eeeVar2 = new eee(0, new int[8], new Object[8], true);
        c45Var.unknownFields = eeeVar2;
        return eeeVar2;
    }

    public static boolean b(int i, uh0 uh0Var, Object obj) {
        ep2 ep2Var = (ep2) uh0Var.d;
        int i2 = uh0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            uh0Var.B(0);
            ((eee) obj).c(i3 << 3, Long.valueOf(ep2Var.n()));
            return true;
        }
        if (i4 == 1) {
            uh0Var.B(1);
            ((eee) obj).c((i3 << 3) | 1, Long.valueOf(ep2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((eee) obj).c((i3 << 3) | 2, uh0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw r46.b();
            }
            uh0Var.B(5);
            ((eee) obj).c((i3 << 3) | 5, Integer.valueOf(ep2Var.j()));
            return true;
        }
        eee eeeVar = new eee(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new r46("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (uh0Var.c() != Integer.MAX_VALUE && b(i7, uh0Var, eeeVar)) {
        }
        if (i6 != uh0Var.a) {
            throw new r46("Protocol message end-group tag did not match expected tag.");
        }
        if (eeeVar.e) {
            eeeVar.e = false;
        }
        ((eee) obj).c(i5 | 3, eeeVar);
        return true;
    }
}
