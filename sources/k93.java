// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k93 extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ u93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k93(u93 u93Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = u93Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                return new k93(u93Var, dy2Var, (byte) 0);
            default:
                return new k93(u93Var, dy2Var, (byte) 1);
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((k93) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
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
    
        if (r15.k(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        zy2 zy2Var = zy2.a;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                jec jecVar = jec.a;
                if (b2 == 0) {
                    l3f.b(obj);
                    rda rdaVar = u93Var.i;
                    this.b = (byte) 1;
                    Object h = ((yq2) rdaVar.b).h(this);
                    if (h != zy2Var) {
                        h = jecVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            l3f.b(obj);
                            return jecVar;
                        }
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l3f.b(obj);
                }
                mo4 d = u93Var.c().d();
                boolean z = d instanceof uu4;
                j11 j11Var = j11.b;
                mo4 D = z ? ((uu4) d).D(0, j11Var) : new xi1(d, d44.a, 0, j11Var, (byte) 1);
                f93 f93Var = new f93(u93Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                tr9 tr9Var = u93Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        l3f.b(obj);
                        if (!(tr9Var.v() instanceof tj4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return tr9Var.v();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                l3f.b(obj);
                                return (g5b) obj;
                            }
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l3f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = u93Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new q99(-1, th);
                }
        }
    }
}
