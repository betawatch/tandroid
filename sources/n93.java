// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n93 extends alb implements tt4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ u93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n93(u93 u93Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.c = u93Var;
    }

    @Override // ag0
    public final dy2 create(dy2 dy2Var) {
        return new n93(this.c, dy2Var);
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        return ((n93) create((dy2) obj)).invokeSuspend(jec.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        g5b g5bVar;
        byte b = this.b;
        u93 u93Var = this.c;
        zy2 zy2Var = zy2.a;
        try {
        } catch (Throwable th2) {
            ou5 c = u93Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != zy2Var) {
                obj = b2;
                th = th2;
            }
            return zy2Var;
        }
        if (b == 0) {
            l3f.b(obj);
            this.b = (byte) 1;
            obj = u93Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                l3f.b(obj);
                g5bVar = new q99(((Number) obj).intValue(), th);
                return new z18(g5bVar, Boolean.TRUE);
            }
            l3f.b(obj);
        }
        g5bVar = (g5b) obj;
        return new z18(g5bVar, Boolean.TRUE);
    }
}
