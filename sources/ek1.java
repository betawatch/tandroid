// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ek1 extends c4a {
    public final l11 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public ek1(long j, ek1 ek1Var, l11 l11Var, int i) {
        super(j, ek1Var, i);
        this.g = l11Var;
        this.h = new AtomicReferenceArray(n11.b << 1);
    }

    @Override // c4a
    public final int g() {
        return n11.b;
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
    @Override // c4a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, qy2 qy2Var) {
        int i2 = n11.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof wtc;
            l11 l11Var = this.g;
            if (z2 || (l instanceof xtc)) {
                if (k(i, l, z ? n11.j : n11.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        l11Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == n11.j || l == n11.k) {
                    break;
                }
                if (l != n11.g && l != n11.f) {
                    if (l == n11.i || l == n11.d || l == n11.l) {
                        return;
                    }
                    a95.h(l, "unexpected state: ");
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
            l11 l11Var = this.g;
            l11Var.getClass();
            l11Var.F((this.d * n11.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, yd3 yd3Var) {
        this.h.set((i << 1) + 1, yd3Var);
    }
}
