// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ed3 extends b0c implements w05 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ ld3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed3(ld3 ld3Var, p13 p13Var) {
        super(1, p13Var);
        this.c = ld3Var;
    }

    @Override // hi0
    public final p13 create(p13 p13Var) {
        return new ed3(this.c, p13Var);
    }

    @Override // w05
    public final Object invoke(Object obj) {
        return ((ed3) create((p13) obj)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        rjb rjbVar;
        byte b = this.b;
        ld3 ld3Var = this.c;
        l23 l23Var = l23.a;
        try {
        } catch (Throwable th2) {
            b46 c = ld3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != l23Var) {
                obj = b2;
                th = th2;
            }
            return l23Var;
        }
        if (b == 0) {
            q5h.b(obj);
            this.b = (byte) 1;
            obj = ld3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                q5h.b(obj);
                rjbVar = new nm9(((Number) obj).intValue(), th);
                return new ge8(rjbVar, Boolean.TRUE);
            }
            q5h.b(obj);
        }
        rjbVar = (rjb) obj;
        return new ge8(rjbVar, Boolean.TRUE);
    }
}
