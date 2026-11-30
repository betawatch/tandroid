// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rdc {
    public static qdc a(Object obj) {
        bw4 bw4Var = (bw4) obj;
        qdc qdcVar = bw4Var.unknownFields;
        if (qdcVar != qdc.f) {
            return qdcVar;
        }
        qdc qdcVar2 = new qdc(0, new int[8], new Object[8], true);
        bw4Var.unknownFields = qdcVar2;
        return qdcVar2;
    }

    public static boolean b(int i, cf0 cf0Var, Object obj) {
        fl2 fl2Var = (fl2) cf0Var.d;
        int i2 = cf0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            cf0Var.B(0);
            ((qdc) obj).c(i3 << 3, Long.valueOf(fl2Var.n()));
            return true;
        }
        if (i4 == 1) {
            cf0Var.B(1);
            ((qdc) obj).c((i3 << 3) | 1, Long.valueOf(fl2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((qdc) obj).c((i3 << 3) | 2, cf0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw eu5.b();
            }
            cf0Var.B(5);
            ((qdc) obj).c((i3 << 3) | 5, Integer.valueOf(fl2Var.j()));
            return true;
        }
        qdc qdcVar = new qdc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new eu5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (cf0Var.c() != Integer.MAX_VALUE && b(i7, cf0Var, qdcVar)) {
        }
        if (i6 != cf0Var.a) {
            throw new eu5("Protocol message end-group tag did not match expected tag.");
        }
        if (qdcVar.e) {
            qdcVar.e = false;
        }
        ((qdc) obj).c(i5 | 3, qdcVar);
        return true;
    }
}
