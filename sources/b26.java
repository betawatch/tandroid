// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b26 extends zm9 implements gw4 {
    public xu7 b;
    public ij2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ f26 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b26(qz2 qz2Var, f26 f26Var) {
        super(2, qz2Var);
        this.f = f26Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        b26 b26Var = new b26(qz2Var, this.f);
        b26Var.e = obj;
        return b26Var;
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        return ((b26) create((gha) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xu7 b;
        xu7 xu7Var;
        ok6 ok6Var;
        gha ghaVar;
        byte b2 = this.d;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            a9f.b(obj);
            gha ghaVar2 = (gha) this.e;
            Object v = this.f.v();
            if (v instanceof ij2) {
                kj2 kj2Var = ((ij2) v).e;
                this.d = (byte) 1;
                ghaVar2.c(kj2Var, this);
                return m03Var;
            }
            if ((v instanceof qv5) && (b = ((qv5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                ok6 ok6Var2 = (ok6) f;
                xu7Var = b;
                ok6Var = ok6Var2;
                ghaVar = ghaVar2;
                if (!ok6Var.equals(xu7Var)) {
                }
            }
        } else if (b2 == 1) {
            a9f.b(obj);
        } else {
            if (b2 != 2) {
                prb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ok6Var = this.c;
            xu7Var = this.b;
            ghaVar = (gha) this.e;
            a9f.b(obj);
            ok6Var = ok6Var.g();
            if (!ok6Var.equals(xu7Var)) {
                if (ok6Var instanceof ij2) {
                    ij2 ij2Var = (ij2) ok6Var;
                    kj2 kj2Var2 = ij2Var.e;
                    this.e = ghaVar;
                    this.b = xu7Var;
                    this.c = ij2Var;
                    this.d = (byte) 2;
                    ghaVar.c(kj2Var2, this);
                    return m03Var;
                }
                ok6Var = ok6Var.g();
                if (!ok6Var.equals(xu7Var)) {
                }
            }
        }
        return mjc.a;
    }
}
