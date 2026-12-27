// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ed3 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ kd3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ed3(kd3 kd3Var, int i, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.d = kd3Var;
        this.e = i;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        int i = this.e;
        kd3 kd3Var = this.d;
        switch (b) {
            case 0:
                ed3 ed3Var = new ed3(kd3Var, i, o13Var, (byte) 0);
                ed3Var.c = ((Boolean) obj).booleanValue();
                return ed3Var;
            default:
                ed3 ed3Var2 = new ed3(kd3Var, i, o13Var, (byte) 1);
                ed3Var2.c = ((Boolean) obj).booleanValue();
                return ed3Var2;
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((ed3) create(bool, o13Var)).invokeSuspend(fceVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        sib sibVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        k23 k23Var = k23.a;
        kd3 kd3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        z36 c = kd3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == k23Var) {
                            return k23Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    c4h.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = kd3Var.h(z4, this);
                    z3 = z4;
                    if (obj == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        c4h.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        sibVar = new ol9(i, th);
                        z = z3;
                        return new gd8(sibVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    c4h.b(obj);
                    z3 = z6;
                }
                sibVar = (sib) obj;
                z = z3;
                return new gd8(sibVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    c4h.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((ql4) kd3Var.j.getValue()).a(new tc3(3, (o13) null), this);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        c4h.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new gb3(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    c4h.b(obj);
                }
                if (z2) {
                    z36 c2 = kd3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == k23Var) {
                        return k23Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new gb3(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
