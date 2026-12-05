// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
            rla.j(tg4.o(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + hf9.a(y11.class).b() + " instead").toString());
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
        vgc vgcVar = vgc.a;
        if (w11Var == w11Var2) {
            Object d = super.d(obj);
            return (!(d instanceof pk1) || (d instanceof ok1)) ? d : vgcVar;
        }
        Object obj2 = a21.d;
        rk1 rk1Var = (rk1) rx.a.getObjectVolatile(this, y11.E);
        while (true) {
            long andIncrement = y11.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = a21.b;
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
                return vgcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    xob.c("unexpected");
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
                gwc gwcVar = obj2 instanceof gwc ? (gwc) obj2 : null;
                if (gwcVar != null) {
                    gwcVar.a(rk1Var, i2 + i);
                }
                f((rk1Var.d * j2) + i2);
            }
        }
    }

    @Override // y11, hba
    public final Object a(wy2 wy2Var, Object obj) {
        if (G(obj, true) instanceof ok1) {
            throw n();
        }
        return vgc.a;
    }

    @Override // y11, hba
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // y11
    public final boolean u() {
        return this.G == w11.b;
    }
}
