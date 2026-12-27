// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gx2 extends u31 {
    public final s31 J;

    public gx2(int i, s31 s31Var) {
        super(i);
        this.J = s31Var;
        if (s31Var != s31.a) {
            if (i >= 1) {
                return;
            }
            oga.p(kl4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + cq9.a(u31.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        s31 s31Var = this.J;
        s31 s31Var2 = s31.c;
        rde rdeVar = rde.a;
        if (s31Var == s31Var2) {
            Object d = super.d(obj);
            return (!(d instanceof om1) || (d instanceof nm1)) ? d : rdeVar;
        }
        Object obj2 = w31.d;
        qm1 qm1Var = (qm1) cz.a.getObjectVolatile(this, u31.H);
        while (true) {
            long andIncrement = u31.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = w31.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (qm1Var.d != j3) {
                qm1 i3 = i(j3, qm1Var);
                if (i3 != null) {
                    qm1Var = i3;
                } else if (r) {
                    return new nm1(n());
                }
            }
            int D = D(qm1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                qm1Var.b();
                return rdeVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    dld.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        qm1Var.b();
                    }
                    return new nm1(n());
                }
                if (D == 5) {
                    qm1Var.b();
                }
            } else {
                if (r) {
                    qm1Var.i();
                    return new nm1(n());
                }
                gve gveVar = obj2 instanceof gve ? (gve) obj2 : null;
                if (gveVar != null) {
                    gveVar.a(qm1Var, i2 + i);
                }
                f((qm1Var.d * j2) + i2);
            }
        }
    }

    @Override // u31, tma
    public final Object a(p13 p13Var, Object obj) {
        if (G(obj, true) instanceof nm1) {
            throw n();
        }
        return rde.a;
    }

    @Override // u31, tma
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // u31
    public final boolean u() {
        return this.J == s31.b;
    }
}
