// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o8f {
    public static n8f a(Object obj) {
        c05 c05Var = (c05) obj;
        n8f n8fVar = c05Var.unknownFields;
        if (n8fVar != n8f.f) {
            return n8fVar;
        }
        n8f n8fVar2 = new n8f(0, new int[8], new Object[8], true);
        c05Var.unknownFields = n8fVar2;
        return n8fVar2;
    }

    public static boolean b(int i, bh0 bh0Var, Object obj) {
        qm2 qm2Var = (qm2) bh0Var.d;
        int i2 = bh0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            bh0Var.B(0);
            ((n8f) obj).c(i3 << 3, Long.valueOf(qm2Var.n()));
            return true;
        }
        if (i4 == 1) {
            bh0Var.B(1);
            ((n8f) obj).c((i3 << 3) | 1, Long.valueOf(qm2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((n8f) obj).c((i3 << 3) | 2, bh0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw ez5.b();
            }
            bh0Var.B(5);
            ((n8f) obj).c((i3 << 3) | 5, Integer.valueOf(qm2Var.j()));
            return true;
        }
        n8f n8fVar = new n8f(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new ez5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (bh0Var.c() != Integer.MAX_VALUE && b(i7, bh0Var, n8fVar)) {
        }
        if (i6 != bh0Var.a) {
            throw new ez5("Protocol message end-group tag did not match expected tag.");
        }
        if (n8fVar.e) {
            n8fVar.e = false;
        }
        ((n8f) obj).c(i5 | 3, n8fVar);
        return true;
    }
}
