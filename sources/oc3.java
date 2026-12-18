// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oc3 extends gyb implements l05 {
    public ko9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ko9 d;
    public final /* synthetic */ pc3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc3(ko9 ko9Var, pc3 pc3Var, Object obj, boolean z, v03 v03Var) {
        super(2, v03Var);
        this.d = ko9Var;
        this.e = pc3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        oc3 oc3Var = new oc3(this.d, this.e, this.f, this.h, v03Var);
        oc3Var.c = obj;
        return oc3Var;
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        return ((oc3) create((fl4) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        fl4 fl4Var;
        ko9 ko9Var;
        byte b = this.b;
        Object obj2 = this.f;
        pc3 pc3Var = this.e;
        ko9 ko9Var2 = this.d;
        r13 r13Var = r13.a;
        if (b == 0) {
            wjf.b(obj);
            fl4 fl4Var2 = (fl4) this.c;
            c36 c = pc3Var.c();
            this.c = fl4Var2;
            this.a = ko9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != r13Var) {
                fl4Var = fl4Var2;
                obj = a;
                ko9Var = ko9Var2;
            }
            return r13Var;
        }
        if (b != 1) {
            if (b != 2) {
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wjf.b(obj);
            if (this.h) {
                pc3Var.h.i0(new la3(obj2 != null ? obj2.hashCode() : 0, ko9Var2.a, obj2));
            }
            return fsc.a;
        }
        ko9Var = this.a;
        fl4Var = (fl4) this.c;
        wjf.b(obj);
        ko9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
