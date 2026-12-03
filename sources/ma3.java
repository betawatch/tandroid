// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ma3 extends tlb implements zu4 {
    public wd9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ wd9 d;
    public final /* synthetic */ na3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma3(wd9 wd9Var, na3 na3Var, Object obj, boolean z, wy2 wy2Var) {
        super(2, wy2Var);
        this.d = wd9Var;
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

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        return ((ma3) create((hg4) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hg4 hg4Var;
        wd9 wd9Var;
        byte b = this.b;
        Object obj2 = this.f;
        na3 na3Var = this.e;
        wd9 wd9Var2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b == 0) {
            j4f.b(obj);
            hg4 hg4Var2 = (hg4) this.c;
            hv5 c = na3Var.c();
            this.c = hg4Var2;
            this.a = wd9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != sz2Var) {
                hg4Var = hg4Var2;
                obj = a;
                wd9Var = wd9Var2;
            }
            return sz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                jnb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j4f.b(obj);
            if (this.h) {
                na3Var.h.J(new j83(obj2 != null ? obj2.hashCode() : 0, wd9Var2.a, obj2));
            }
            return ffc.a;
        }
        wd9Var = this.a;
        hg4Var = (hg4) this.c;
        j4f.b(obj);
        wd9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
