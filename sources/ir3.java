// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ir3 extends kr3 implements d03, gz2 {
    public static final /* synthetic */ long n = cy.a.objectFieldOffset(ir3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final wz2 d;
    public final hz2 e;
    public Object f;
    public final Object h;

    public ir3(wz2 wz2Var, hz2 hz2Var) {
        super(-1);
        this.d = wz2Var;
        this.e = hz2Var;
        this.f = hgc.a;
        this.h = jrd.b(hz2Var.getContext());
    }

    @Override // d03
    public final d03 getCallerFrame() {
        return this.e;
    }

    @Override // gz2
    public final tz2 getContext() {
        return this.e.getContext();
    }

    @Override // kr3
    public final Object i() {
        Object obj = this.f;
        this.f = hgc.a;
        return obj;
    }

    @Override // gz2
    public final void resumeWith(Object obj) {
        Throwable a = dm9.a(obj);
        Object yr2Var = a == null ? obj : new yr2(a, false);
        hz2 hz2Var = this.e;
        tz2 context = hz2Var.getContext();
        wz2 wz2Var = this.d;
        if (wz2Var.d(context)) {
            this.f = yr2Var;
            this.c = 0;
            wz2Var.c(hz2Var.getContext(), this);
            return;
        }
        i74 a2 = rzb.a();
        if (a2.c >= 4294967296L) {
            this.f = yr2Var;
            this.c = 0;
            jt jtVar = a2.e;
            if (jtVar == null) {
                jtVar = new jt();
                a2.e = jtVar;
            }
            jtVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            tz2 context2 = hz2Var.getContext();
            Object c = jrd.c(context2, this.h);
            try {
                hz2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                jrd.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ub3.d(this.e) + ']';
    }

    @Override // kr3
    public final gz2 d() {
        return this;
    }
}
