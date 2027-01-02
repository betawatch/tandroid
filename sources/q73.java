// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q73 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ w73 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q73(w73 w73Var, int i, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.d = w73Var;
        this.e = i;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        int i = this.e;
        w73 w73Var = this.d;
        switch (b) {
            case 0:
                q73 q73Var = new q73(w73Var, i, iw2Var, (byte) 0);
                q73Var.c = ((Boolean) obj).booleanValue();
                return q73Var;
            default:
                q73 q73Var2 = new q73(w73Var, i, iw2Var, (byte) 1);
                q73Var2.c = ((Boolean) obj).booleanValue();
                return q73Var2;
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((q73) create(bool, iw2Var)).invokeSuspend(egfVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        jya jyaVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        dx2 dx2Var = dx2.a;
        w73 w73Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        ft5 c = w73Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == dx2Var) {
                            return dx2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    d8i.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = w73Var.h(z4, this);
                    z3 = z4;
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        d8i.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        jyaVar = new d69(i, th);
                        z = z3;
                        return new e18(jyaVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    d8i.b(obj);
                    z3 = z6;
                }
                jyaVar = (jya) obj;
                z = z3;
                return new e18(jyaVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    d8i.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((ce4) w73Var.j.getValue()).a(new f73(3, (iw2) null), this);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        d8i.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new s53(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    d8i.b(obj);
                }
                if (z2) {
                    ft5 c2 = w73Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == dx2Var) {
                        return dx2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new s53(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
