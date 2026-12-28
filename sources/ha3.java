// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ha3 extends dob implements ww4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ oa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha3(oa3 oa3Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.c = oa3Var;
    }

    @Override // oh0
    public final uy2 create(uy2 uy2Var) {
        return new ha3(this.c, uy2Var);
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        return ((ha3) create((uy2) obj)).invokeSuspend(j4f.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        n8b n8bVar;
        byte b = this.b;
        oa3 oa3Var = this.c;
        qz2 qz2Var = qz2.a;
        try {
        } catch (Throwable th2) {
            ny5 c = oa3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != qz2Var) {
                obj = b2;
                th = th2;
            }
            return qz2Var;
        }
        if (b == 0) {
            gwh.b(obj);
            this.b = (byte) 1;
            obj = oa3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                gwh.b(obj);
                n8bVar = new md9(((Number) obj).intValue(), th);
                return new m68(n8bVar, Boolean.TRUE);
            }
            gwh.b(obj);
        }
        n8bVar = (n8b) obj;
        return new m68(n8bVar, Boolean.TRUE);
    }
}
