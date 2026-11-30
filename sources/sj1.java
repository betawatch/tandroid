// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sj1 extends z2a {
    public final a11 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public sj1(long j, sj1 sj1Var, a11 a11Var, int i) {
        super(j, sj1Var, i);
        this.g = a11Var;
        this.h = new AtomicReferenceArray(c11.b << 1);
    }

    @Override // z2a
    public final int g() {
        return c11.b;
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
    @Override // z2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, xx2 xx2Var) {
        int i2 = c11.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof rsc;
            a11 a11Var = this.g;
            if (z2 || (l instanceof ssc)) {
                if (k(i, l, z ? c11.j : c11.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        a11Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == c11.j || l == c11.k) {
                    break;
                }
                if (l != c11.g && l != c11.f) {
                    if (l == c11.i || l == c11.d || l == c11.l) {
                        return;
                    }
                    d85.h(l, "unexpected state: ");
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
            a11 a11Var = this.g;
            a11Var.getClass();
            a11Var.F((this.d * c11.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, sy5 sy5Var) {
        this.h.set((i << 1) + 1, sy5Var);
    }
}
