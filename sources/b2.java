// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class b2 extends v26 implements uy2, pz2 {
    public final hz2 d;

    public b2(hz2 hz2Var, boolean z) {
        super(z);
        y((h26) hz2Var.get(gn7.b));
        this.d = hz2Var.plus(this);
    }

    @Override // v26
    public String D() {
        return super.D();
    }

    @Override // v26
    public final void G(Object obj) {
        if (!(obj instanceof ur2)) {
            Q(obj);
        } else {
            ur2 ur2Var = (ur2) obj;
            P(ur2Var.a, ny.a.getIntVolatile(ur2Var, ur2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(sz2 sz2Var, b2 b2Var, kx4 kx4Var) {
        int ordinal = sz2Var.ordinal();
        j4f j4fVar = j4f.a;
        if (ordinal == 0) {
            try {
                l1g.a(dph.a(((oh0) kx4Var).create(b2Var, this)), j4fVar);
                return;
            } finally {
                resumeWith(new im9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                dph.a(((oh0) kx4Var).create(b2Var, this)).resumeWith(j4fVar);
                return;
            }
            if (ordinal != 3) {
                throw new vr2();
            }
            try {
                hz2 hz2Var = this.d;
                Object c = wfg.c(hz2Var, null);
                try {
                    s2f.a(2, kx4Var);
                    Object invoke = kx4Var.invoke(b2Var, this);
                    if (invoke != qz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    wfg.a(hz2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // pz2
    public final hz2 c() {
        return this.d;
    }

    @Override // uy2
    public final hz2 getContext() {
        return this.d;
    }

    @Override // v26
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // uy2
    public final void resumeWith(Object obj) {
        Throwable a = jm9.a(obj);
        if (a != null) {
            obj = new ur2(a, false);
        }
        Object C = C(obj);
        if (C == ycg.b) {
            return;
        }
        g(C);
    }

    @Override // v26
    public final void x(vr2 vr2Var) {
        veh.a(this.d, vr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
