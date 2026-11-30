// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ip3 extends kp3 implements fy2, ix2 {
    public static final /* synthetic */ long n = ex.a.objectFieldOffset(ip3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final yx2 d;
    public final jx2 e;
    public Object f;
    public final Object h;

    public ip3(yx2 yx2Var, jx2 jx2Var) {
        super(-1);
        this.d = yx2Var;
        this.e = jx2Var;
        this.f = iac.a;
        this.h = ukd.b(jx2Var.getContext());
    }

    @Override // fy2
    public final fy2 getCallerFrame() {
        return this.e;
    }

    @Override // ix2
    public final vx2 getContext() {
        return this.e.getContext();
    }

    @Override // kp3
    public final Object i() {
        Object obj = this.f;
        this.f = iac.a;
        return obj;
    }

    @Override // ix2
    public final void resumeWith(Object obj) {
        Throwable a = rg9.a(obj);
        Object hq2Var = a == null ? obj : new hq2(a, false);
        jx2 jx2Var = this.e;
        vx2 context = jx2Var.getContext();
        yx2 yx2Var = this.d;
        if (yx2Var.d(context)) {
            this.f = hq2Var;
            this.c = 0;
            yx2Var.c(jx2Var.getContext(), this);
            return;
        }
        i54 a2 = stb.a();
        if (a2.c >= 4294967296L) {
            this.f = hq2Var;
            this.c = 0;
            ks ksVar = a2.e;
            if (ksVar == null) {
                ksVar = new ks();
                a2.e = ksVar;
            }
            ksVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            vx2 context2 = jx2Var.getContext();
            Object c = ukd.c(context2, this.h);
            try {
                jx2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                ukd.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + u93.d(this.e) + ']';
    }

    @Override // kp3
    public final ix2 d() {
        return this;
    }
}
