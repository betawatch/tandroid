// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ha3 extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ na3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha3(na3 na3Var, int i, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = na3Var;
        this.e = i;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        int i = this.e;
        na3 na3Var = this.d;
        switch (b) {
            case 0:
                ha3 ha3Var = new ha3(na3Var, i, wy2Var, (byte) 0);
                ha3Var.c = ((Boolean) obj).booleanValue();
                return ha3Var;
            default:
                ha3 ha3Var2 = new ha3(na3Var, i, wy2Var, (byte) 1);
                ha3Var2.c = ((Boolean) obj).booleanValue();
                return ha3Var2;
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((ha3) create(bool, wy2Var)).invokeSuspend(gfcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ng0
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
        sz2 sz2Var = sz2.a;
        na3 na3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        iv5 c = na3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == sz2Var) {
                            return sz2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    k4f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = na3Var.h(z4, this);
                    z3 = z4;
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        k4f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        a6bVar = new ja9(i, th);
                        z = z3;
                        return new q28(a6bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    k4f.b(obj);
                    z3 = z6;
                }
                a6bVar = (a6b) obj;
                z = z3;
                return new q28(a6bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    k4f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((xf4) na3Var.j.getValue()).a(new w93(3, (wy2) null), this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        k4f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new j83(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    k4f.b(obj);
                }
                if (z2) {
                    iv5 c2 = na3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == sz2Var) {
                        return sz2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new j83(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
