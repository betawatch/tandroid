// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ra3 extends pnb implements ov4 {
    public mf9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ mf9 d;
    public final /* synthetic */ sa3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra3(mf9 mf9Var, sa3 sa3Var, Object obj, boolean z, bz2 bz2Var) {
        super(2, bz2Var);
        this.d = mf9Var;
        this.e = sa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        ra3 ra3Var = new ra3(this.d, this.e, this.f, this.h, bz2Var);
        ra3Var.c = obj;
        return ra3Var;
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        return ((ra3) create((wg4) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        wg4 wg4Var;
        mf9 mf9Var;
        byte b = this.b;
        Object obj2 = this.f;
        sa3 sa3Var = this.e;
        mf9 mf9Var2 = this.d;
        xz2 xz2Var = xz2.a;
        if (b == 0) {
            i6f.b(obj);
            wg4 wg4Var2 = (wg4) this.c;
            wv5 c = sa3Var.c();
            this.c = wg4Var2;
            this.a = mf9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != xz2Var) {
                wg4Var = wg4Var2;
                obj = a;
                mf9Var = mf9Var2;
            }
            return xz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i6f.b(obj);
            if (this.h) {
                sa3Var.h.K(new o83(obj2 != null ? obj2.hashCode() : 0, mf9Var2.a, obj2));
            }
            return chc.a;
        }
        mf9Var = this.a;
        wg4Var = (wg4) this.c;
        i6f.b(obj);
        mf9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
