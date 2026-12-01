// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class t93 extends alb implements hu4 {
    public gd9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ gd9 d;
    public final /* synthetic */ u93 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t93(gd9 gd9Var, u93 u93Var, Object obj, boolean z, dy2 dy2Var) {
        super(2, dy2Var);
        this.d = gd9Var;
        this.e = u93Var;
        this.f = obj;
        this.h = z;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        t93 t93Var = new t93(this.d, this.e, this.f, this.h, dy2Var);
        t93Var.c = obj;
        return t93Var;
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        return ((t93) create((nf4) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        nf4 nf4Var;
        gd9 gd9Var;
        byte b = this.b;
        Object obj2 = this.f;
        u93 u93Var = this.e;
        gd9 gd9Var2 = this.d;
        zy2 zy2Var = zy2.a;
        if (b == 0) {
            l3f.b(obj);
            nf4 nf4Var2 = (nf4) this.c;
            ou5 c = u93Var.c();
            this.c = nf4Var2;
            this.a = gd9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != zy2Var) {
                nf4Var = nf4Var2;
                obj = a;
                gd9Var = gd9Var2;
            }
            return zy2Var;
        }
        if (b != 1) {
            if (b != 2) {
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l3f.b(obj);
            if (this.h) {
                u93Var.h.F(new q73(obj2 != null ? obj2.hashCode() : 0, gd9Var2.a, obj2));
            }
            return jec.a;
        }
        gd9Var = this.a;
        nf4Var = (nf4) this.c;
        l3f.b(obj);
        gd9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
