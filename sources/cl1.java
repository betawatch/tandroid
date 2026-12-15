// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cl1 extends f8a {
    public final i21 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public cl1(long j, cl1 cl1Var, i21 i21Var, int i) {
        super(j, cl1Var, i);
        this.g = i21Var;
        this.h = new AtomicReferenceArray(k21.b << 1);
    }

    @Override // f8a
    public final int g() {
        return k21.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0042, code lost:
    
        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0045, code lost:
    
        if (r0 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0047, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // f8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, d03 d03Var) {
        int i2 = k21.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof azc;
            i21 i21Var = this.g;
            if (z2 || (l instanceof bzc)) {
                if (k(i, l, z ? k21.j : k21.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        i21Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == k21.j || l == k21.k) {
                    break;
                }
                if (l != k21.g && l != k21.f) {
                    if (l == k21.i || l == k21.d || l == k21.l) {
                        return;
                    }
                    g95.j(l, "unexpected state: ");
                    return;
                }
            }
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.h.get((i << 1) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            i21 i21Var = this.g;
            i21Var.getClass();
            i21Var.F((this.d * k21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, yk9 yk9Var) {
        this.h.set((i << 1) + 1, yk9Var);
    }
}
