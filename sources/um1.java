// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class um1 extends rga {
    public final y31 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public um1(long j, um1 um1Var, y31 y31Var, int i) {
        super(j, um1Var, i);
        this.g = y31Var;
        this.h = new AtomicReferenceArray(a41.b << 1);
    }

    @Override // rga
    public final int g() {
        return a41.b;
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
    @Override // rga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, i23 i23Var) {
        int i2 = a41.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof pad;
            y31 y31Var = this.g;
            if (z2 || (l instanceof qad)) {
                if (k(i, l, z ? a41.j : a41.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        y31Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == a41.j || l == a41.k) {
                    break;
                }
                if (l != a41.g && l != a41.f) {
                    if (l == a41.i || l == a41.d || l == a41.l) {
                        return;
                    }
                    bf5.j(l, "unexpected state: ");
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
            y31 y31Var = this.g;
            y31Var.getClass();
            y31Var.F((this.d * a41.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, a36 a36Var) {
        this.h.set((i << 1) + 1, a36Var);
    }
}
