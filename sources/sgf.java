// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sgf {
    public static rgf a(Object obj) {
        mx4 mx4Var = (mx4) obj;
        rgf rgfVar = mx4Var.unknownFields;
        if (rgfVar != rgf.f) {
            return rgfVar;
        }
        rgf rgfVar2 = new rgf(0, new int[8], new Object[8], true);
        mx4Var.unknownFields = rgfVar2;
        return rgfVar2;
    }

    public static boolean b(int i, vg0 vg0Var, Object obj) {
        dl2 dl2Var = (dl2) vg0Var.d;
        int i2 = vg0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            vg0Var.B(0);
            ((rgf) obj).c(i3 << 3, Long.valueOf(dl2Var.n()));
            return true;
        }
        if (i4 == 1) {
            vg0Var.B(1);
            ((rgf) obj).c((i3 << 3) | 1, Long.valueOf(dl2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((rgf) obj).c((i3 << 3) | 2, vg0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw sv5.b();
            }
            vg0Var.B(5);
            ((rgf) obj).c((i3 << 3) | 5, Integer.valueOf(dl2Var.j()));
            return true;
        }
        rgf rgfVar = new rgf(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new sv5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (vg0Var.c() != Integer.MAX_VALUE && b(i7, vg0Var, rgfVar)) {
        }
        if (i6 != vg0Var.a) {
            throw new sv5("Protocol message end-group tag did not match expected tag.");
        }
        if (rgfVar.e) {
            rgfVar.e = false;
        }
        ((rgf) obj).c(i5 | 3, rgfVar);
        return true;
    }
}
