// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q83 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ a93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q83(a93 a93Var, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = a93Var;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new q83(a93Var, hx2Var, (byte) 0);
            default:
                return new q83(a93Var, hx2Var, (byte) 1);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((q83) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r15 == r3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        if (r4.f(r14) != r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a9, code lost:
    
        if (r15.o(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        dy2 dy2Var = dy2.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                fgf fgfVar = fgf.a;
                if (b2 == 0) {
                    x7i.b(obj);
                    r7g r7gVar = a93Var.i;
                    this.b = (byte) 1;
                    Object h = ((cq2) r7gVar.b).h(this);
                    if (h != dy2Var) {
                        h = fgfVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            x7i.b(obj);
                            return fgfVar;
                        }
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                to4 d = a93Var.c().d();
                boolean z = d instanceof iv4;
                f21 f21Var = f21.b;
                to4 A = z ? ((iv4) d).A(0, f21Var) : new hj1(d, c44.a, 0, f21Var, (byte) 1);
                l83 l83Var = new l83(a93Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                b93 b93Var = a93Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        x7i.b(obj);
                        if (!(b93Var.j() instanceof bk4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return b93Var.j();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                x7i.b(obj);
                                return (i3b) obj;
                            }
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x7i.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = a93Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new t99(-1, th);
                }
        }
    }
}
