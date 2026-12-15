// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class c2 extends i26 implements qz2, l03 {
    public final d03 d;

    public c2(d03 d03Var, boolean z) {
        super(z);
        y((u16) d03Var.get(cm5.c));
        this.d = d03Var.plus(this);
    }

    @Override // i26
    public String D() {
        return super.D();
    }

    @Override // i26
    public final void G(Object obj) {
        if (!(obj instanceof js2)) {
            Q(obj);
        } else {
            js2 js2Var = (js2) obj;
            P(js2Var.a, cy.a.getIntVolatile(js2Var, js2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(o03 o03Var, c2 c2Var, jw4 jw4Var) {
        int ordinal = o03Var.ordinal();
        qjc qjcVar = qjc.a;
        if (ordinal == 0) {
            try {
                zhc.c(h1f.a(((yg0) jw4Var).create(c2Var, this)), qjcVar);
                return;
            } finally {
                resumeWith(new dn9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                h1f.a(((yg0) jw4Var).create(c2Var, this)).resumeWith(qjcVar);
                return;
            }
            if (ordinal != 3) {
                throw new ks2();
            }
            try {
                d03 d03Var = this.d;
                Object c = itd.c(d03Var, null);
                try {
                    zhc.a(2, jw4Var);
                    Object invoke = jw4Var.invoke(c2Var, this);
                    if (invoke != m03.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    itd.a(d03Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // l03
    public final d03 c() {
        return this.d;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.d;
    }

    @Override // i26
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = fn9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        Object C = C(obj);
        if (C == iqd.b) {
            return;
        }
        g(C);
    }

    @Override // i26
    public final void x(ks2 ks2Var) {
        upe.a(this.d, ks2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
