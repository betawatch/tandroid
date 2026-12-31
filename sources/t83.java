// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t83 extends ajb implements hu4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ a93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t83(a93 a93Var, hx2 hx2Var) {
        super(1, hx2Var);
        this.c = a93Var;
    }

    @Override // ih0
    public final hx2 create(hx2 hx2Var) {
        return new t83(this.c, hx2Var);
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        return ((t83) create((hx2) obj)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        i3b i3bVar;
        byte b = this.b;
        a93 a93Var = this.c;
        dy2 dy2Var = dy2.a;
        try {
        } catch (Throwable th2) {
            ev5 c = a93Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != dy2Var) {
                obj = b2;
                th = th2;
            }
            return dy2Var;
        }
        if (b == 0) {
            x7i.b(obj);
            this.b = (byte) 1;
            obj = a93Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                x7i.b(obj);
                i3bVar = new t99(((Number) obj).intValue(), th);
                return new u38(i3bVar, Boolean.TRUE);
            }
            x7i.b(obj);
        }
        i3bVar = (i3b) obj;
        return new u38(i3bVar, Boolean.TRUE);
    }
}
