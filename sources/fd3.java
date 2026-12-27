// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fd3 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ ld3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd3(ld3 ld3Var, int i, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.d = ld3Var;
        this.e = i;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        int i = this.e;
        ld3 ld3Var = this.d;
        switch (b) {
            case 0:
                fd3 fd3Var = new fd3(ld3Var, i, p13Var, (byte) 0);
                fd3Var.c = ((Boolean) obj).booleanValue();
                return fd3Var;
            default:
                fd3 fd3Var2 = new fd3(ld3Var, i, p13Var, (byte) 1);
                fd3Var2.c = ((Boolean) obj).booleanValue();
                return fd3Var2;
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        p13 p13Var = (p13) obj2;
        switch (b) {
        }
        return ((fd3) create(bool, p13Var)).invokeSuspend(rdeVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        rjb rjbVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        l23 l23Var = l23.a;
        ld3 ld3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        b46 c = ld3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == l23Var) {
                            return l23Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    q5h.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = ld3Var.h(z4, this);
                    z3 = z4;
                    if (obj == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        q5h.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        rjbVar = new nm9(i, th);
                        z = z3;
                        return new ge8(rjbVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    q5h.b(obj);
                    z3 = z6;
                }
                rjbVar = (rjb) obj;
                z = z3;
                return new ge8(rjbVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    q5h.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((rl4) ld3Var.j.getValue()).a(new uc3(3, (p13) null), this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        q5h.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new hb3(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    q5h.b(obj);
                }
                if (z2) {
                    b46 c2 = ld3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == l23Var) {
                        return l23Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new hb3(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
