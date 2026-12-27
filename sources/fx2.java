// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fx2 extends t31 {
    public final r31 J;

    public fx2(int i, r31 r31Var) {
        super(i);
        this.J = r31Var;
        if (r31Var != r31.a) {
            if (i >= 1) {
                return;
            }
            pfa.p(jl4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + dp9.a(t31.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        r31 r31Var = this.J;
        r31 r31Var2 = r31.c;
        fce fceVar = fce.a;
        if (r31Var == r31Var2) {
            Object d = super.d(obj);
            return (!(d instanceof nm1) || (d instanceof mm1)) ? d : fceVar;
        }
        Object obj2 = v31.d;
        pm1 pm1Var = (pm1) cz.a.getObjectVolatile(this, t31.H);
        while (true) {
            long andIncrement = t31.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = v31.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (pm1Var.d != j3) {
                pm1 i3 = i(j3, pm1Var);
                if (i3 != null) {
                    pm1Var = i3;
                } else if (r) {
                    return new mm1(n());
                }
            }
            int D = D(pm1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                pm1Var.b();
                return fceVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    ujd.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        pm1Var.b();
                    }
                    return new mm1(n());
                }
                if (D == 5) {
                    pm1Var.b();
                }
            } else {
                if (r) {
                    pm1Var.i();
                    return new mm1(n());
                }
                ste steVar = obj2 instanceof ste ? (ste) obj2 : null;
                if (steVar != null) {
                    steVar.a(pm1Var, i2 + i);
                }
                f((pm1Var.d * j2) + i2);
            }
        }
    }

    @Override // t31, tla
    public final Object a(o13 o13Var, Object obj) {
        if (G(obj, true) instanceof mm1) {
            throw n();
        }
        return fce.a;
    }

    @Override // t31, tla
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // t31
    public final boolean u() {
        return this.J == r31.b;
    }
}
