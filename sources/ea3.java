// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ea3 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ oa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea3(oa3 oa3Var, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = oa3Var;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ea3(oa3Var, uy2Var, (byte) 0);
            default:
                return new ea3(oa3Var, uy2Var, (byte) 1);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
        }
        return ((ea3) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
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
    
        if (r15.f(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qz2 qz2Var = qz2.a;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                j4f j4fVar = j4f.a;
                if (b2 == 0) {
                    gwh.b(obj);
                    ewf ewfVar = oa3Var.i;
                    this.b = (byte) 1;
                    Object h = ((rr2) ewfVar.c).h(this);
                    if (h != qz2Var) {
                        h = j4fVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            gwh.b(obj);
                            return j4fVar;
                        }
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                er4 d = oa3Var.c().d();
                boolean z = d instanceof xx4;
                q21 q21Var = q21.b;
                er4 l = z ? ((xx4) d).l(0, q21Var) : new xj1(d, z54.a, 0, q21Var, (byte) 1);
                z93 z93Var = new z93(oa3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                pp6 pp6Var = oa3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        gwh.b(obj);
                        if (!(pp6Var.j() instanceof nm4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return pp6Var.j();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                gwh.b(obj);
                                return (n8b) obj;
                            }
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gwh.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = oa3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new md9(-1, th);
                }
        }
    }
}
