// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ib3 extends dqb implements hw4 {
    public nh9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ nh9 d;
    public final /* synthetic */ jb3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(nh9 nh9Var, jb3 jb3Var, Object obj, boolean z, qz2 qz2Var) {
        super(2, qz2Var);
        this.d = nh9Var;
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

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        return ((ib3) create((qh4) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        qh4 qh4Var;
        nh9 nh9Var;
        byte b = this.b;
        Object obj2 = this.f;
        jb3 jb3Var = this.e;
        nh9 nh9Var2 = this.d;
        m03 m03Var = m03.a;
        if (b == 0) {
            c9f.b(obj);
            qh4 qh4Var2 = (qh4) this.c;
            xx5 c = jb3Var.c();
            this.c = qh4Var2;
            this.a = nh9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != m03Var) {
                qh4Var = qh4Var2;
                obj = a;
                nh9Var = nh9Var2;
            }
            return m03Var;
        }
        if (b != 1) {
            if (b != 2) {
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c9f.b(obj);
            if (this.h) {
                jb3Var.h.W(new f93(obj2 != null ? obj2.hashCode() : 0, nh9Var2.a, obj2));
            }
            return ojc.a;
        }
        nh9Var = this.a;
        qh4Var = (qh4) this.c;
        c9f.b(obj);
        nh9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
