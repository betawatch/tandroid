// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class phc {
    public static ohc a(Object obj) {
        hy4 hy4Var = (hy4) obj;
        ohc ohcVar = hy4Var.unknownFields;
        if (ohcVar != ohc.f) {
            return ohcVar;
        }
        ohc ohcVar2 = new ohc(0, new int[8], new Object[8], true);
        hy4Var.unknownFields = ohcVar2;
        return ohcVar2;
    }

    public static boolean b(int i, fg0 fg0Var, Object obj) {
        qm2 qm2Var = (qm2) fg0Var.d;
        int i2 = fg0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            fg0Var.B(0);
            ((ohc) obj).c(i3 << 3, Long.valueOf(qm2Var.n()));
            return true;
        }
        if (i4 == 1) {
            fg0Var.B(1);
            ((ohc) obj).c((i3 << 3) | 1, Long.valueOf(qm2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((ohc) obj).c((i3 << 3) | 2, fg0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw kw5.b();
            }
            fg0Var.B(5);
            ((ohc) obj).c((i3 << 3) | 5, Integer.valueOf(qm2Var.j()));
            return true;
        }
        ohc ohcVar = new ohc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new kw5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (fg0Var.c() != Integer.MAX_VALUE && b(i7, fg0Var, ohcVar)) {
        }
        if (i6 != fg0Var.a) {
            throw new kw5("Protocol message end-group tag did not match expected tag.");
        }
        if (ohcVar.e) {
            ohcVar.e = false;
        }
        ((ohc) obj).c(i5 | 3, ohcVar);
        return true;
    }
}
