// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class c2 extends qz5 implements xy2, sz2 {
    public final kz2 d;

    public c2(kz2 kz2Var, boolean z) {
        super(z);
        y((cz5) kz2Var.get(lj5.c));
        this.d = kz2Var.plus(this);
    }

    @Override // qz5
    public String D() {
        return super.D();
    }

    @Override // qz5
    public final void G(Object obj) {
        if (!(obj instanceof pr2)) {
            Q(obj);
        } else {
            pr2 pr2Var = (pr2) obj;
            P(pr2Var.a, rx.a.getIntVolatile(pr2Var, pr2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(vz2 vz2Var, c2 c2Var, bv4 bv4Var) {
        int ordinal = vz2Var.ordinal();
        gfc gfcVar = gfc.a;
        if (ordinal == 0) {
            try {
                rdc.c(qwe.a(((og0) bv4Var).create(c2Var, this)), gfcVar);
                return;
            } finally {
                resumeWith(new rj9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                qwe.a(((og0) bv4Var).create(c2Var, this)).resumeWith(gfcVar);
                return;
            }
            if (ordinal != 3) {
                throw new qr2();
            }
            try {
                kz2 kz2Var = this.d;
                Object c = wod.c(kz2Var, null);
                try {
                    rdc.a(2, bv4Var);
                    Object invoke = bv4Var.invoke(c2Var, this);
                    if (invoke != tz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    wod.a(kz2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // sz2
    public final kz2 c() {
        return this.d;
    }

    @Override // xy2
    public final kz2 getContext() {
        return this.d;
    }

    @Override // qz5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // xy2
    public final void resumeWith(Object obj) {
        Throwable a = sj9.a(obj);
        if (a != null) {
            obj = new pr2(a, false);
        }
        Object C = C(obj);
        if (C == vld.b) {
            return;
        }
        g(C);
    }

    @Override // qz5
    public final void x(qr2 qr2Var) {
        zke.a(this.d, qr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
