// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class u83 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ a93 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u83(a93 a93Var, int i, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.d = a93Var;
        this.e = i;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        int i = this.e;
        a93 a93Var = this.d;
        switch (b) {
            case 0:
                u83 u83Var = new u83(a93Var, i, kx2Var, (byte) 0);
                u83Var.c = ((Boolean) obj).booleanValue();
                return u83Var;
            default:
                u83 u83Var2 = new u83(a93Var, i, kx2Var, (byte) 1);
                u83Var2.c = ((Boolean) obj).booleanValue();
                return u83Var2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((u83) create(bool, kx2Var)).invokeSuspend(edcVar);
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
        c4b c4bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        gy2 gy2Var = gy2.a;
        a93 a93Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        qt5 c = a93Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == gy2Var) {
                            return gy2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    e2f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = a93Var.h(z4, this);
                    z3 = z4;
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        e2f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        c4bVar = new o89(i, th);
                        z = z3;
                        return new v08(c4bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    e2f.b(obj);
                    z3 = z6;
                }
                c4bVar = (c4b) obj;
                z = z3;
                return new v08(c4bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    e2f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((ge4) a93Var.j.getValue()).a(new j83(3, (kx2) null), this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        e2f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new w63(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    e2f.b(obj);
                }
                if (z2) {
                    qt5 c2 = a93Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == gy2Var) {
                        return gy2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new w63(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
