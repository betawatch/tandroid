// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class na3 extends ulb implements bv4 {
    public xd9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xd9 d;
    public final /* synthetic */ oa3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(xd9 xd9Var, oa3 oa3Var, Object obj, boolean z, xy2 xy2Var) {
        super(2, xy2Var);
        this.d = xd9Var;
        this.e = oa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        na3 na3Var = new na3(this.d, this.e, this.f, this.h, xy2Var);
        na3Var.c = obj;
        return na3Var;
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        return ((na3) create((jg4) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        jg4 jg4Var;
        xd9 xd9Var;
        byte b = this.b;
        Object obj2 = this.f;
        oa3 oa3Var = this.e;
        xd9 xd9Var2 = this.d;
        tz2 tz2Var = tz2.a;
        if (b == 0) {
            j4f.b(obj);
            jg4 jg4Var2 = (jg4) this.c;
            jv5 c = oa3Var.c();
            this.c = jg4Var2;
            this.a = xd9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != tz2Var) {
                jg4Var = jg4Var2;
                obj = a;
                xd9Var = xd9Var2;
            }
            return tz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j4f.b(obj);
            if (this.h) {
                oa3Var.h.J(new k83(obj2 != null ? obj2.hashCode() : 0, xd9Var2.a, obj2));
            }
            return gfc.a;
        }
        xd9Var = this.a;
        jg4Var = (jg4) this.c;
        j4f.b(obj);
        xd9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
