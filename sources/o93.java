// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class o93 extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ u93 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o93(u93 u93Var, int i, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = u93Var;
        this.e = i;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        int i = this.e;
        u93 u93Var = this.d;
        switch (b) {
            case 0:
                o93 o93Var = new o93(u93Var, i, dy2Var, (byte) 0);
                o93Var.c = ((Boolean) obj).booleanValue();
                return o93Var;
            default:
                o93 o93Var2 = new o93(u93Var, i, dy2Var, (byte) 1);
                o93Var2.c = ((Boolean) obj).booleanValue();
                return o93Var2;
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((o93) create(bool, dy2Var)).invokeSuspend(jecVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        g5b g5bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        zy2 zy2Var = zy2.a;
        u93 u93Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        ou5 c = u93Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == zy2Var) {
                            return zy2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    l3f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = u93Var.h(z4, this);
                    z3 = z4;
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        l3f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        g5bVar = new q99(i, th);
                        z = z3;
                        return new z18(g5bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    l3f.b(obj);
                    z3 = z6;
                }
                g5bVar = (g5b) obj;
                z = z3;
                return new z18(g5bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    l3f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((cf4) u93Var.j.getValue()).a(new d93(3, (dy2) null), this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        l3f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new q73(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    l3f.b(obj);
                }
                if (z2) {
                    ou5 c2 = u93Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == zy2Var) {
                        return zy2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new q73(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
