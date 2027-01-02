// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pp3 extends rp3 implements ex2, iw2 {
    public static final /* synthetic */ long n = iy.a.objectFieldOffset(pp3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final xw2 d;
    public final jw2 e;
    public Object f;
    public final Object h;

    public pp3(xw2 xw2Var, jw2 jw2Var) {
        super(-1);
        this.d = xw2Var;
        this.e = jw2Var;
        this.f = p18.a;
        this.h = arg.b(jw2Var.getContext());
    }

    @Override // ex2
    public final ex2 getCallerFrame() {
        return this.e;
    }

    @Override // iw2
    public final uw2 getContext() {
        return this.e.getContext();
    }

    @Override // rp3
    public final Object i() {
        Object obj = this.f;
        this.f = p18.a;
        return obj;
    }

    @Override // iw2
    public final void resumeWith(Object obj) {
        Throwable a = ue9.a(obj);
        Object jp2Var = a == null ? obj : new jp2(a, false);
        jw2 jw2Var = this.e;
        uw2 context = jw2Var.getContext();
        xw2 xw2Var = this.d;
        if (xw2Var.e(context)) {
            this.f = jp2Var;
            this.c = 0;
            xw2Var.d(jw2Var.getContext(), this);
            return;
        }
        n44 a2 = cye.a();
        if (a2.c >= 4294967296L) {
            this.f = jp2Var;
            this.c = 0;
            wt wtVar = a2.e;
            if (wtVar == null) {
                wtVar = new wt();
                a2.e = wtVar;
            }
            wtVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            uw2 context2 = jw2Var.getContext();
            Object c = arg.c(context2, this.h);
            try {
                jw2Var.resumeWith(obj);
                while (a2.m()) {
                }
            } finally {
                arg.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + s83.b(this.e) + ']';
    }

    @Override // rp3
    public final iw2 d() {
        return this;
    }
}
