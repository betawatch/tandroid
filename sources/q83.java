// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q83 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ a93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q83(a93 a93Var, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = a93Var;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new q83(a93Var, kx2Var, (byte) 0);
            default:
                return new q83(a93Var, kx2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((q83) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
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
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gy2 gy2Var = gy2.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                edc edcVar = edc.a;
                if (b2 == 0) {
                    e2f.b(obj);
                    nca ncaVar = a93Var.i;
                    this.b = (byte) 1;
                    Object h = ((fq2) ncaVar.b).h(this);
                    if (h != gy2Var) {
                        h = edcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            e2f.b(obj);
                            return edcVar;
                        }
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                on4 d = a93Var.c().d();
                boolean z = d instanceof xt4;
                y01 y01Var = y01.b;
                on4 D = z ? ((xt4) d).D(0, y01Var) : new li1(d, g34.a, 0, y01Var, (byte) 1);
                l83 l83Var = new l83(a93Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                al6 al6Var = a93Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        e2f.b(obj);
                        if (!(al6Var.p() instanceof wi4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return al6Var.p();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                e2f.b(obj);
                                return (c4b) obj;
                            }
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e2f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = a93Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new o89(-1, th);
                }
        }
    }
}
