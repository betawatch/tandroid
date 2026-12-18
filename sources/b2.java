// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class b2 extends n76 implements v03, q13 {
    public final i13 d;

    public b2(i13 i13Var, boolean z) {
        super(z);
        y((z66) i13Var.get(bt7.b));
        this.d = i13Var.plus(this);
    }

    @Override // n76
    public String D() {
        return super.D();
    }

    @Override // n76
    public final void G(Object obj) {
        if (!(obj instanceof ot2)) {
            Q(obj);
        } else {
            ot2 ot2Var = (ot2) obj;
            P(ot2Var.a, ey.a.getIntVolatile(ot2Var, ot2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(t13 t13Var, b2 b2Var, l05 l05Var) {
        int ordinal = t13Var.ordinal();
        fsc fscVar = fsc.a;
        if (ordinal == 0) {
            try {
                hd8.b(wbf.a(((jh0) l05Var).create(b2Var, this)), fscVar);
                return;
            } finally {
                resumeWith(new cu9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                wbf.a(((jh0) l05Var).create(b2Var, this)).resumeWith(fscVar);
                return;
            }
            if (ordinal != 3) {
                throw new pt2();
            }
            try {
                i13 i13Var = this.d;
                Object c = r3e.c(i13Var, null);
                try {
                    oqc.a(2, l05Var);
                    Object invoke = l05Var.invoke(b2Var, this);
                    if (invoke != r13.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    r3e.a(i13Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // q13
    public final i13 c() {
        return this.d;
    }

    @Override // v03
    public final i13 getContext() {
        return this.d;
    }

    @Override // n76
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // v03
    public final void resumeWith(Object obj) {
        Throwable a = du9.a(obj);
        if (a != null) {
            obj = new ot2(a, false);
        }
        Object C = C(obj);
        if (C == q0e.b) {
            return;
        }
        g(C);
    }

    @Override // n76
    public final void x(pt2 pt2Var) {
        c1f.a(this.d, pt2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
