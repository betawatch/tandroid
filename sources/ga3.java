// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ga3 extends tlb implements lu4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ na3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga3(na3 na3Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = na3Var;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        return new ga3(this.c, wy2Var);
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        return ((ga3) create((wy2) obj)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        z5b z5bVar;
        byte b = this.b;
        na3 na3Var = this.c;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Throwable th2) {
            hv5 c = na3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != sz2Var) {
                obj = b2;
                th = th2;
            }
            return sz2Var;
        }
        if (b == 0) {
            j4f.b(obj);
            this.b = (byte) 1;
            obj = na3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                j4f.b(obj);
                z5bVar = new ia9(((Number) obj).intValue(), th);
                return new p28(z5bVar, Boolean.TRUE);
            }
            j4f.b(obj);
        }
        z5bVar = (z5b) obj;
        return new p28(z5bVar, Boolean.TRUE);
    }
}
