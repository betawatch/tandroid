// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ar3 extends cr3 implements uz2, xy2 {
    public static final /* synthetic */ long n = rx.a.objectFieldOffset(ar3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final nz2 d;
    public final yy2 e;
    public Object f;
    public final Object h;

    public ar3(nz2 nz2Var, yy2 yy2Var) {
        super(-1);
        this.d = nz2Var;
        this.e = yy2Var;
        this.f = rdc.a;
        this.h = wod.b(yy2Var.getContext());
    }

    @Override // uz2
    public final uz2 getCallerFrame() {
        return this.e;
    }

    @Override // xy2
    public final kz2 getContext() {
        return this.e.getContext();
    }

    @Override // cr3
    public final Object i() {
        Object obj = this.f;
        this.f = rdc.a;
        return obj;
    }

    @Override // xy2
    public final void resumeWith(Object obj) {
        Throwable a = sj9.a(obj);
        Object pr2Var = a == null ? obj : new pr2(a, false);
        yy2 yy2Var = this.e;
        kz2 context = yy2Var.getContext();
        nz2 nz2Var = this.d;
        if (nz2Var.d(context)) {
            this.f = pr2Var;
            this.c = 0;
            nz2Var.c(yy2Var.getContext(), this);
            return;
        }
        b74 a2 = zwb.a();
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
            kz2 context2 = yy2Var.getContext();
            Object c = wod.c(context2, this.h);
            try {
                yy2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                wod.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + lb3.d(this.e) + ']';
    }

    @Override // cr3
    public final xy2 d() {
        return this;
    }
}
