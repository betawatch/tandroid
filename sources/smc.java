// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class smc {
    public static rmc a(Object obj) {
        gz4 gz4Var = (gz4) obj;
        rmc rmcVar = gz4Var.unknownFields;
        if (rmcVar != rmc.f) {
            return rmcVar;
        }
        rmc rmcVar2 = new rmc(0, new int[8], new Object[8], true);
        gz4Var.unknownFields = rmcVar2;
        return rmcVar2;
    }

    public static boolean b(int i, lg0 lg0Var, Object obj) {
        fn2 fn2Var = (fn2) lg0Var.d;
        int i2 = lg0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            lg0Var.B(0);
            ((rmc) obj).c(i3 << 3, Long.valueOf(fn2Var.n()));
            return true;
        }
        if (i4 == 1) {
            lg0Var.B(1);
            ((rmc) obj).c((i3 << 3) | 1, Long.valueOf(fn2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((rmc) obj).c((i3 << 3) | 2, lg0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw zy5.b();
            }
            lg0Var.B(5);
            ((rmc) obj).c((i3 << 3) | 5, Integer.valueOf(fn2Var.j()));
            return true;
        }
        rmc rmcVar = new rmc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new zy5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (lg0Var.c() != Integer.MAX_VALUE && b(i7, lg0Var, rmcVar)) {
        }
        if (i6 != lg0Var.a) {
            throw new zy5("Protocol message end-group tag did not match expected tag.");
        }
        if (rmcVar.e) {
            rmcVar.e = false;
        }
        ((rmc) obj).c(i5 | 3, rmcVar);
        return true;
    }
}
