// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lu2 extends y11 {
    public final w11 G;

    public lu2(int i, w11 w11Var) {
        super(i);
        this.G = w11Var;
        if (w11Var != w11.a) {
            if (i >= 1) {
                return;
            }
            cqa.h(en4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + ce9.a(y11.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        w11 w11Var = this.G;
        w11 w11Var2 = w11.c;
        gfc gfcVar = gfc.a;
        if (w11Var == w11Var2) {
            Object d = super.d(obj);
            return (!(d instanceof qk1) || (d instanceof pk1)) ? d : gfcVar;
        }
        Object obj2 = a21.d;
        sk1 sk1Var = (sk1) rx.a.getObjectVolatile(this, y11.E);
        while (true) {
            long andIncrement = y11.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = a21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (sk1Var.d != j3) {
                sk1 i3 = i(j3, sk1Var);
                if (i3 != null) {
                    sk1Var = i3;
                } else if (r) {
                    return new pk1(n());
                }
            }
            int D = D(sk1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                sk1Var.b();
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
                        sk1Var.b();
                    }
                    return new pk1(n());
                }
                if (D == 5) {
                    sk1Var.b();
                }
            } else {
                if (r) {
                    sk1Var.i();
                    return new pk1(n());
                }
                ruc rucVar = obj2 instanceof ruc ? (ruc) obj2 : null;
                if (rucVar != null) {
                    rucVar.a(sk1Var, i2 + i);
                }
                f((sk1Var.d * j2) + i2);
            }
        }
    }

    @Override // y11, z9a
    public final Object a(xy2 xy2Var, Object obj) {
        if (G(obj, true) instanceof pk1) {
            throw n();
        }
        return gfc.a;
    }

    @Override // y11, z9a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // y11
    public final boolean u() {
        return this.G == w11.b;
    }
}
