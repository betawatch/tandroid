// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ra3 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ xa3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra3(xa3 xa3Var, int i, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.d = xa3Var;
        this.e = i;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        int i = this.e;
        xa3 xa3Var = this.d;
        switch (b) {
            case 0:
                ra3 ra3Var = new ra3(xa3Var, i, gz2Var, (byte) 0);
                ra3Var.c = ((Boolean) obj).booleanValue();
                return ra3Var;
            default:
                ra3 ra3Var2 = new ra3(xa3Var, i, gz2Var, (byte) 1);
                ra3Var2.c = ((Boolean) obj).booleanValue();
                return ra3Var2;
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
        }
        return ((ra3) create(bool, gz2Var)).invokeSuspend(whcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        t8b t8bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        c03 c03Var = c03.a;
        xa3 xa3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        ax5 c = xa3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == c03Var) {
                            return c03Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    f7f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = xa3Var.h(z4, this);
                    z3 = z4;
                    if (obj == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        f7f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        t8bVar = new fd9(i, th);
                        z = z3;
                        return new m58(t8bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    f7f.b(obj);
                    z3 = z6;
                }
                t8bVar = (t8b) obj;
                z = z3;
                return new m58(t8bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    f7f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((pg4) xa3Var.j.getValue()).a(new ga3(3, (gz2) null), this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        f7f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new t83(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    f7f.b(obj);
                }
                if (z2) {
                    ax5 c2 = xa3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == c03Var) {
                        return c03Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new t83(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
