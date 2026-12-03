// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tfc {
    public static sfc a(Object obj) {
        sx4 sx4Var = (sx4) obj;
        sfc sfcVar = sx4Var.unknownFields;
        if (sfcVar != sfc.f) {
            return sfcVar;
        }
        sfc sfcVar2 = new sfc(0, new int[8], new Object[8], true);
        sx4Var.unknownFields = sfcVar2;
        return sfcVar2;
    }

    public static boolean b(int i, zf0 zf0Var, Object obj) {
        mm2 mm2Var = (mm2) zf0Var.d;
        int i2 = zf0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            zf0Var.B(0);
            ((sfc) obj).c(i3 << 3, Long.valueOf(mm2Var.n()));
            return true;
        }
        if (i4 == 1) {
            zf0Var.B(1);
            ((sfc) obj).c((i3 << 3) | 1, Long.valueOf(mm2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((sfc) obj).c((i3 << 3) | 2, zf0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw wv5.b();
            }
            zf0Var.B(5);
            ((sfc) obj).c((i3 << 3) | 5, Integer.valueOf(mm2Var.j()));
            return true;
        }
        sfc sfcVar = new sfc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new wv5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zf0Var.c() != Integer.MAX_VALUE && b(i7, zf0Var, sfcVar)) {
        }
        if (i6 != zf0Var.a) {
            throw new wv5("Protocol message end-group tag did not match expected tag.");
        }
        if (sfcVar.e) {
            sfcVar.e = false;
        }
        ((sfc) obj).c(i5 | 3, sfcVar);
        return true;
    }
}
