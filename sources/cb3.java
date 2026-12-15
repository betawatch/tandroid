// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cb3 extends zpb implements sv4 {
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

    @Override // sv4
    public final Object invoke(Object obj) {
        return ((cb3) create((qz2) obj)).invokeSuspend(mjc.a);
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
        eab eabVar;
        byte b = this.b;
        jb3 jb3Var = this.c;
        m03 m03Var = m03.a;
        try {
        } catch (Throwable th2) {
            wx5 c = jb3Var.c();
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
            a9f.b(obj);
            this.b = (byte) 1;
            obj = jb3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                a9f.b(obj);
                eabVar = new be9(((Number) obj).intValue(), th);
                return new f68(eabVar, Boolean.TRUE);
            }
            a9f.b(obj);
        }
        eabVar = (eab) obj;
        return new f68(eabVar, Boolean.TRUE);
    }
}
