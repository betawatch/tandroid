// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jc3 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ pc3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc3(pc3 pc3Var, int i, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.d = pc3Var;
        this.e = i;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        int i = this.e;
        pc3 pc3Var = this.d;
        switch (b) {
            case 0:
                jc3 jc3Var = new jc3(pc3Var, i, v03Var, (byte) 0);
                jc3Var.c = ((Boolean) obj).booleanValue();
                return jc3Var;
            default:
                jc3 jc3Var2 = new jc3(pc3Var, i, v03Var, (byte) 1);
                jc3Var2.c = ((Boolean) obj).booleanValue();
                return jc3Var2;
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        v03 v03Var = (v03) obj2;
        switch (b) {
        }
        return ((jc3) create(bool, v03Var)).invokeSuspend(fscVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        aib aibVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        r13 r13Var = r13.a;
        pc3 pc3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        c36 c = pc3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == r13Var) {
                            return r13Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    wjf.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = pc3Var.h(z4, this);
                    z3 = z4;
                    if (obj == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        wjf.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        aibVar = new zk9(i, th);
                        z = z3;
                        return new wc8(aibVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    wjf.b(obj);
                    z3 = z6;
                }
                aibVar = (aib) obj;
                z = z3;
                return new wc8(aibVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    wjf.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((uk4) pc3Var.j.getValue()).a(new yb3(3, (v03) null), this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        wjf.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new la3(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    wjf.b(obj);
                }
                if (z2) {
                    c36 c2 = pc3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == r13Var) {
                        return r13Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new la3(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
