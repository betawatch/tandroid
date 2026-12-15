// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ib3 extends fqb implements jw4 {
    public ph9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ph9 d;
    public final /* synthetic */ jb3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(ph9 ph9Var, jb3 jb3Var, Object obj, boolean z, qz2 qz2Var) {
        super(2, qz2Var);
        this.d = ph9Var;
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

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        return ((ib3) create((qh4) obj, (qz2) obj2)).invokeSuspend(qjc.a);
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
        ph9 ph9Var;
        byte b = this.b;
        Object obj2 = this.f;
        jb3 jb3Var = this.e;
        ph9 ph9Var2 = this.d;
        m03 m03Var = m03.a;
        if (b == 0) {
            e9f.b(obj);
            qh4 qh4Var2 = (qh4) this.c;
            zx5 c = jb3Var.c();
            this.c = qh4Var2;
            this.a = ph9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != m03Var) {
                qh4Var = qh4Var2;
                obj = a;
                ph9Var = ph9Var2;
            }
            return m03Var;
        }
        if (b != 1) {
            if (b != 2) {
                vrb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e9f.b(obj);
            if (this.h) {
                jb3Var.h.W(new f93(obj2 != null ? obj2.hashCode() : 0, ph9Var2.a, obj2));
            }
            return qjc.a;
        }
        ph9Var = this.a;
        qh4Var = (qh4) this.c;
        e9f.b(obj);
        ph9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
