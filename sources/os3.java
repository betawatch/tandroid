// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class os3 extends qs3 implements tz2, wy2 {
    public static final /* synthetic */ long n = ny.a.objectFieldOffset(os3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final mz2 d;
    public final xy2 e;
    public Object f;
    public final Object h;

    public os3(mz2 mz2Var, xy2 xy2Var) {
        super(-1);
        this.d = mz2Var;
        this.e = xy2Var;
        this.f = k6f.a;
        this.h = ojg.b(xy2Var.getContext());
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        return this.e;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.e.getContext();
    }

    @Override // qs3
    public final Object i() {
        Object obj = this.f;
        this.f = k6f.a;
        return obj;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = co9.a(obj);
        Object vr2Var = a == null ? obj : new vr2(a, false);
        xy2 xy2Var = this.e;
        jz2 context = xy2Var.getContext();
        mz2 mz2Var = this.d;
        if (mz2Var.e(context)) {
            this.f = vr2Var;
            this.c = 0;
            mz2Var.d(xy2Var.getContext(), this);
            return;
        }
        g84 a2 = cpe.a();
        if (a2.c >= 4294967296L) {
            this.f = vr2Var;
            this.c = 0;
            vt vtVar = a2.e;
            if (vtVar == null) {
                vtVar = new vt();
                a2.e = vtVar;
            }
            vtVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            jz2 context2 = xy2Var.getContext();
            Object c = ojg.c(context2, this.h);
            try {
                xy2Var.resumeWith(obj);
                while (a2.m()) {
                }
            } finally {
                ojg.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + mb3.b(this.e) + ']';
    }

    @Override // qs3
    public final wy2 d() {
        return this;
    }
}
