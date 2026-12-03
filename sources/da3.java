// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class da3 extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ na3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da3(na3 na3Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = na3Var;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                return new da3(na3Var, wy2Var, (byte) 0);
            default:
                return new da3(na3Var, wy2Var, (byte) 1);
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((da3) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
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
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        sz2 sz2Var = sz2.a;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                gfc gfcVar = gfc.a;
                if (b2 == 0) {
                    k4f.b(obj);
                    hea heaVar = na3Var.i;
                    this.b = (byte) 1;
                    Object h = ((lr2) heaVar.b).h(this);
                    if (h != sz2Var) {
                        h = gfcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            k4f.b(obj);
                            return gfcVar;
                        }
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k4f.b(obj);
                }
                fp4 d = na3Var.c().d();
                boolean z = d instanceof nv4;
                v11 v11Var = v11.b;
                fp4 D = z ? ((nv4) d).D(0, v11Var) : new kj1(d, x44.a, 0, v11Var, (byte) 1);
                y93 y93Var = new y93(na3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                ls9 ls9Var = na3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        k4f.b(obj);
                        if (!(ls9Var.s() instanceof nk4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return ls9Var.s();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                k4f.b(obj);
                                return (a6b) obj;
                            }
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k4f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = na3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new ja9(-1, th);
                }
        }
    }
}
