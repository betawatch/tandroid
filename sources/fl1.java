// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fl1 extends p7a {
    public final s21 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public fl1(long j, fl1 fl1Var, s21 s21Var, int i) {
        super(j, fl1Var, i);
        this.g = s21Var;
        this.h = new AtomicReferenceArray(u21.b << 1);
    }

    @Override // p7a
    public final int g() {
        return u21.b;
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
    @Override // p7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, hz2 hz2Var) {
        int i2 = u21.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof tlf;
            s21 s21Var = this.g;
            if (z2 || (l instanceof ulf)) {
                if (k(i, l, z ? u21.j : u21.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        s21Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == u21.j || l == u21.k) {
                    break;
                }
                if (l != u21.g && l != u21.f) {
                    if (l == u21.i || l == u21.d || l == u21.l) {
                        return;
                    }
                    ua5.j(l, "unexpected state: ");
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
            s21 s21Var = this.g;
            s21Var.getClass();
            s21Var.F((this.d * u21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, lv2 lv2Var) {
        this.h.set((i << 1) + 1, lv2Var);
    }
}
