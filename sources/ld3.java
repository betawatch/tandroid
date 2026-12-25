// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ld3 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ rd3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld3(rd3 rd3Var, int i, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.d = rd3Var;
        this.e = i;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        int i = this.e;
        rd3 rd3Var = this.d;
        switch (b) {
            case 0:
                ld3 ld3Var = new ld3(rd3Var, i, v13Var, (byte) 0);
                ld3Var.c = ((Boolean) obj).booleanValue();
                return ld3Var;
            default:
                ld3 ld3Var2 = new ld3(rd3Var, i, v13Var, (byte) 1);
                ld3Var2.c = ((Boolean) obj).booleanValue();
                return ld3Var2;
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((ld3) create(bool, v13Var)).invokeSuspend(etcVar);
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
        zib zibVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        r23 r23Var = r23.a;
        rd3 rd3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        g46 c = rd3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == r23Var) {
                            return r23Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    blf.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = rd3Var.h(z4, this);
                    z3 = z4;
                    if (obj == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        blf.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        zibVar = new tl9(i, th);
                        z = z3;
                        return new ld8(zibVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    blf.b(obj);
                    z3 = z6;
                }
                zibVar = (zib) obj;
                z = z3;
                return new ld8(zibVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    blf.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((wl4) rd3Var.j.getValue()).a(new ad3(3, (v13) null), this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        blf.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new nb3(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    blf.b(obj);
                }
                if (z2) {
                    g46 c2 = rd3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == r23Var) {
                        return r23Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new nb3(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
