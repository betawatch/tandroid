// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ox2 extends a41 {
    public final y31 J;

    public ox2(int i, y31 y31Var) {
        super(i);
        this.J = y31Var;
        if (y31Var != y31.a) {
            if (i >= 1) {
                return;
            }
            vga.n(rl4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + iq9.a(a41.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        y31 y31Var = this.J;
        y31 y31Var2 = y31.c;
        nuc nucVar = nuc.a;
        if (y31Var == y31Var2) {
            Object d = super.d(obj);
            return (!(d instanceof um1) || (d instanceof tm1)) ? d : nucVar;
        }
        Object obj2 = c41.d;
        wm1 wm1Var = (wm1) ez.a.getObjectVolatile(this, a41.H);
        while (true) {
            long andIncrement = a41.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = c41.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (wm1Var.d != j3) {
                wm1 i3 = i(j3, wm1Var);
                if (i3 != null) {
                    wm1Var = i3;
                } else if (r) {
                    return new tm1(n());
                }
            }
            int D = D(wm1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                wm1Var.b();
                return nucVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    w5c.h("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        wm1Var.b();
                    }
                    return new tm1(n());
                }
                if (D == 5) {
                    wm1Var.b();
                }
            } else {
                if (r) {
                    wm1Var.i();
                    return new tm1(n());
                }
                zbd zbdVar = obj2 instanceof zbd ? (zbd) obj2 : null;
                if (zbdVar != null) {
                    zbdVar.a(wm1Var, i2 + i);
                }
                f((wm1Var.d * j2) + i2);
            }
        }
    }

    @Override // a41, bna
    public final Object a(x13 x13Var, Object obj) {
        if (G(obj, true) instanceof tm1) {
            throw n();
        }
        return nuc.a;
    }

    @Override // a41, bna
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // a41
    public final boolean u() {
        return this.J == y31.b;
    }
}
