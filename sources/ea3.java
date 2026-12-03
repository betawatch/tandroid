// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ea3 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ oa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea3(oa3 oa3Var, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = oa3Var;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ea3(oa3Var, xy2Var, (byte) 0);
            default:
                return new ea3(oa3Var, xy2Var, (byte) 1);
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((ea3) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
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
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        tz2 tz2Var = tz2.a;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                gfc gfcVar = gfc.a;
                if (b2 == 0) {
                    j4f.b(obj);
                    hea heaVar = oa3Var.i;
                    this.b = (byte) 1;
                    Object h = ((mr2) heaVar.b).h(this);
                    if (h != tz2Var) {
                        h = gfcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            j4f.b(obj);
                            return gfcVar;
                        }
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                gp4 d = oa3Var.c().d();
                boolean z = d instanceof ov4;
                w11 w11Var = w11.b;
                gp4 D = z ? ((ov4) d).D(0, w11Var) : new lj1(d, y44.a, 0, w11Var, (byte) 1);
                z93 z93Var = new z93(oa3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                ls9 ls9Var = oa3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        j4f.b(obj);
                        if (!(ls9Var.s() instanceof nk4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return ls9Var.s();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                j4f.b(obj);
                                return (a6b) obj;
                            }
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = oa3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new ka9(-1, th);
                }
        }
    }
}
