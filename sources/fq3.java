// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fq3 extends hq3 implements cz2, fy2 {
    public static final /* synthetic */ long n = fy.a.objectFieldOffset(fq3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final vy2 d;
    public final gy2 e;
    public Object f;
    public final Object h;

    public fq3(vy2 vy2Var, gy2 gy2Var) {
        super(-1);
        this.d = vy2Var;
        this.e = gy2Var;
        this.f = tac.a;
        this.h = lld.b(gy2Var.getContext());
    }

    @Override // cz2
    public final cz2 getCallerFrame() {
        return this.e;
    }

    @Override // fy2
    public final sy2 getContext() {
        return this.e.getContext();
    }

    @Override // hq3
    public final Object i() {
        Object obj = this.f;
        this.f = tac.a;
        return obj;
    }

    @Override // fy2
    public final void resumeWith(Object obj) {
        Throwable a = bh9.a(obj);
        Object er2Var = a == null ? obj : new er2(a, false);
        gy2 gy2Var = this.e;
        sy2 context = gy2Var.getContext();
        vy2 vy2Var = this.d;
        if (vy2Var.d(context)) {
            this.f = er2Var;
            this.c = 0;
            vy2Var.c(gy2Var.getContext(), this);
            return;
        }
        d64 a2 = fub.a();
        if (a2.c >= 4294967296L) {
            this.f = er2Var;
            this.c = 0;
            lt ltVar = a2.e;
            if (ltVar == null) {
                ltVar = new lt();
                a2.e = ltVar;
            }
            ltVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            sy2 context2 = gy2Var.getContext();
            Object c = lld.c(context2, this.h);
            try {
                gy2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                lld.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ta3.d(this.e) + ']';
    }

    @Override // hq3
    public final fy2 d() {
        return this;
    }
}
