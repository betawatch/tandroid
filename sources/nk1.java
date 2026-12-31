// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nk1 extends j3a {
    public final h21 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public nk1(long j, nk1 nk1Var, h21 h21Var, int i) {
        super(j, nk1Var, i);
        this.g = h21Var;
        this.h = new AtomicReferenceArray(j21.b << 1);
    }

    @Override // j3a
    public final int g() {
        return j21.b;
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
    @Override // j3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, ux2 ux2Var) {
        int i2 = j21.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof qxf;
            h21 h21Var = this.g;
            if (z2 || (l instanceof rxf)) {
                if (k(i, l, z ? j21.j : j21.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        h21Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == j21.j || l == j21.k) {
                    break;
                }
                if (l != j21.g && l != j21.f) {
                    if (l == j21.i || l == j21.d || l == j21.l) {
                        return;
                    }
                    c85.j(l, "unexpected state: ");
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
            h21 h21Var = this.g;
            h21Var.getClass();
            h21Var.F((this.d * j21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, xt2 xt2Var) {
        this.h.set((i << 1) + 1, xt2Var);
    }
}
