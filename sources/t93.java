// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class t93 extends blb implements gu4 {
    public hd9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ hd9 d;
    public final /* synthetic */ u93 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t93(hd9 hd9Var, u93 u93Var, Object obj, boolean z, dy2 dy2Var) {
        super(2, dy2Var);
        this.d = hd9Var;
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

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        return ((t93) create((mf4) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        mf4 mf4Var;
        hd9 hd9Var;
        byte b = this.b;
        Object obj2 = this.f;
        u93 u93Var = this.e;
        hd9 hd9Var2 = this.d;
        zy2 zy2Var = zy2.a;
        if (b == 0) {
            m3f.b(obj);
            mf4 mf4Var2 = (mf4) this.c;
            nu5 c = u93Var.c();
            this.c = mf4Var2;
            this.a = hd9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != zy2Var) {
                mf4Var = mf4Var2;
                obj = a;
                hd9Var = hd9Var2;
            }
            return zy2Var;
        }
        if (b != 1) {
            if (b != 2) {
                rmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m3f.b(obj);
            if (this.h) {
                u93Var.h.F(new q73(obj2 != null ? obj2.hashCode() : 0, hd9Var2.a, obj2));
            }
            return lec.a;
        }
        hd9Var = this.a;
        mf4Var = (mf4) this.c;
        m3f.b(obj);
        hd9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
