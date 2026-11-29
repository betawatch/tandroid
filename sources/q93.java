// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q93 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ w93 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q93(w93 w93Var, int i, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.d = w93Var;
        this.e = i;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        int i = this.e;
        w93 w93Var = this.d;
        switch (b) {
            case 0:
                q93 q93Var = new q93(w93Var, i, fy2Var, (byte) 0);
                q93Var.c = ((Boolean) obj).booleanValue();
                return q93Var;
            default:
                q93 q93Var2 = new q93(w93Var, i, fy2Var, (byte) 1);
                q93Var2.c = ((Boolean) obj).booleanValue();
                return q93Var2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((q93) create(bool, fy2Var)).invokeSuspend(iccVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        c3b c3bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        bz2 bz2Var = bz2.a;
        w93 w93Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        it5 c = w93Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == bz2Var) {
                            return bz2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    w0f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = w93Var.h(z4, this);
                    z3 = z4;
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        w0f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        c3bVar = new p79(i, th);
                        z = z3;
                        return new a08(c3bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    w0f.b(obj);
                    z3 = z6;
                }
                c3bVar = (c3b) obj;
                z = z3;
                return new a08(c3bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    w0f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((he4) w93Var.j.getValue()).a(new f93(3, (fy2) null), this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        w0f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new s73(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    w0f.b(obj);
                }
                if (z2) {
                    it5 c2 = w93Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == bz2Var) {
                        return bz2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new s73(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
