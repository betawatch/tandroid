// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kd3 extends bzb implements a15 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ rd3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd3(rd3 rd3Var, v13 v13Var) {
        super(1, v13Var);
        this.c = rd3Var;
    }

    @Override // ki0
    public final v13 create(v13 v13Var) {
        return new kd3(this.c, v13Var);
    }

    @Override // a15
    public final Object invoke(Object obj) {
        return ((kd3) create((v13) obj)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        zib zibVar;
        byte b = this.b;
        rd3 rd3Var = this.c;
        r23 r23Var = r23.a;
        try {
        } catch (Throwable th2) {
            g46 c = rd3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != r23Var) {
                obj = b2;
                th = th2;
            }
            return r23Var;
        }
        if (b == 0) {
            blf.b(obj);
            this.b = (byte) 1;
            obj = rd3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                blf.b(obj);
                zibVar = new tl9(((Number) obj).intValue(), th);
                return new ld8(zibVar, Boolean.TRUE);
            }
            blf.b(obj);
        }
        zibVar = (zib) obj;
        return new ld8(zibVar, Boolean.TRUE);
    }
}
