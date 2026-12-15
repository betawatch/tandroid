// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cb3 extends fqb implements vv4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ jb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb3(jb3 jb3Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.c = jb3Var;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new cb3(this.c, qz2Var);
    }

    @Override // vv4
    public final Object invoke(Object obj) {
        return ((cb3) create((qz2) obj)).invokeSuspend(qjc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        hab habVar;
        byte b = this.b;
        jb3 jb3Var = this.c;
        m03 m03Var = m03.a;
        try {
        } catch (Throwable th2) {
            zx5 c = jb3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != m03Var) {
                obj = b2;
                th = th2;
            }
            return m03Var;
        }
        if (b == 0) {
            e9f.b(obj);
            this.b = (byte) 1;
            obj = jb3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                e9f.b(obj);
                habVar = new ee9(((Number) obj).intValue(), th);
                return new i68(habVar, Boolean.TRUE);
            }
            e9f.b(obj);
        }
        habVar = (hab) obj;
        return new i68(habVar, Boolean.TRUE);
    }
}
