// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class st2 extends l11 {
    public final j11 G;

    public st2(int i, j11 j11Var) {
        super(i);
        this.G = j11Var;
        if (j11Var != j11.a) {
            if (i >= 1) {
                return;
            }
            wka.h(nf4.o(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + md9.a(l11.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        j11 j11Var = this.G;
        j11 j11Var2 = j11.c;
        lec lecVar = lec.a;
        if (j11Var == j11Var2) {
            Object d = super.d(obj);
            return (!(d instanceof ck1) || (d instanceof bk1)) ? d : lecVar;
        }
        Object obj2 = n11.d;
        ek1 ek1Var = (ek1) dx.a.getObjectVolatile(this, l11.E);
        while (true) {
            long andIncrement = l11.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = n11.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (ek1Var.d != j3) {
                ek1 i3 = i(j3, ek1Var);
                if (i3 != null) {
                    ek1Var = i3;
                } else if (r) {
                    return new bk1(n());
                }
            }
            int D = D(ek1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                ek1Var.b();
                return lecVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    rmb.g("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        ek1Var.b();
                    }
                    return new bk1(n());
                }
                if (D == 5) {
                    ek1Var.b();
                }
            } else {
                if (r) {
                    ek1Var.i();
                    return new bk1(n());
                }
                wtc wtcVar = obj2 instanceof wtc ? (wtc) obj2 : null;
                if (wtcVar != null) {
                    wtcVar.a(ek1Var, i2 + i);
                }
                f((ek1Var.d * j2) + i2);
            }
        }
    }

    @Override // l11, k9a
    public final Object a(dy2 dy2Var, Object obj) {
        if (G(obj, true) instanceof bk1) {
            throw n();
        }
        return lec.a;
    }

    @Override // l11, k9a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // l11
    public final boolean u() {
        return this.G == j11.b;
    }
}
