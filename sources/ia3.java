// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ia3 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ oa3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia3(oa3 oa3Var, int i, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.d = oa3Var;
        this.e = i;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        int i = this.e;
        oa3 oa3Var = this.d;
        switch (b) {
            case 0:
                ia3 ia3Var = new ia3(oa3Var, i, uy2Var, (byte) 0);
                ia3Var.c = ((Boolean) obj).booleanValue();
                return ia3Var;
            default:
                ia3 ia3Var2 = new ia3(oa3Var, i, uy2Var, (byte) 1);
                ia3Var2.c = ((Boolean) obj).booleanValue();
                return ia3Var2;
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
        }
        return ((ia3) create(bool, uy2Var)).invokeSuspend(j4fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        n8b n8bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        qz2 qz2Var = qz2.a;
        oa3 oa3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        ny5 c = oa3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == qz2Var) {
                            return qz2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    gwh.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = oa3Var.h(z4, this);
                    z3 = z4;
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        gwh.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        n8bVar = new md9(i, th);
                        z = z3;
                        return new m68(n8bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    gwh.b(obj);
                    z3 = z6;
                }
                n8bVar = (n8b) obj;
                z = z3;
                return new m68(n8bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    gwh.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((yh4) oa3Var.j.getValue()).a(new x93(3, (uy2) null), this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        gwh.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new k83(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    gwh.b(obj);
                }
                if (z2) {
                    ny5 c2 = oa3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == qz2Var) {
                        return qz2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new k83(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
