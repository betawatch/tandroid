// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ib3 extends zpb implements gw4 {
    public mh9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ mh9 d;
    public final /* synthetic */ jb3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(mh9 mh9Var, jb3 jb3Var, Object obj, boolean z, qz2 qz2Var) {
        super(2, qz2Var);
        this.d = mh9Var;
        this.e = jb3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        ib3 ib3Var = new ib3(this.d, this.e, this.f, this.h, qz2Var);
        ib3Var.c = obj;
        return ib3Var;
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        return ((ib3) create((ph4) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ph4 ph4Var;
        mh9 mh9Var;
        byte b = this.b;
        Object obj2 = this.f;
        jb3 jb3Var = this.e;
        mh9 mh9Var2 = this.d;
        m03 m03Var = m03.a;
        if (b == 0) {
            a9f.b(obj);
            ph4 ph4Var2 = (ph4) this.c;
            wx5 c = jb3Var.c();
            this.c = ph4Var2;
            this.a = mh9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != m03Var) {
                ph4Var = ph4Var2;
                obj = a;
                mh9Var = mh9Var2;
            }
            return m03Var;
        }
        if (b != 1) {
            if (b != 2) {
                prb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            a9f.b(obj);
            if (this.h) {
                jb3Var.h.W(new f93(obj2 != null ? obj2.hashCode() : 0, mh9Var2.a, obj2));
            }
            return mjc.a;
        }
        mh9Var = this.a;
        ph4Var = (ph4) this.c;
        a9f.b(obj);
        mh9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
