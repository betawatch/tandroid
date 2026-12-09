// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qa3 extends lob implements fv4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ xa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa3(xa3 xa3Var, gz2 gz2Var) {
        super(1, gz2Var);
        this.c = xa3Var;
    }

    @Override // yg0
    public final gz2 create(gz2 gz2Var) {
        return new qa3(this.c, gz2Var);
    }

    @Override // fv4
    public final Object invoke(Object obj) {
        return ((qa3) create((gz2) obj)).invokeSuspend(whc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        t8b t8bVar;
        byte b = this.b;
        xa3 xa3Var = this.c;
        c03 c03Var = c03.a;
        try {
        } catch (Throwable th2) {
            ax5 c = xa3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != c03Var) {
                obj = b2;
                th = th2;
            }
            return c03Var;
        }
        if (b == 0) {
            f7f.b(obj);
            this.b = (byte) 1;
            obj = xa3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                f7f.b(obj);
                t8bVar = new fd9(((Number) obj).intValue(), th);
                return new m58(t8bVar, Boolean.TRUE);
            }
            f7f.b(obj);
        }
        t8bVar = (t8b) obj;
        return new m58(t8bVar, Boolean.TRUE);
    }
}
