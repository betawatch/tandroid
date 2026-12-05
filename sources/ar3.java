// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ar3 extends cr3 implements tz2, wy2 {
    public static final /* synthetic */ long n = rx.a.objectFieldOffset(ar3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final mz2 d;
    public final xy2 e;
    public Object f;
    public final Object h;

    public ar3(mz2 mz2Var, xy2 xy2Var) {
        super(-1);
        this.d = mz2Var;
        this.e = xy2Var;
        this.f = gfc.a;
        this.h = mqd.b(xy2Var.getContext());
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        return this.e;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.e.getContext();
    }

    @Override // cr3
    public final Object i() {
        Object obj = this.f;
        this.f = gfc.a;
        return obj;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = yk9.a(obj);
        Object pr2Var = a == null ? obj : new pr2(a, false);
        xy2 xy2Var = this.e;
        jz2 context = xy2Var.getContext();
        mz2 mz2Var = this.d;
        if (mz2Var.d(context)) {
            this.f = pr2Var;
            this.c = 0;
            mz2Var.c(xy2Var.getContext(), this);
            return;
        }
        a74 a2 = qyb.a();
        if (a2.c >= 4294967296L) {
            this.f = pr2Var;
            this.c = 0;
            xs xsVar = a2.e;
            if (xsVar == null) {
                xsVar = new xs();
                a2.e = xsVar;
            }
            xsVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            jz2 context2 = xy2Var.getContext();
            Object c = mqd.c(context2, this.h);
            try {
                xy2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                mqd.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + kb3.d(this.e) + ']';
    }

    @Override // cr3
    public final wy2 d() {
        return this;
    }
}
