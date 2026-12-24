// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class md3 extends i0c implements c15 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ td3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md3(td3 td3Var, x13 x13Var) {
        super(1, x13Var);
        this.c = td3Var;
    }

    @Override // ki0
    public final x13 create(x13 x13Var) {
        return new md3(this.c, x13Var);
    }

    @Override // c15
    public final Object invoke(Object obj) {
        return ((md3) create((x13) obj)).invokeSuspend(nuc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        yjb yjbVar;
        byte b = this.b;
        td3 td3Var = this.c;
        t23 t23Var = t23.a;
        try {
        } catch (Throwable th2) {
            j46 c = td3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != t23Var) {
                obj = b2;
                th = th2;
            }
            return t23Var;
        }
        if (b == 0) {
            jmf.b(obj);
            this.b = (byte) 1;
            obj = td3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                jmf.b(obj);
                yjbVar = new tm9(((Number) obj).intValue(), th);
                return new le8(yjbVar, Boolean.TRUE);
            }
            jmf.b(obj);
        }
        yjbVar = (yjb) obj;
        return new le8(yjbVar, Boolean.TRUE);
    }
}
