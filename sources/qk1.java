// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qk1 extends a2a {
    public final z11 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public qk1(long j, qk1 qk1Var, z11 z11Var, int i) {
        super(j, qk1Var, i);
        this.g = z11Var;
        this.h = new AtomicReferenceArray(b21.b << 1);
    }

    @Override // a2a
    public final int g() {
        return b21.b;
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
    @Override // a2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, sy2 sy2Var) {
        int i2 = b21.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof rrc;
            z11 z11Var = this.g;
            if (z2 || (l instanceof src)) {
                if (k(i, l, z ? b21.j : b21.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        z11Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == b21.j || l == b21.k) {
                    break;
                }
                if (l != b21.g && l != b21.f) {
                    if (l == b21.i || l == b21.d || l == b21.l) {
                        return;
                    }
                    no5.h(l, "unexpected state: ");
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
            z11 z11Var = this.g;
            z11Var.getClass();
            z11Var.F((this.d * b21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, ky5 ky5Var) {
        this.h.set((i << 1) + 1, ky5Var);
    }
}
