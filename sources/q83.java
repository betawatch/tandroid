// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class q83 extends oib implements rs4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ x83 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q83(x83 x83Var, ix2 ix2Var) {
        super(1, ix2Var);
        this.c = x83Var;
    }

    @Override // qf0
    public final ix2 create(ix2 ix2Var) {
        return new q83(this.c, ix2Var);
    }

    @Override // rs4
    public final Object invoke(Object obj) {
        return ((q83) create((ix2) obj)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        w2b w2bVar;
        byte b = this.b;
        x83 x83Var = this.c;
        ey2 ey2Var = ey2.a;
        try {
        } catch (Throwable th2) {
            ns5 c = x83Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != ey2Var) {
                obj = b2;
                th = th2;
            }
            return ey2Var;
        }
        if (b == 0) {
            k0f.b(obj);
            this.b = (byte) 1;
            obj = x83Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                k0f.b(obj);
                w2bVar = new i79(((Number) obj).intValue(), th);
                return new oz7(w2bVar, Boolean.TRUE);
            }
            k0f.b(obj);
        }
        w2bVar = (w2b) obj;
        return new oz7(w2bVar, Boolean.TRUE);
    }
}
