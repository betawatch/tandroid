// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ua3 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ eb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ua3(eb3 eb3Var, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = eb3Var;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        eb3 eb3Var = this.c;
        switch (b) {
            case 0:
                return new ua3(eb3Var, nz2Var, (byte) 0);
            default:
                return new ua3(eb3Var, nz2Var, (byte) 1);
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((ua3) create(i03Var, nz2Var)).invokeSuspend(emcVar);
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
    
        if (r15.e(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        j03 j03Var = j03.a;
        eb3 eb3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                emc emcVar = emc.a;
                if (b2 == 0) {
                    icf.b(obj);
                    yja yjaVar = eb3Var.i;
                    this.b = (byte) 1;
                    Object h = ((es2) yjaVar.c).h(this);
                    if (h != j03Var) {
                        h = emcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            icf.b(obj);
                            return emcVar;
                        }
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    icf.b(obj);
                }
                jq4 d = eb3Var.c().d();
                boolean z = d instanceof bx4;
                d21 d21Var = d21.b;
                jq4 q = z ? ((bx4) d).q(0, d21Var) : new sj1(d, t54.a, 0, d21Var, (byte) 1);
                pa3 pa3Var = new pa3(eb3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                cq6 cq6Var = eb3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        icf.b(obj);
                        if (!(cq6Var.P() instanceof pl4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return cq6Var.P();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                icf.b(obj);
                                return (acb) obj;
                            }
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        icf.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = eb3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new zf9(-1, th);
                }
        }
    }
}
