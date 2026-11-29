// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p93 extends yib implements ws4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ w93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p93(w93 w93Var, fy2 fy2Var) {
        super(1, fy2Var);
        this.c = w93Var;
    }

    @Override // qg0
    public final fy2 create(fy2 fy2Var) {
        return new p93(this.c, fy2Var);
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        return ((p93) create((fy2) obj)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        c3b c3bVar;
        byte b = this.b;
        w93 w93Var = this.c;
        bz2 bz2Var = bz2.a;
        try {
        } catch (Throwable th2) {
            it5 c = w93Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != bz2Var) {
                obj = b2;
                th = th2;
            }
            return bz2Var;
        }
        if (b == 0) {
            w0f.b(obj);
            this.b = (byte) 1;
            obj = w93Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                w0f.b(obj);
                c3bVar = new p79(((Number) obj).intValue(), th);
                return new a08(c3bVar, Boolean.TRUE);
            }
            w0f.b(obj);
        }
        c3bVar = (c3b) obj;
        return new a08(c3bVar, Boolean.TRUE);
    }
}
