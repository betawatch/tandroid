// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class eq3 extends gq3 implements az2, dy2 {
    public static final /* synthetic */ long n = dx.a.objectFieldOffset(eq3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final ty2 d;
    public final ey2 e;
    public Object f;
    public final Object h;

    public eq3(ty2 ty2Var, ey2 ey2Var) {
        super(-1);
        this.d = ty2Var;
        this.e = ey2Var;
        this.f = wcc.a;
        this.h = xnd.b(ey2Var.getContext());
    }

    @Override // az2
    public final az2 getCallerFrame() {
        return this.e;
    }

    @Override // dy2
    public final qy2 getContext() {
        return this.e.getContext();
    }

    @Override // gq3
    public final Object i() {
        Object obj = this.f;
        this.f = wcc.a;
        return obj;
    }

    @Override // dy2
    public final void resumeWith(Object obj) {
        Throwable a = cj9.a(obj);
        Object br2Var = a == null ? obj : new br2(a, false);
        ey2 ey2Var = this.e;
        qy2 context = ey2Var.getContext();
        ty2 ty2Var = this.d;
        if (ty2Var.d(context)) {
            this.f = br2Var;
            this.c = 0;
            ty2Var.c(ey2Var.getContext(), this);
            return;
        }
        f64 a2 = hwb.a();
        if (a2.c >= 4294967296L) {
            this.f = br2Var;
            this.c = 0;
            js jsVar = a2.e;
            if (jsVar == null) {
                jsVar = new js();
                a2.e = jsVar;
            }
            jsVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            qy2 context2 = ey2Var.getContext();
            Object c = xnd.c(context2, this.h);
            try {
                ey2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                xnd.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ra3.d(this.e) + ']';
    }

    @Override // gq3
    public final dy2 d() {
        return this;
    }
}
