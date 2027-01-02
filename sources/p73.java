// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p73 extends sdb implements ns4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ w73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p73(w73 w73Var, iw2 iw2Var) {
        super(1, iw2Var);
        this.c = w73Var;
    }

    @Override // hh0
    public final iw2 create(iw2 iw2Var) {
        return new p73(this.c, iw2Var);
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        return ((p73) create((iw2) obj)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        jya jyaVar;
        byte b = this.b;
        w73 w73Var = this.c;
        dx2 dx2Var = dx2.a;
        try {
        } catch (Throwable th2) {
            ft5 c = w73Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != dx2Var) {
                obj = b2;
                th = th2;
            }
            return dx2Var;
        }
        if (b == 0) {
            d8i.b(obj);
            this.b = (byte) 1;
            obj = w73Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                d8i.b(obj);
                jyaVar = new d69(((Number) obj).intValue(), th);
                return new e18(jyaVar, Boolean.TRUE);
            }
            d8i.b(obj);
        }
        jyaVar = (jya) obj;
        return new e18(jyaVar, Boolean.TRUE);
    }
}
