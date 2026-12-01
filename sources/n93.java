// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class n93 extends blb implements st4 {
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

    @Override // st4
    public final Object invoke(Object obj) {
        return ((n93) create((dy2) obj)).invokeSuspend(lec.a);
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
        h5b h5bVar;
        byte b = this.b;
        u93 u93Var = this.c;
        zy2 zy2Var = zy2.a;
        try {
        } catch (Throwable th2) {
            nu5 c = u93Var.c();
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
            m3f.b(obj);
            this.b = (byte) 1;
            obj = u93Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                m3f.b(obj);
                h5bVar = new s99(((Number) obj).intValue(), th);
                return new a28(h5bVar, Boolean.TRUE);
            }
            m3f.b(obj);
        }
        h5bVar = (h5b) obj;
        return new a28(h5bVar, Boolean.TRUE);
    }
}
