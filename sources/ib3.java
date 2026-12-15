// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ib3 extends spb implements ew4 {
    public jh9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jh9 d;
    public final /* synthetic */ jb3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(jh9 jh9Var, jb3 jb3Var, Object obj, boolean z, qz2 qz2Var) {
        super(2, qz2Var);
        this.d = jh9Var;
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

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        return ((ib3) create((nh4) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        nh4 nh4Var;
        jh9 jh9Var;
        byte b = this.b;
        Object obj2 = this.f;
        jb3 jb3Var = this.e;
        jh9 jh9Var2 = this.d;
        m03 m03Var = m03.a;
        if (b == 0) {
            q8f.b(obj);
            nh4 nh4Var2 = (nh4) this.c;
            ux5 c = jb3Var.c();
            this.c = nh4Var2;
            this.a = jh9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != m03Var) {
                nh4Var = nh4Var2;
                obj = a;
                jh9Var = jh9Var2;
            }
            return m03Var;
        }
        if (b != 1) {
            if (b != 2) {
                irb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q8f.b(obj);
            if (this.h) {
                jb3Var.h.W(new f93(obj2 != null ? obj2.hashCode() : 0, jh9Var2.a, obj2));
            }
            return fjc.a;
        }
        jh9Var = this.a;
        nh4Var = (nh4) this.c;
        q8f.b(obj);
        jh9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
