// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e26 extends cn9 implements jw4 {
    public av7 b;
    public ij2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ i26 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e26(qz2 qz2Var, i26 i26Var) {
        super(2, qz2Var);
        this.f = i26Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        e26 e26Var = new e26(qz2Var, this.f);
        e26Var.e = obj;
        return e26Var;
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        return ((e26) create((jha) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        av7 b;
        av7 av7Var;
        rk6 rk6Var;
        jha jhaVar;
        byte b2 = this.d;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            e9f.b(obj);
            jha jhaVar2 = (jha) this.e;
            Object v = this.f.v();
            if (v instanceof ij2) {
                kj2 kj2Var = ((ij2) v).e;
                this.d = (byte) 1;
                jhaVar2.c(kj2Var, this);
                return m03Var;
            }
            if ((v instanceof tv5) && (b = ((tv5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                rk6 rk6Var2 = (rk6) f;
                av7Var = b;
                rk6Var = rk6Var2;
                jhaVar = jhaVar2;
                if (!rk6Var.equals(av7Var)) {
                }
            }
        } else if (b2 == 1) {
            e9f.b(obj);
        } else {
            if (b2 != 2) {
                vrb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rk6Var = this.c;
            av7Var = this.b;
            jhaVar = (jha) this.e;
            e9f.b(obj);
            rk6Var = rk6Var.g();
            if (!rk6Var.equals(av7Var)) {
                if (rk6Var instanceof ij2) {
                    ij2 ij2Var = (ij2) rk6Var;
                    kj2 kj2Var2 = ij2Var.e;
                    this.e = jhaVar;
                    this.b = av7Var;
                    this.c = ij2Var;
                    this.d = (byte) 2;
                    jhaVar.c(kj2Var2, this);
                    return m03Var;
                }
                rk6Var = rk6Var.g();
                if (!rk6Var.equals(av7Var)) {
                }
            }
        }
        return qjc.a;
    }
}
