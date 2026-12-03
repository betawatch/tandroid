// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tfc {
    public static sfc a(Object obj) {
        tx4 tx4Var = (tx4) obj;
        sfc sfcVar = tx4Var.unknownFields;
        if (sfcVar != sfc.f) {
            return sfcVar;
        }
        sfc sfcVar2 = new sfc(0, new int[8], new Object[8], true);
        tx4Var.unknownFields = sfcVar2;
        return sfcVar2;
    }

    public static boolean b(int i, ag0 ag0Var, Object obj) {
        nm2 nm2Var = (nm2) ag0Var.d;
        int i2 = ag0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            ag0Var.B(0);
            ((sfc) obj).c(i3 << 3, Long.valueOf(nm2Var.n()));
            return true;
        }
        if (i4 == 1) {
            ag0Var.B(1);
            ((sfc) obj).c((i3 << 3) | 1, Long.valueOf(nm2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((sfc) obj).c((i3 << 3) | 2, ag0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw xv5.b();
            }
            ag0Var.B(5);
            ((sfc) obj).c((i3 << 3) | 5, Integer.valueOf(nm2Var.j()));
            return true;
        }
        sfc sfcVar = new sfc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new xv5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (ag0Var.c() != Integer.MAX_VALUE && b(i7, ag0Var, sfcVar)) {
        }
        if (i6 != ag0Var.a) {
            throw new xv5("Protocol message end-group tag did not match expected tag.");
        }
        if (sfcVar.e) {
            sfcVar.e = false;
        }
        ((sfc) obj).c(i5 | 3, sfcVar);
        return true;
    }
}
