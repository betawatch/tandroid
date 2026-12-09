// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class na3 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ xa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ na3(xa3 xa3Var, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = xa3Var;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        xa3 xa3Var = this.c;
        switch (b) {
            case 0:
                return new na3(xa3Var, gz2Var, (byte) 0);
            default:
                return new na3(xa3Var, gz2Var, (byte) 1);
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
        }
        return ((na3) create(b03Var, gz2Var)).invokeSuspend(whcVar);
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
    
        if (r15.i(r0, r14) == r3) goto L42;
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
        c03 c03Var = c03.a;
        xa3 xa3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                whc whcVar = whc.a;
                if (b2 == 0) {
                    f7f.b(obj);
                    uga ugaVar = xa3Var.i;
                    this.b = (byte) 1;
                    Object h = ((vr2) ugaVar.c).h(this);
                    if (h != c03Var) {
                        h = whcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            f7f.b(obj);
                            return whcVar;
                        }
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                wp4 d = xa3Var.c().d();
                boolean z = d instanceof gw4;
                g21 g21Var = g21.b;
                wp4 C = z ? ((gw4) d).C(0, g21Var) : new uj1(d, g54.a, 0, g21Var, (byte) 1);
                ia3 ia3Var = new ia3(xa3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                fid fidVar = xa3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        f7f.b(obj);
                        if (!(fidVar.D() instanceof el4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return fidVar.D();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                f7f.b(obj);
                                return (t8b) obj;
                            }
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        f7f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = xa3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new fd9(-1, th);
                }
        }
    }
}
