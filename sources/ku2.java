// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ku2 extends x11 {
    public final v11 G;

    public ku2(int i, v11 v11Var) {
        super(i);
        this.G = v11Var;
        if (v11Var != v11.a) {
            if (i >= 1) {
                return;
            }
            bqa.h(ig4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + be9.a(x11.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        v11 v11Var = this.G;
        v11 v11Var2 = v11.c;
        ffc ffcVar = ffc.a;
        if (v11Var == v11Var2) {
            Object d = super.d(obj);
            return (!(d instanceof pk1) || (d instanceof ok1)) ? d : ffcVar;
        }
        Object obj2 = z11.d;
        rk1 rk1Var = (rk1) qx.a.getObjectVolatile(this, x11.E);
        while (true) {
            long andIncrement = x11.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = z11.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (rk1Var.d != j3) {
                rk1 i3 = i(j3, rk1Var);
                if (i3 != null) {
                    rk1Var = i3;
                } else if (r) {
                    return new ok1(n());
                }
            }
            int D = D(rk1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                rk1Var.b();
                return ffcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    jnb.g("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        rk1Var.b();
                    }
                    return new ok1(n());
                }
                if (D == 5) {
                    rk1Var.b();
                }
            } else {
                if (r) {
                    rk1Var.i();
                    return new ok1(n());
                }
                quc qucVar = obj2 instanceof quc ? (quc) obj2 : null;
                if (qucVar != null) {
                    qucVar.a(rk1Var, i2 + i);
                }
                f((rk1Var.d * j2) + i2);
            }
        }
    }

    @Override // x11, y9a
    public final Object a(wy2 wy2Var, Object obj) {
        if (G(obj, true) instanceof ok1) {
            throw n();
        }
        return ffc.a;
    }

    @Override // x11, y9a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // x11
    public final boolean u() {
        return this.G == v11.b;
    }
}
