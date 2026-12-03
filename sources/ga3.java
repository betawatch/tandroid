// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ga3 extends ulb implements mu4 {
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

    @Override // mu4
    public final Object invoke(Object obj) {
        return ((ga3) create((wy2) obj)).invokeSuspend(gfc.a);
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
        a6b a6bVar;
        byte b = this.b;
        na3 na3Var = this.c;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Throwable th2) {
            iv5 c = na3Var.c();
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
            k4f.b(obj);
            this.b = (byte) 1;
            obj = na3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                k4f.b(obj);
                a6bVar = new ja9(((Number) obj).intValue(), th);
                return new q28(a6bVar, Boolean.TRUE);
            }
            k4f.b(obj);
        }
        a6bVar = (a6b) obj;
        return new q28(a6bVar, Boolean.TRUE);
    }
}
