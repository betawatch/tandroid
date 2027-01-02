// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rgf {
    public static qgf a(Object obj) {
        sv4 sv4Var = (sv4) obj;
        qgf qgfVar = sv4Var.unknownFields;
        if (qgfVar != qgf.f) {
            return qgfVar;
        }
        qgf qgfVar2 = new qgf(0, new int[8], new Object[8], true);
        sv4Var.unknownFields = qgfVar2;
        return qgfVar2;
    }

    public static boolean b(int i, ug0 ug0Var, Object obj) {
        hk2 hk2Var = (hk2) ug0Var.d;
        int i2 = ug0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            ug0Var.B(0);
            ((qgf) obj).c(i3 << 3, Long.valueOf(hk2Var.n()));
            return true;
        }
        if (i4 == 1) {
            ug0Var.B(1);
            ((qgf) obj).c((i3 << 3) | 1, Long.valueOf(hk2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((qgf) obj).c((i3 << 3) | 2, ug0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw tt5.b();
            }
            ug0Var.B(5);
            ((qgf) obj).c((i3 << 3) | 5, Integer.valueOf(hk2Var.j()));
            return true;
        }
        qgf qgfVar = new qgf(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new tt5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (ug0Var.c() != Integer.MAX_VALUE && b(i7, ug0Var, qgfVar)) {
        }
        if (i6 != ug0Var.a) {
            throw new tt5("Protocol message end-group tag did not match expected tag.");
        }
        if (qgfVar.e) {
            qgfVar.e = false;
        }
        ((qgf) obj).c(i5 | 3, qgfVar);
        return true;
    }
}
