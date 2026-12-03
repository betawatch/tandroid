// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rk1 extends s4a {
    public final x11 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public rk1(long j, rk1 rk1Var, x11 x11Var, int i) {
        super(j, rk1Var, i);
        this.g = x11Var;
        this.h = new AtomicReferenceArray(z11.b << 1);
    }

    @Override // s4a
    public final int g() {
        return z11.b;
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
    @Override // s4a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, jz2 jz2Var) {
        int i2 = z11.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof ruc;
            x11 x11Var = this.g;
            if (z2 || (l instanceof suc)) {
                if (k(i, l, z ? z11.j : z11.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        x11Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == z11.j || l == z11.k) {
                    break;
                }
                if (l != z11.g && l != z11.f) {
                    if (l == z11.i || l == z11.d || l == z11.l) {
                        return;
                    }
                    v95.h(l, "unexpected state: ");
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
            x11 x11Var = this.g;
            x11Var.getClass();
            x11Var.F((this.d * z11.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, iu5 iu5Var) {
        this.h.set((i << 1) + 1, iu5Var);
    }
}
