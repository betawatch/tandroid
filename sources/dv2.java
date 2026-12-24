// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dv2 extends f21 {
    public final d21 G;

    public dv2(int i, d21 d21Var) {
        super(i);
        this.G = d21Var;
        if (d21Var != d21.a) {
            if (i >= 1) {
                return;
            }
            ila.j(ho4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + pj9.a(f21.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        d21 d21Var = this.G;
        d21 d21Var2 = d21.c;
        emc emcVar = emc.a;
        if (d21Var == d21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof xk1) || (d instanceof wk1)) ? d : emcVar;
        }
        Object obj2 = h21.d;
        zk1 zk1Var = (zk1) cy.a.getObjectVolatile(this, f21.E);
        while (true) {
            long andIncrement = f21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = h21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (zk1Var.d != j3) {
                zk1 i3 = i(j3, zk1Var);
                if (i3 != null) {
                    zk1Var = i3;
                } else if (r) {
                    return new wk1(n());
                }
            }
            int D = D(zk1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                zk1Var.b();
                return emcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    cub.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        zk1Var.b();
                    }
                    return new wk1(n());
                }
                if (D == 5) {
                    zk1Var.b();
                }
            } else {
                if (r) {
                    zk1Var.i();
                    return new wk1(n());
                }
                l2d l2dVar = obj2 instanceof l2d ? (l2d) obj2 : null;
                if (l2dVar != null) {
                    l2dVar.a(zk1Var, i2 + i);
                }
                f((zk1Var.d * j2) + i2);
            }
        }
    }

    @Override // f21, lfa
    public final Object a(nz2 nz2Var, Object obj) {
        if (G(obj, true) instanceof wk1) {
            throw n();
        }
        return emc.a;
    }

    @Override // f21, lfa
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // f21
    public final boolean u() {
        return this.G == d21.b;
    }
}
