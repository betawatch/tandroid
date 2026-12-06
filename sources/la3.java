// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class la3 extends pnb implements av4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ sa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la3(sa3 sa3Var, bz2 bz2Var) {
        super(1, bz2Var);
        this.c = sa3Var;
    }

    @Override // tg0
    public final bz2 create(bz2 bz2Var) {
        return new la3(this.c, bz2Var);
    }

    @Override // av4
    public final Object invoke(Object obj) {
        return ((la3) create((bz2) obj)).invokeSuspend(chc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        x7b x7bVar;
        byte b = this.b;
        sa3 sa3Var = this.c;
        xz2 xz2Var = xz2.a;
        try {
        } catch (Throwable th2) {
            wv5 c = sa3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != xz2Var) {
                obj = b2;
                th = th2;
            }
            return xz2Var;
        }
        if (b == 0) {
            i6f.b(obj);
            this.b = (byte) 1;
            obj = sa3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                i6f.b(obj);
                x7bVar = new ac9(((Number) obj).intValue(), th);
                return new e48(x7bVar, Boolean.TRUE);
            }
            i6f.b(obj);
        }
        x7bVar = (x7b) obj;
        return new e48(x7bVar, Boolean.TRUE);
    }
}
