// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nv3 extends pv3 implements l23, o13 {
    public static final /* synthetic */ long n = cz.a.objectFieldOffset(nv3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final e23 d;
    public final p13 e;
    public Object f;
    public final Object h;

    public nv3(e23 e23Var, p13 p13Var) {
        super(-1);
        this.d = e23Var;
        this.e = p13Var;
        this.f = m9f.a;
        this.h = bof.b(p13Var.getContext());
    }

    @Override // l23
    public final l23 getCallerFrame() {
        return this.e;
    }

    @Override // o13
    public final b23 getContext() {
        return this.e.getContext();
    }

    @Override // pv3
    public final Object i() {
        Object obj = this.f;
        this.f = m9f.a;
        return obj;
    }

    @Override // o13
    public final void resumeWith(Object obj) {
        Throwable a = qu9.a(obj);
        Object iu2Var = a == null ? obj : new iu2(a, false);
        p13 p13Var = this.e;
        b23 context = p13Var.getContext();
        e23 e23Var = this.d;
        if (e23Var.e(context)) {
            this.f = iu2Var;
            this.c = 0;
            e23Var.d(p13Var.getContext(), this);
            return;
        }
        tb4 a2 = ptd.a();
        if (a2.c >= 4294967296L) {
            this.f = iu2Var;
            this.c = 0;
            ju juVar = a2.e;
            if (juVar == null) {
                juVar = new ju();
                a2.e = juVar;
            }
            juVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            b23 context2 = p13Var.getContext();
            Object c = bof.c(context2, this.h);
            try {
                p13Var.resumeWith(obj);
                while (a2.m()) {
                }
            } finally {
                bof.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + he3.b(this.e) + ']';
    }

    @Override // pv3
    public final o13 d() {
        return this;
    }
}
