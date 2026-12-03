// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class da3 extends tlb implements zu4 {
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

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((da3) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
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
                ffc ffcVar = ffc.a;
                if (b2 == 0) {
                    j4f.b(obj);
                    gea geaVar = na3Var.i;
                    this.b = (byte) 1;
                    Object h = ((lr2) geaVar.b).h(this);
                    if (h != sz2Var) {
                        h = ffcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            j4f.b(obj);
                            return ffcVar;
                        }
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                ep4 d = na3Var.c().d();
                boolean z = d instanceof mv4;
                v11 v11Var = v11.b;
                ep4 D = z ? ((mv4) d).D(0, v11Var) : new kj1(d, x44.a, 0, v11Var, (byte) 1);
                y93 y93Var = new y93(na3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                ks9 ks9Var = na3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        j4f.b(obj);
                        if (!(ks9Var.s() instanceof mk4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return ks9Var.s();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                j4f.b(obj);
                                return (z5b) obj;
                            }
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = na3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new ia9(-1, th);
                }
        }
    }
}
