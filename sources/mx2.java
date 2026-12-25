// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mx2 extends y31 {
    public final w31 J;

    public mx2(int i, w31 w31Var) {
        super(i);
        this.J = w31Var;
        if (w31Var != w31.a) {
            if (i >= 1) {
                return;
            }
            wfa.n(pl4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + ip9.a(y31.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        w31 w31Var = this.J;
        w31 w31Var2 = w31.c;
        etc etcVar = etc.a;
        if (w31Var == w31Var2) {
            Object d = super.d(obj);
            return (!(d instanceof sm1) || (d instanceof rm1)) ? d : etcVar;
        }
        Object obj2 = a41.d;
        um1 um1Var = (um1) ez.a.getObjectVolatile(this, y31.H);
        while (true) {
            long andIncrement = y31.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = a41.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (um1Var.d != j3) {
                um1 i3 = i(j3, um1Var);
                if (i3 != null) {
                    um1Var = i3;
                } else if (r) {
                    return new rm1(n());
                }
            }
            int D = D(um1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                um1Var.b();
                return etcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    qac.g("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        um1Var.b();
                    }
                    return new rm1(n());
                }
                if (D == 5) {
                    um1Var.b();
                }
            } else {
                if (r) {
                    um1Var.i();
                    return new rm1(n());
                }
                pad padVar = obj2 instanceof pad ? (pad) obj2 : null;
                if (padVar != null) {
                    padVar.a(um1Var, i2 + i);
                }
                f((um1Var.d * j2) + i2);
            }
        }
    }

    @Override // y31, bma
    public final Object a(v13 v13Var, Object obj) {
        if (G(obj, true) instanceof rm1) {
            throw n();
        }
        return etc.a;
    }

    @Override // y31, bma
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // y31
    public final boolean u() {
        return this.J == w31.b;
    }
}
