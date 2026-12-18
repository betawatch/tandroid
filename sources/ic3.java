// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ic3 extends gyb implements xz4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ pc3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic3(pc3 pc3Var, v03 v03Var) {
        super(1, v03Var);
        this.c = pc3Var;
    }

    @Override // jh0
    public final v03 create(v03 v03Var) {
        return new ic3(this.c, v03Var);
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        return ((ic3) create((v03) obj)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        aib aibVar;
        byte b = this.b;
        pc3 pc3Var = this.c;
        r13 r13Var = r13.a;
        try {
        } catch (Throwable th2) {
            c36 c = pc3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != r13Var) {
                obj = b2;
                th = th2;
            }
            return r13Var;
        }
        if (b == 0) {
            wjf.b(obj);
            this.b = (byte) 1;
            obj = pc3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                wjf.b(obj);
                aibVar = new zk9(((Number) obj).intValue(), th);
                return new wc8(aibVar, Boolean.TRUE);
            }
            wjf.b(obj);
        }
        aibVar = (aib) obj;
        return new wc8(aibVar, Boolean.TRUE);
    }
}
