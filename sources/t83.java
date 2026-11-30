// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t83 extends vjb implements ws4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ a93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t83(a93 a93Var, kx2 kx2Var) {
        super(1, kx2Var);
        this.c = a93Var;
    }

    @Override // qf0
    public final kx2 create(kx2 kx2Var) {
        return new t83(this.c, kx2Var);
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        return ((t83) create((kx2) obj)).invokeSuspend(edc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        c4b c4bVar;
        byte b = this.b;
        a93 a93Var = this.c;
        gy2 gy2Var = gy2.a;
        try {
        } catch (Throwable th2) {
            qt5 c = a93Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != gy2Var) {
                obj = b2;
                th = th2;
            }
            return gy2Var;
        }
        if (b == 0) {
            e2f.b(obj);
            this.b = (byte) 1;
            obj = a93Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                e2f.b(obj);
                c4bVar = new o89(((Number) obj).intValue(), th);
                return new v08(c4bVar, Boolean.TRUE);
            }
            e2f.b(obj);
        }
        c4bVar = (c4b) obj;
        return new v08(c4bVar, Boolean.TRUE);
    }
}
