// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pa3 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ va3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pa3(va3 va3Var, int i, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.d = va3Var;
        this.e = i;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        int i = this.e;
        va3 va3Var = this.d;
        switch (b) {
            case 0:
                pa3 pa3Var = new pa3(va3Var, i, dz2Var, (byte) 0);
                pa3Var.c = ((Boolean) obj).booleanValue();
                return pa3Var;
            default:
                pa3 pa3Var2 = new pa3(va3Var, i, dz2Var, (byte) 1);
                pa3Var2.c = ((Boolean) obj).booleanValue();
                return pa3Var2;
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
        }
        return ((pa3) create(bool, dz2Var)).invokeSuspend(mhcVar);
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
        o8b o8bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        zz2 zz2Var = zz2.a;
        va3 va3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        yw5 c = va3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == zz2Var) {
                            return zz2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    w6f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = va3Var.h(z4, this);
                    z3 = z4;
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        w6f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        o8bVar = new wc9(i, th);
                        z = z3;
                        return new b58(o8bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    w6f.b(obj);
                    z3 = z6;
                }
                o8bVar = (o8b) obj;
                z = z3;
                return new b58(o8bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    w6f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((og4) va3Var.j.getValue()).a(new ea3(3, (dz2) null), this);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        w6f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new r83(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    w6f.b(obj);
                }
                if (z2) {
                    yw5 c2 = va3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == zz2Var) {
                        return zz2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new r83(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
