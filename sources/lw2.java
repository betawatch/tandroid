// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lw2 extends a31 {
    public final y21 J;

    public lw2(int i, y21 y21Var) {
        super(i);
        this.J = y21Var;
        if (y21Var != y21.a) {
            if (i >= 1) {
                return;
            }
            ffa.l(nk4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + po9.a(a31.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        y21 y21Var = this.J;
        y21 y21Var2 = y21.c;
        fsc fscVar = fsc.a;
        if (y21Var == y21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof wl1) || (d instanceof vl1)) ? d : fscVar;
        }
        Object obj2 = c31.d;
        yl1 yl1Var = (yl1) ey.a.getObjectVolatile(this, a31.H);
        while (true) {
            long andIncrement = a31.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = c31.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (yl1Var.d != j3) {
                yl1 i3 = i(j3, yl1Var);
                if (i3 != null) {
                    yl1Var = i3;
                } else if (r) {
                    return new vl1(n());
                }
            }
            int D = D(yl1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                yl1Var.b();
                return fscVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    wzb.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        yl1Var.b();
                    }
                    return new vl1(n());
                }
                if (D == 5) {
                    yl1Var.b();
                }
            } else {
                if (r) {
                    yl1Var.i();
                    return new vl1(n());
                }
                n9d n9dVar = obj2 instanceof n9d ? (n9d) obj2 : null;
                if (n9dVar != null) {
                    n9dVar.a(yl1Var, i2 + i);
                }
                f((yl1Var.d * j2) + i2);
            }
        }
    }

    @Override // a31, kla
    public final Object a(v03 v03Var, Object obj) {
        if (G(obj, true) instanceof vl1) {
            throw n();
        }
        return fsc.a;
    }

    @Override // a31, kla
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // a31
    public final boolean u() {
        return this.J == y21.b;
    }
}
