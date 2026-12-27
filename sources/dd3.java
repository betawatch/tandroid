// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dd3 extends uyb implements v05 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ kd3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd3(kd3 kd3Var, o13 o13Var) {
        super(1, o13Var);
        this.c = kd3Var;
    }

    @Override // hi0
    public final o13 create(o13 o13Var) {
        return new dd3(this.c, o13Var);
    }

    @Override // v05
    public final Object invoke(Object obj) {
        return ((dd3) create((o13) obj)).invokeSuspend(fce.a);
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
        sib sibVar;
        byte b = this.b;
        kd3 kd3Var = this.c;
        k23 k23Var = k23.a;
        try {
        } catch (Throwable th2) {
            z36 c = kd3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != k23Var) {
                obj = b2;
                th = th2;
            }
            return k23Var;
        }
        if (b == 0) {
            c4h.b(obj);
            this.b = (byte) 1;
            obj = kd3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                c4h.b(obj);
                sibVar = new ol9(((Number) obj).intValue(), th);
                return new gd8(sibVar, Boolean.TRUE);
            }
            c4h.b(obj);
        }
        sibVar = (sib) obj;
        return new gd8(sibVar, Boolean.TRUE);
    }
}
