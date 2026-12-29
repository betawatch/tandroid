// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gl1 extends k9a {
    public final t21 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public gl1(long j, gl1 gl1Var, t21 t21Var, int i) {
        super(j, gl1Var, i);
        this.g = t21Var;
        this.h = new AtomicReferenceArray(v21.b << 1);
    }

    @Override // k9a
    public final int g() {
        return v21.b;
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
    @Override // k9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, jz2 jz2Var) {
        int i2 = v21.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof npf;
            t21 t21Var = this.g;
            if (z2 || (l instanceof opf)) {
                if (k(i, l, z ? v21.j : v21.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        t21Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == v21.j || l == v21.k) {
                    break;
                }
                if (l != v21.g && l != v21.f) {
                    if (l == v21.i || l == v21.d || l == v21.l) {
                        return;
                    }
                    wa5.j(l, "unexpected state: ");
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
            t21 t21Var = this.g;
            t21Var.getClass();
            t21Var.F((this.d * v21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, mv2 mv2Var) {
        this.h.set((i << 1) + 1, mv2Var);
    }
}
