// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class n83 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ x83 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n83(x83 x83Var, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = x83Var;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        x83 x83Var = this.c;
        switch (b) {
            case 0:
                return new n83(x83Var, ix2Var, (byte) 0);
            default:
                return new n83(x83Var, ix2Var, (byte) 1);
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((n83) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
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
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ey2 ey2Var = ey2.a;
        x83 x83Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                xbc xbcVar = xbc.a;
                if (b2 == 0) {
                    k0f.b(obj);
                    hba hbaVar = x83Var.i;
                    this.b = (byte) 1;
                    Object h = ((eq2) hbaVar.b).h(this);
                    if (h != ey2Var) {
                        h = xbcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            k0f.b(obj);
                            return xbcVar;
                        }
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                jn4 d = x83Var.c().d();
                boolean z = d instanceof st4;
                y01 y01Var = y01.b;
                jn4 D = z ? ((st4) d).D(0, y01Var) : new li1(d, d34.a, 0, y01Var, (byte) 1);
                i83 i83Var = new i83(x83Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                wj6 wj6Var = x83Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        k0f.b(obj);
                        if (!(wj6Var.r() instanceof pi4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return wj6Var.r();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                k0f.b(obj);
                                return (w2b) obj;
                            }
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k0f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = x83Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new i79(-1, th);
                }
        }
    }
}
