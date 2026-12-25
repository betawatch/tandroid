// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qd3 extends bzb implements o15 {
    public dp9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ dp9 d;
    public final /* synthetic */ rd3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd3(dp9 dp9Var, rd3 rd3Var, Object obj, boolean z, v13 v13Var) {
        super(2, v13Var);
        this.d = dp9Var;
        this.e = rd3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        qd3 qd3Var = new qd3(this.d, this.e, this.f, this.h, v13Var);
        qd3Var.c = obj;
        return qd3Var;
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        return ((qd3) create((hm4) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hm4 hm4Var;
        dp9 dp9Var;
        byte b = this.b;
        Object obj2 = this.f;
        rd3 rd3Var = this.e;
        dp9 dp9Var2 = this.d;
        r23 r23Var = r23.a;
        if (b == 0) {
            blf.b(obj);
            hm4 hm4Var2 = (hm4) this.c;
            g46 c = rd3Var.c();
            this.c = hm4Var2;
            this.a = dp9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != r23Var) {
                hm4Var = hm4Var2;
                obj = a;
                dp9Var = dp9Var2;
            }
            return r23Var;
        }
        if (b != 1) {
            if (b != 2) {
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            blf.b(obj);
            if (this.h) {
                rd3Var.h.h0(new nb3(obj2 != null ? obj2.hashCode() : 0, dp9Var2.a, obj2));
            }
            return etc.a;
        }
        dp9Var = this.a;
        hm4Var = (hm4) this.c;
        blf.b(obj);
        dp9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
