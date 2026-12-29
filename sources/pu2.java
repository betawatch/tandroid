// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pu2 extends t21 {
    public final r21 J;

    public pu2(int i, r21 r21Var) {
        super(i);
        this.J = r21Var;
        if (r21Var != r21.a) {
            if (i >= 1) {
                return;
            }
            xha.n(sh4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + pi9.a(t21.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        r21 r21Var = this.J;
        r21 r21Var2 = r21.c;
        a8f a8fVar = a8f.a;
        if (r21Var == r21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof el1) || (d instanceof dl1)) ? d : a8fVar;
        }
        Object obj2 = v21.d;
        gl1 gl1Var = (gl1) ny.a.getObjectVolatile(this, t21.H);
        while (true) {
            long andIncrement = t21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = v21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (gl1Var.d != j3) {
                gl1 i3 = i(j3, gl1Var);
                if (i3 != null) {
                    gl1Var = i3;
                } else if (r) {
                    return new dl1(n());
                }
            }
            int D = D(gl1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                gl1Var.b();
                return a8fVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    rfe.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        gl1Var.b();
                    }
                    return new dl1(n());
                }
                if (D == 5) {
                    gl1Var.b();
                }
            } else {
                if (r) {
                    gl1Var.i();
                    return new dl1(n());
                }
                npf npfVar = obj2 instanceof npf ? (npf) obj2 : null;
                if (npfVar != null) {
                    npfVar.a(gl1Var, i2 + i);
                }
                f((gl1Var.d * j2) + i2);
            }
        }
    }

    @Override // t21, lea
    public final Object a(wy2 wy2Var, Object obj) {
        if (G(obj, true) instanceof dl1) {
            throw n();
        }
        return a8f.a;
    }

    @Override // t21, lea
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // t21
    public final boolean u() {
        return this.J == r21.b;
    }
}
