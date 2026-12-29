// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ia3 extends lqb implements xw4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ pa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia3(pa3 pa3Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = pa3Var;
    }

    @Override // oh0
    public final wy2 create(wy2 wy2Var) {
        return new ia3(this.c, wy2Var);
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        return ((ia3) create((wy2) obj)).invokeSuspend(a8f.a);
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
        gab gabVar;
        byte b = this.b;
        pa3 pa3Var = this.c;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Throwable th2) {
            oy5 c = pa3Var.c();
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
            wzh.b(obj);
            this.b = (byte) 1;
            obj = pa3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                wzh.b(obj);
                gabVar = new ef9(((Number) obj).intValue(), th);
                return new e88(gabVar, Boolean.TRUE);
            }
            wzh.b(obj);
        }
        gabVar = (gab) obj;
        return new e88(gabVar, Boolean.TRUE);
    }
}
