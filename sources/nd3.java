// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nd3 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ td3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nd3(td3 td3Var, int i, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = td3Var;
        this.e = i;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        int i = this.e;
        td3 td3Var = this.d;
        switch (b) {
            case 0:
                nd3 nd3Var = new nd3(td3Var, i, x13Var, (byte) 0);
                nd3Var.c = ((Boolean) obj).booleanValue();
                return nd3Var;
            default:
                nd3 nd3Var2 = new nd3(td3Var, i, x13Var, (byte) 1);
                nd3Var2.c = ((Boolean) obj).booleanValue();
                return nd3Var2;
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((nd3) create(bool, x13Var)).invokeSuspend(nucVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        yjb yjbVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        t23 t23Var = t23.a;
        td3 td3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        j46 c = td3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == t23Var) {
                            return t23Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    jmf.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = td3Var.h(z4, this);
                    z3 = z4;
                    if (obj == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        jmf.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        yjbVar = new tm9(i, th);
                        z = z3;
                        return new le8(yjbVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    jmf.b(obj);
                    z3 = z6;
                }
                yjbVar = (yjb) obj;
                z = z3;
                return new le8(yjbVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    jmf.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((yl4) td3Var.j.getValue()).a(new cd3(3, (x13) null), this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        jmf.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new pb3(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    jmf.b(obj);
                }
                if (z2) {
                    j46 c2 = td3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == t23Var) {
                        return t23Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new pb3(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
