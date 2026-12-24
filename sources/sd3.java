// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sd3 extends i0c implements q15 {
    public dq9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ dq9 d;
    public final /* synthetic */ td3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd3(dq9 dq9Var, td3 td3Var, Object obj, boolean z, x13 x13Var) {
        super(2, x13Var);
        this.d = dq9Var;
        this.e = td3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        sd3 sd3Var = new sd3(this.d, this.e, this.f, this.h, x13Var);
        sd3Var.c = obj;
        return sd3Var;
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        return ((sd3) create((jm4) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        jm4 jm4Var;
        dq9 dq9Var;
        byte b = this.b;
        Object obj2 = this.f;
        td3 td3Var = this.e;
        dq9 dq9Var2 = this.d;
        t23 t23Var = t23.a;
        if (b == 0) {
            jmf.b(obj);
            jm4 jm4Var2 = (jm4) this.c;
            j46 c = td3Var.c();
            this.c = jm4Var2;
            this.a = dq9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != t23Var) {
                jm4Var = jm4Var2;
                obj = a;
                dq9Var = dq9Var2;
            }
            return t23Var;
        }
        if (b != 1) {
            if (b != 2) {
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jmf.b(obj);
            if (this.h) {
                td3Var.h.h0(new pb3(obj2 != null ? obj2.hashCode() : 0, dq9Var2.a, obj2));
            }
            return nuc.a;
        }
        dq9Var = this.a;
        jm4Var = (jm4) this.c;
        jmf.b(obj);
        dq9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
