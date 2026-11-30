// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r83 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ x83 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r83(x83 x83Var, int i, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.d = x83Var;
        this.e = i;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        int i = this.e;
        x83 x83Var = this.d;
        switch (b) {
            case 0:
                r83 r83Var = new r83(x83Var, i, ix2Var, (byte) 0);
                r83Var.c = ((Boolean) obj).booleanValue();
                return r83Var;
            default:
                r83 r83Var2 = new r83(x83Var, i, ix2Var, (byte) 1);
                r83Var2.c = ((Boolean) obj).booleanValue();
                return r83Var2;
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((r83) create(bool, ix2Var)).invokeSuspend(xbcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        w2b w2bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        ey2 ey2Var = ey2.a;
        x83 x83Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        ns5 c = x83Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == ey2Var) {
                            return ey2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    k0f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = x83Var.h(z4, this);
                    z3 = z4;
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        k0f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        w2bVar = new i79(i, th);
                        z = z3;
                        return new oz7(w2bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    k0f.b(obj);
                    z3 = z6;
                }
                w2bVar = (w2b) obj;
                z = z3;
                return new oz7(w2bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    k0f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((ae4) x83Var.j.getValue()).a(new g83(3, (ix2) null), this);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        k0f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new t63(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    k0f.b(obj);
                }
                if (z2) {
                    ns5 c2 = x83Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == ey2Var) {
                        return ey2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new t63(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
