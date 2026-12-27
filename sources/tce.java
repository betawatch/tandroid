// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tce {
    public static sce a(Object obj) {
        b45 b45Var = (b45) obj;
        sce sceVar = b45Var.unknownFields;
        if (sceVar != sce.f) {
            return sceVar;
        }
        sce sceVar2 = new sce(0, new int[8], new Object[8], true);
        b45Var.unknownFields = sceVar2;
        return sceVar2;
    }

    public static boolean b(int i, uh0 uh0Var, Object obj) {
        dp2 dp2Var = (dp2) uh0Var.d;
        int i2 = uh0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            uh0Var.B(0);
            ((sce) obj).c(i3 << 3, Long.valueOf(dp2Var.n()));
            return true;
        }
        if (i4 == 1) {
            uh0Var.B(1);
            ((sce) obj).c((i3 << 3) | 1, Long.valueOf(dp2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((sce) obj).c((i3 << 3) | 2, uh0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw p46.b();
            }
            uh0Var.B(5);
            ((sce) obj).c((i3 << 3) | 5, Integer.valueOf(dp2Var.j()));
            return true;
        }
        sce sceVar = new sce(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new p46("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (uh0Var.c() != Integer.MAX_VALUE && b(i7, uh0Var, sceVar)) {
        }
        if (i6 != uh0Var.a) {
            throw new p46("Protocol message end-group tag did not match expected tag.");
        }
        if (sceVar.e) {
            sceVar.e = false;
        }
        ((sce) obj).c(i5 | 3, sceVar);
        return true;
    }
}
