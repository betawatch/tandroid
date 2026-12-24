// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bvc {
    public static avc a(Object obj) {
        h45 h45Var = (h45) obj;
        avc avcVar = h45Var.unknownFields;
        if (avcVar != avc.f) {
            return avcVar;
        }
        avc avcVar2 = new avc(0, new int[8], new Object[8], true);
        h45Var.unknownFields = avcVar2;
        return avcVar2;
    }

    public static boolean b(int i, xh0 xh0Var, Object obj) {
        mp2 mp2Var = (mp2) xh0Var.d;
        int i2 = xh0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            xh0Var.B(0);
            ((avc) obj).c(i3 << 3, Long.valueOf(mp2Var.n()));
            return true;
        }
        if (i4 == 1) {
            xh0Var.B(1);
            ((avc) obj).c((i3 << 3) | 1, Long.valueOf(mp2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((avc) obj).c((i3 << 3) | 2, xh0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw z46.b();
            }
            xh0Var.B(5);
            ((avc) obj).c((i3 << 3) | 5, Integer.valueOf(mp2Var.j()));
            return true;
        }
        avc avcVar = new avc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new z46("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (xh0Var.c() != Integer.MAX_VALUE && b(i7, xh0Var, avcVar)) {
        }
        if (i6 != xh0Var.a) {
            throw new z46("Protocol message end-group tag did not match expected tag.");
        }
        if (avcVar.e) {
            avcVar.e = false;
        }
        ((avc) obj).c(i5 | 3, avcVar);
        return true;
    }
}
