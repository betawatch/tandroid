// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lp3 extends np3 implements hy2, kx2 {
    public static final /* synthetic */ long n = ex.a.objectFieldOffset(lp3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final ay2 d;
    public final lx2 e;
    public Object f;
    public final Object h;

    public lp3(ay2 ay2Var, lx2 lx2Var) {
        super(-1);
        this.d = ay2Var;
        this.e = lx2Var;
        this.f = pbc.a;
        this.h = smd.b(lx2Var.getContext());
    }

    @Override // hy2
    public final hy2 getCallerFrame() {
        return this.e;
    }

    @Override // kx2
    public final xx2 getContext() {
        return this.e.getContext();
    }

    @Override // np3
    public final Object i() {
        Object obj = this.f;
        this.f = pbc.a;
        return obj;
    }

    @Override // kx2
    public final void resumeWith(Object obj) {
        Throwable a = yh9.a(obj);
        Object iq2Var = a == null ? obj : new iq2(a, false);
        lx2 lx2Var = this.e;
        xx2 context = lx2Var.getContext();
        ay2 ay2Var = this.d;
        if (ay2Var.d(context)) {
            this.f = iq2Var;
            this.c = 0;
            ay2Var.c(lx2Var.getContext(), this);
            return;
        }
        k54 a2 = avb.a();
        if (a2.c >= 4294967296L) {
            this.f = iq2Var;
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
            xx2 context2 = lx2Var.getContext();
            Object c = smd.c(context2, this.h);
            try {
                lx2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                smd.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + x93.d(this.e) + ']';
    }

    @Override // np3
    public final kx2 d() {
        return this;
    }
}
