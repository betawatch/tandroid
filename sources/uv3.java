// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uv3 extends wv3 implements u23, x13 {
    public static final /* synthetic */ long n = ez.a.objectFieldOffset(uv3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final n23 d;
    public final y13 e;
    public Object f;
    public final Object h;

    public uv3(n23 n23Var, y13 y13Var) {
        super(-1);
        this.d = n23Var;
        this.e = y13Var;
        this.f = we8.a;
        this.h = g6e.b(y13Var.getContext());
    }

    @Override // u23
    public final u23 getCallerFrame() {
        return this.e;
    }

    @Override // x13
    public final k23 getContext() {
        return this.e.getContext();
    }

    @Override // wv3
    public final Object i() {
        Object obj = this.f;
        this.f = we8.a;
        return obj;
    }

    @Override // x13
    public final void resumeWith(Object obj) {
        Throwable a = uv9.a(obj);
        Object ru2Var = a == null ? obj : new ru2(a, false);
        y13 y13Var = this.e;
        k23 context = y13Var.getContext();
        n23 n23Var = this.d;
        if (n23Var.e(context)) {
            this.f = ru2Var;
            this.c = 0;
            n23Var.d(y13Var.getContext(), this);
            return;
        }
        bc4 a2 = vbc.a();
        if (a2.c >= 4294967296L) {
            this.f = ru2Var;
            this.c = 0;
            lu luVar = a2.e;
            if (luVar == null) {
                luVar = new lu();
                a2.e = luVar;
            }
            luVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            k23 context2 = y13Var.getContext();
            Object c = g6e.c(context2, this.h);
            try {
                y13Var.resumeWith(obj);
                while (a2.m()) {
                }
            } finally {
                g6e.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + qe3.d(this.e) + ']';
    }

    @Override // wv3
    public final x13 d() {
        return this;
    }
}
