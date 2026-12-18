// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nu3 extends pu3 implements s13, v03 {
    public static final /* synthetic */ long n = ey.a.objectFieldOffset(nu3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final l13 d;
    public final w03 e;
    public Object f;
    public final Object h;

    public nu3(l13 l13Var, w03 w03Var) {
        super(-1);
        this.d = l13Var;
        this.e = w03Var;
        this.f = hd8.a;
        this.h = r3e.b(w03Var.getContext());
    }

    @Override // s13
    public final s13 getCallerFrame() {
        return this.e;
    }

    @Override // v03
    public final i13 getContext() {
        return this.e.getContext();
    }

    @Override // pu3
    public final Object i() {
        Object obj = this.f;
        this.f = hd8.a;
        return obj;
    }

    @Override // v03
    public final void resumeWith(Object obj) {
        Throwable a = du9.a(obj);
        Object ot2Var = a == null ? obj : new ot2(a, false);
        w03 w03Var = this.e;
        i13 context = w03Var.getContext();
        l13 l13Var = this.d;
        if (l13Var.d(context)) {
            this.f = ot2Var;
            this.c = 0;
            l13Var.c(w03Var.getContext(), this);
            return;
        }
        ua4 a2 = t9c.a();
        if (a2.c >= 4294967296L) {
            this.f = ot2Var;
            this.c = 0;
            lt ltVar = a2.e;
            if (ltVar == null) {
                ltVar = new lt();
                a2.e = ltVar;
            }
            ltVar.addLast(this);
            return;
        }
        a2.i(true);
        try {
            i13 context2 = w03Var.getContext();
            Object c = r3e.c(context2, this.h);
            try {
                w03Var.resumeWith(obj);
                while (a2.l()) {
                }
            } finally {
                r3e.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + md3.d(this.e) + ']';
    }

    @Override // pu3
    public final v03 d() {
        return this;
    }
}
