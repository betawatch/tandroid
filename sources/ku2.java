// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
            cqa.h(jg4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + ce9.a(x11.class).b() + " instead").toString());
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
        gfc gfcVar = gfc.a;
        if (v11Var == v11Var2) {
            Object d = super.d(obj);
            return (!(d instanceof pk1) || (d instanceof ok1)) ? d : gfcVar;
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
                return gfcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    knb.g("unexpected");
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
                ruc rucVar = obj2 instanceof ruc ? (ruc) obj2 : null;
                if (rucVar != null) {
                    rucVar.a(rk1Var, i2 + i);
                }
                f((rk1Var.d * j2) + i2);
            }
        }
    }

    @Override // x11, z9a
    public final Object a(wy2 wy2Var, Object obj) {
        if (G(obj, true) instanceof ok1) {
            throw n();
        }
        return gfc.a;
    }

    @Override // x11, z9a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // x11
    public final boolean u() {
        return this.G == v11.b;
    }
}
