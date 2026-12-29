// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oa3 extends lqb implements lx4 {
    public ki9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ki9 d;
    public final /* synthetic */ pa3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa3(ki9 ki9Var, pa3 pa3Var, Object obj, boolean z, wy2 wy2Var) {
        super(2, wy2Var);
        this.d = ki9Var;
        this.e = pa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        oa3 oa3Var = new oa3(this.d, this.e, this.f, this.h, wy2Var);
        oa3Var.c = obj;
        return oa3Var;
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        return ((oa3) create((ki4) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ki4 ki4Var;
        ki9 ki9Var;
        byte b = this.b;
        Object obj2 = this.f;
        pa3 pa3Var = this.e;
        ki9 ki9Var2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b == 0) {
            wzh.b(obj);
            ki4 ki4Var2 = (ki4) this.c;
            oy5 c = pa3Var.c();
            this.c = ki4Var2;
            this.a = ki9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != sz2Var) {
                ki4Var = ki4Var2;
                obj = a;
                ki9Var = ki9Var2;
            }
            return sz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wzh.b(obj);
            if (this.h) {
                pa3Var.h.G(new l83(obj2 != null ? obj2.hashCode() : 0, ki9Var2.a, obj2));
            }
            return a8f.a;
        }
        ki9Var = this.a;
        ki4Var = (ki4) this.c;
        wzh.b(obj);
        ki9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
