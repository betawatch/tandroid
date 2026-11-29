// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class m93 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ w93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m93(w93 w93Var, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = w93Var;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        w93 w93Var = this.c;
        switch (b) {
            case 0:
                return new m93(w93Var, fy2Var, (byte) 0);
            default:
                return new m93(w93Var, fy2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((m93) create(az2Var, fy2Var)).invokeSuspend(iccVar);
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
    
        if (r15.j(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        bz2 bz2Var = bz2.a;
        w93 w93Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                icc iccVar = icc.a;
                if (b2 == 0) {
                    w0f.b(obj);
                    nba nbaVar = w93Var.i;
                    this.b = (byte) 1;
                    Object h = ((br2) nbaVar.b).h(this);
                    if (h != bz2Var) {
                        h = iccVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            w0f.b(obj);
                            return iccVar;
                        }
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                pn4 d = w93Var.c().d();
                boolean z = d instanceof xt4;
                x11 x11Var = x11.b;
                pn4 D = z ? ((xt4) d).D(0, x11Var) : new jj1(d, z34.a, 0, x11Var, (byte) 1);
                h93 h93Var = new h93(w93Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                rk6 rk6Var = w93Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        w0f.b(obj);
                        if (!(rk6Var.p() instanceof yi4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return rk6Var.p();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                w0f.b(obj);
                                return (c3b) obj;
                            }
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w0f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = w93Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new p79(-1, th);
                }
        }
    }
}
