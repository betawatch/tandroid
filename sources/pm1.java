// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pm1 extends kga {
    public final t31 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public pm1(long j, pm1 pm1Var, t31 t31Var, int i) {
        super(j, pm1Var, i);
        this.g = t31Var;
        this.h = new AtomicReferenceArray(v31.b << 1);
    }

    @Override // kga
    public final int g() {
        return v31.b;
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
    @Override // kga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, b23 b23Var) {
        int i2 = v31.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof ste;
            t31 t31Var = this.g;
            if (z2 || (l instanceof tte)) {
                if (k(i, l, z ? v31.j : v31.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        t31Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == v31.j || l == v31.k) {
                    break;
                }
                if (l != v31.g && l != v31.f) {
                    if (l == v31.i || l == v31.d || l == v31.l) {
                        return;
                    }
                    we5.j(l, "unexpected state: ");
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
            t31 t31Var = this.g;
            t31Var.getClass();
            t31Var.F((this.d * v31.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, cy2 cy2Var) {
        this.h.set((i << 1) + 1, cy2Var);
    }
}
