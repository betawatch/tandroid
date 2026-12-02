// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ma3 extends ulb implements av4 {
    public xd9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xd9 d;
    public final /* synthetic */ na3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma3(xd9 xd9Var, na3 na3Var, Object obj, boolean z, wy2 wy2Var) {
        super(2, wy2Var);
        this.d = xd9Var;
        this.e = na3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        ma3 ma3Var = new ma3(this.d, this.e, this.f, this.h, wy2Var);
        ma3Var.c = obj;
        return ma3Var;
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        return ((ma3) create((ig4) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ig4 ig4Var;
        xd9 xd9Var;
        byte b = this.b;
        Object obj2 = this.f;
        na3 na3Var = this.e;
        xd9 xd9Var2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b == 0) {
            k4f.b(obj);
            ig4 ig4Var2 = (ig4) this.c;
            iv5 c = na3Var.c();
            this.c = ig4Var2;
            this.a = xd9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != sz2Var) {
                ig4Var = ig4Var2;
                obj = a;
                xd9Var = xd9Var2;
            }
            return sz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k4f.b(obj);
            if (this.h) {
                na3Var.h.J(new j83(obj2 != null ? obj2.hashCode() : 0, xd9Var2.a, obj2));
            }
            return gfc.a;
        }
        xd9Var = this.a;
        ig4Var = (ig4) this.c;
        k4f.b(obj);
        xd9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
