// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fv2 extends i21 {
    public final g21 G;

    public fv2(int i, g21 g21Var) {
        super(i);
        this.G = g21Var;
        if (g21Var != g21.a) {
            if (i >= 1) {
                return;
            }
            kja.j(jo4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + sh9.a(i21.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        g21 g21Var = this.G;
        g21 g21Var2 = g21.c;
        ojc ojcVar = ojc.a;
        if (g21Var == g21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof al1) || (d instanceof zk1)) ? d : ojcVar;
        }
        Object obj2 = k21.d;
        cl1 cl1Var = (cl1) cy.a.getObjectVolatile(this, i21.E);
        while (true) {
            long andIncrement = i21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = k21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (cl1Var.d != j3) {
                cl1 i3 = i(j3, cl1Var);
                if (i3 != null) {
                    cl1Var = i3;
                } else if (r) {
                    return new zk1(n());
                }
            }
            int D = D(cl1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                cl1Var.b();
                return ojcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    trb.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        cl1Var.b();
                    }
                    return new zk1(n());
                }
                if (D == 5) {
                    cl1Var.b();
                }
            } else {
                if (r) {
                    cl1Var.i();
                    return new zk1(n());
                }
                czc czcVar = obj2 instanceof czc ? (czc) obj2 : null;
                if (czcVar != null) {
                    czcVar.a(cl1Var, i2 + i);
                }
                f((cl1Var.d * j2) + i2);
            }
        }
    }

    @Override // i21, nda
    public final Object a(qz2 qz2Var, Object obj) {
        if (G(obj, true) instanceof zk1) {
            throw n();
        }
        return ojc.a;
    }

    @Override // i21, nda
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // i21
    public final boolean u() {
        return this.G == g21.b;
    }
}
