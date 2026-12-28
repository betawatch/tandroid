// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class na3 extends dob implements kx4 {
    public sg9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ sg9 d;
    public final /* synthetic */ oa3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(sg9 sg9Var, oa3 oa3Var, Object obj, boolean z, uy2 uy2Var) {
        super(2, uy2Var);
        this.d = sg9Var;
        this.e = oa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        na3 na3Var = new na3(this.d, this.e, this.f, this.h, uy2Var);
        na3Var.c = obj;
        return na3Var;
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        return ((na3) create((ji4) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ji4 ji4Var;
        sg9 sg9Var;
        byte b = this.b;
        Object obj2 = this.f;
        oa3 oa3Var = this.e;
        sg9 sg9Var2 = this.d;
        qz2 qz2Var = qz2.a;
        if (b == 0) {
            gwh.b(obj);
            ji4 ji4Var2 = (ji4) this.c;
            ny5 c = oa3Var.c();
            this.c = ji4Var2;
            this.a = sg9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != qz2Var) {
                ji4Var = ji4Var2;
                obj = a;
                sg9Var = sg9Var2;
            }
            return qz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gwh.b(obj);
            if (this.h) {
                oa3Var.h.G(new k83(obj2 != null ? obj2.hashCode() : 0, sg9Var2.a, obj2));
            }
            return j4f.a;
        }
        sg9Var = this.a;
        ji4Var = (ji4) this.c;
        gwh.b(obj);
        sg9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
