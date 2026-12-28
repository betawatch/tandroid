// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ou2 extends s21 {
    public final q21 J;

    public ou2(int i, q21 q21Var) {
        super(i);
        this.J = q21Var;
        if (q21Var != q21.a) {
            if (i >= 1) {
                return;
            }
            t6a.o(rh4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + xg9.a(s21.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        q21 q21Var = this.J;
        q21 q21Var2 = q21.c;
        j4f j4fVar = j4f.a;
        if (q21Var == q21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof dl1) || (d instanceof cl1)) ? d : j4fVar;
        }
        Object obj2 = u21.d;
        fl1 fl1Var = (fl1) ny.a.getObjectVolatile(this, s21.H);
        while (true) {
            long andIncrement = s21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = u21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (fl1Var.d != j3) {
                fl1 i3 = i(j3, fl1Var);
                if (i3 != null) {
                    fl1Var = i3;
                } else if (r) {
                    return new cl1(n());
                }
            }
            int D = D(fl1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                fl1Var.b();
                return j4fVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    vce.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        fl1Var.b();
                    }
                    return new cl1(n());
                }
                if (D == 5) {
                    fl1Var.b();
                }
            } else {
                if (r) {
                    fl1Var.i();
                    return new cl1(n());
                }
                tlf tlfVar = obj2 instanceof tlf ? (tlf) obj2 : null;
                if (tlfVar != null) {
                    tlfVar.a(fl1Var, i2 + i);
                }
                f((fl1Var.d * j2) + i2);
            }
        }
    }

    @Override // s21, rca
    public final Object a(uy2 uy2Var, Object obj) {
        if (G(obj, true) instanceof cl1) {
            throw n();
        }
        return j4f.a;
    }

    @Override // s21, rca
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // s21
    public final boolean u() {
        return this.J == q21.b;
    }
}
