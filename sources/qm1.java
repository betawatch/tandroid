// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qm1 extends jha {
    public final u31 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public qm1(long j, qm1 qm1Var, u31 u31Var, int i) {
        super(j, qm1Var, i);
        this.g = u31Var;
        this.h = new AtomicReferenceArray(w31.b << 1);
    }

    @Override // jha
    public final int g() {
        return w31.b;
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
    @Override // jha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, c23 c23Var) {
        int i2 = w31.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof gve;
            u31 u31Var = this.g;
            if (z2 || (l instanceof hve)) {
                if (k(i, l, z ? w31.j : w31.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        u31Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == w31.j || l == w31.k) {
                    break;
                }
                if (l != w31.g && l != w31.f) {
                    if (l == w31.i || l == w31.d || l == w31.l) {
                        return;
                    }
                    ye5.j(l, "unexpected state: ");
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
            u31 u31Var = this.g;
            u31Var.getClass();
            u31Var.F((this.d * w31.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, dy2 dy2Var) {
        this.h.set((i << 1) + 1, dy2Var);
    }
}
