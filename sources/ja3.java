// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ja3 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ pa3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja3(pa3 pa3Var, int i, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = pa3Var;
        this.e = i;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        int i = this.e;
        pa3 pa3Var = this.d;
        switch (b) {
            case 0:
                ja3 ja3Var = new ja3(pa3Var, i, wy2Var, (byte) 0);
                ja3Var.c = ((Boolean) obj).booleanValue();
                return ja3Var;
            default:
                ja3 ja3Var2 = new ja3(pa3Var, i, wy2Var, (byte) 1);
                ja3Var2.c = ((Boolean) obj).booleanValue();
                return ja3Var2;
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((ja3) create(bool, wy2Var)).invokeSuspend(a8fVar);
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
        gab gabVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        sz2 sz2Var = sz2.a;
        pa3 pa3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        oy5 c = pa3Var.c();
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
                    wzh.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = pa3Var.h(z4, this);
                    z3 = z4;
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        wzh.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        gabVar = new ef9(i, th);
                        z = z3;
                        return new e88(gabVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    wzh.b(obj);
                    z3 = z6;
                }
                gabVar = (gab) obj;
                z = z3;
                return new e88(gabVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    wzh.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((zh4) pa3Var.j.getValue()).a(new y93(3, (wy2) null), this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        wzh.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new l83(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    wzh.b(obj);
                }
                if (z2) {
                    oy5 c2 = pa3Var.c();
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
                return new l83(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
