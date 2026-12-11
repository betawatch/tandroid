// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tu2 extends i21 {
    public final g21 G;

    public tu2(int i, g21 g21Var) {
        super(i);
        this.G = g21Var;
        if (g21Var != g21.a) {
            if (i >= 1) {
                return;
            }
            sma.i(ah4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + mg9.a(i21.class).b() + " instead").toString());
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
        mhc mhcVar = mhc.a;
        if (g21Var == g21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof xk1) || (d instanceof wk1)) ? d : mhcVar;
        }
        Object obj2 = k21.d;
        zk1 zk1Var = (zk1) ay.a.getObjectVolatile(this, i21.E);
        while (true) {
            long andIncrement = i21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = k21.b;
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
                return mhcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    xpb.d("unexpected");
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
                ywc ywcVar = obj2 instanceof ywc ? (ywc) obj2 : null;
                if (ywcVar != null) {
                    ywcVar.a(zk1Var, i2 + i);
                }
                f((zk1Var.d * j2) + i2);
            }
        }
    }

    @Override // i21, fca
    public final Object a(dz2 dz2Var, Object obj) {
        if (G(obj, true) instanceof wk1) {
            throw n();
        }
        return mhc.a;
    }

    @Override // i21, fca
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // i21
    public final boolean u() {
        return this.G == g21.b;
    }
}
