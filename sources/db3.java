// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class db3 extends lsb implements ow4 {
    public kj9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ kj9 d;
    public final /* synthetic */ eb3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db3(kj9 kj9Var, eb3 eb3Var, Object obj, boolean z, nz2 nz2Var) {
        super(2, nz2Var);
        this.d = kj9Var;
        this.e = eb3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        db3 db3Var = new db3(this.d, this.e, this.f, this.h, nz2Var);
        db3Var.c = obj;
        return db3Var;
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        return ((db3) create((nh4) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        nh4 nh4Var;
        kj9 kj9Var;
        byte b = this.b;
        Object obj2 = this.f;
        eb3 eb3Var = this.e;
        kj9 kj9Var2 = this.d;
        j03 j03Var = j03.a;
        if (b == 0) {
            icf.b(obj);
            nh4 nh4Var2 = (nh4) this.c;
            ky5 c = eb3Var.c();
            this.c = nh4Var2;
            this.a = kj9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != j03Var) {
                nh4Var = nh4Var2;
                obj = a;
                kj9Var = kj9Var2;
            }
            return j03Var;
        }
        if (b != 1) {
            if (b != 2) {
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            icf.b(obj);
            if (this.h) {
                eb3Var.h.W(new a93(obj2 != null ? obj2.hashCode() : 0, kj9Var2.a, obj2));
            }
            return emc.a;
        }
        kj9Var = this.a;
        nh4Var = (nh4) this.c;
        icf.b(obj);
        kj9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
