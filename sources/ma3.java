// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ma3 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ sa3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ma3(sa3 sa3Var, int i, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = sa3Var;
        this.e = i;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        int i = this.e;
        sa3 sa3Var = this.d;
        switch (b) {
            case 0:
                ma3 ma3Var = new ma3(sa3Var, i, bz2Var, (byte) 0);
                ma3Var.c = ((Boolean) obj).booleanValue();
                return ma3Var;
            default:
                ma3 ma3Var2 = new ma3(sa3Var, i, bz2Var, (byte) 1);
                ma3Var2.c = ((Boolean) obj).booleanValue();
                return ma3Var2;
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((ma3) create(bool, bz2Var)).invokeSuspend(chcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        x7b x7bVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        xz2 xz2Var = xz2.a;
        sa3 sa3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        wv5 c = sa3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == xz2Var) {
                            return xz2Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    i6f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = sa3Var.h(z4, this);
                    z3 = z4;
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        i6f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        x7bVar = new ac9(i, th);
                        z = z3;
                        return new e48(x7bVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    i6f.b(obj);
                    z3 = z6;
                }
                x7bVar = (x7b) obj;
                z = z3;
                return new e48(x7bVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    i6f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((lg4) sa3Var.j.getValue()).a(new ba3(3, (bz2) null), this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        i6f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new o83(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    i6f.b(obj);
                }
                if (z2) {
                    wv5 c2 = sa3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == xz2Var) {
                        return xz2Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new o83(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
