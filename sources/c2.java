// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class c2 extends f06 implements bz2, wz2 {
    public final oz2 d;

    public c2(oz2 oz2Var, boolean z) {
        super(z);
        y((rz5) oz2Var.get(zj5.c));
        this.d = oz2Var.plus(this);
    }

    @Override // f06
    public String D() {
        return super.D();
    }

    @Override // f06
    public final void G(Object obj) {
        if (!(obj instanceof tr2)) {
            Q(obj);
        } else {
            tr2 tr2Var = (tr2) obj;
            P(tr2Var.a, wx.a.getIntVolatile(tr2Var, tr2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(zz2 zz2Var, c2 c2Var, ov4 ov4Var) {
        int ordinal = zz2Var.ordinal();
        chc chcVar = chc.a;
        if (ordinal == 0) {
            try {
                nfc.c(lye.a(((tg0) ov4Var).create(c2Var, this)), chcVar);
                return;
            } finally {
                resumeWith(new il9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                lye.a(((tg0) ov4Var).create(c2Var, this)).resumeWith(chcVar);
                return;
            }
            if (ordinal != 3) {
                throw new ur2();
            }
            try {
                oz2 oz2Var = this.d;
                Object c = qqd.c(oz2Var, null);
                try {
                    nfc.a(2, ov4Var);
                    Object invoke = ov4Var.invoke(c2Var, this);
                    if (invoke != xz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    qqd.a(oz2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // wz2
    public final oz2 c() {
        return this.d;
    }

    @Override // bz2
    public final oz2 getContext() {
        return this.d;
    }

    @Override // f06
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // bz2
    public final void resumeWith(Object obj) {
        Throwable a = jl9.a(obj);
        if (a != null) {
            obj = new tr2(a, false);
        }
        Object C = C(obj);
        if (C == qnd.b) {
            return;
        }
        g(C);
    }

    @Override // f06
    public final void x(ur2 ur2Var) {
        ume.a(this.d, ur2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
