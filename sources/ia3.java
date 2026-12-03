// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ia3 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ oa3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia3(oa3 oa3Var, int i, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.d = oa3Var;
        this.e = i;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        int i = this.e;
        oa3 oa3Var = this.d;
        switch (b) {
            case 0:
                ia3 ia3Var = new ia3(oa3Var, i, xy2Var, (byte) 0);
                ia3Var.c = ((Boolean) obj).booleanValue();
                return ia3Var;
            default:
                ia3 ia3Var2 = new ia3(oa3Var, i, xy2Var, (byte) 1);
                ia3Var2.c = ((Boolean) obj).booleanValue();
                return ia3Var2;
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((ia3) create(bool, xy2Var)).invokeSuspend(gfcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        a6b a6bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        tz2 tz2Var = tz2.a;
        oa3 oa3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        jv5 c = oa3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == tz2Var) {
                            return tz2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    j4f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = oa3Var.h(z4, this);
                    z3 = z4;
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        j4f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        a6bVar = new ka9(i, th);
                        z = z3;
                        return new q28(a6bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    j4f.b(obj);
                    z3 = z6;
                }
                a6bVar = (a6b) obj;
                z = z3;
                return new q28(a6bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    j4f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((yf4) oa3Var.j.getValue()).a(new x93(3, (xy2) null), this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        j4f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new k83(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    j4f.b(obj);
                }
                if (z2) {
                    jv5 c2 = oa3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == tz2Var) {
                        return tz2Var;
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
