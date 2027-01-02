// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ds2 extends c21 {
    public final a21 J;

    public ds2(int i, a21 a21Var) {
        super(i);
        this.J = a21Var;
        if (a21Var != a21.a) {
            if (i >= 1) {
                return;
            }
            d7a.n(vd4.q(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + m99.a(c21.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        a21 a21Var = this.J;
        a21 a21Var2 = a21.c;
        egf egfVar = egf.a;
        if (a21Var == a21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof ek1) || (d instanceof dk1)) ? d : egfVar;
        }
        Object obj2 = e21.d;
        gk1 gk1Var = (gk1) iy.a.getObjectVolatile(this, c21.H);
        while (true) {
            long andIncrement = c21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = e21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (gk1Var.d != j3) {
                gk1 i3 = i(j3, gk1Var);
                if (i3 != null) {
                    gk1Var = i3;
                } else if (r) {
                    return new dk1(n());
                }
            }
            int D = D(gk1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                gk1Var.b();
                return egfVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    fce.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        gk1Var.b();
                    }
                    return new dk1(n());
                }
                if (D == 5) {
                    gk1Var.b();
                }
            } else {
                if (r) {
                    gk1Var.i();
                    return new dk1(n());
                }
                oxf oxfVar = obj2 instanceof oxf ? (oxf) obj2 : null;
                if (oxfVar != null) {
                    oxfVar.a(gk1Var, i2 + i);
                }
                f((gk1Var.d * j2) + i2);
            }
        }
    }

    @Override // c21, x3a
    public final Object a(iw2 iw2Var, Object obj) {
        if (G(obj, true) instanceof dk1) {
            throw n();
        }
        return egf.a;
    }

    @Override // c21, x3a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // c21
    public final boolean u() {
        return this.J == a21.b;
    }
}
