// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class db3 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ jb3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db3(jb3 jb3Var, int i, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = jb3Var;
        this.e = i;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        int i = this.e;
        jb3 jb3Var = this.d;
        switch (b) {
            case 0:
                db3 db3Var = new db3(jb3Var, i, qz2Var, (byte) 0);
                db3Var.c = ((Boolean) obj).booleanValue();
                return db3Var;
            default:
                db3 db3Var2 = new db3(jb3Var, i, qz2Var, (byte) 1);
                db3Var2.c = ((Boolean) obj).booleanValue();
                return db3Var2;
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((db3) create(bool, qz2Var)).invokeSuspend(ojcVar);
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
        fab fabVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        m03 m03Var = m03.a;
        jb3 jb3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        xx5 c = jb3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == m03Var) {
                            return m03Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    c9f.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = jb3Var.h(z4, this);
                    z3 = z4;
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        c9f.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        fabVar = new ce9(i, th);
                        z = z3;
                        return new g68(fabVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    c9f.b(obj);
                    z3 = z6;
                }
                fabVar = (fab) obj;
                z = z3;
                return new g68(fabVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    c9f.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((fh4) jb3Var.j.getValue()).a(new sa3(3, (qz2) null), this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        c9f.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new f93(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    c9f.b(obj);
                }
                if (z2) {
                    xx5 c2 = jb3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == m03Var) {
                        return m03Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new f93(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
