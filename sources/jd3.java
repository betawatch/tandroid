// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jd3 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ td3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd3(td3 td3Var, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = td3Var;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        td3 td3Var = this.c;
        switch (b) {
            case 0:
                return new jd3(td3Var, x13Var, (byte) 0);
            default:
                return new jd3(td3Var, x13Var, (byte) 1);
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((jd3) create(s23Var, x13Var)).invokeSuspend(nucVar);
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
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        t23 t23Var = t23.a;
        td3 td3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                nuc nucVar = nuc.a;
                if (b2 == 0) {
                    jmf.b(obj);
                    qra qraVar = td3Var.i;
                    this.b = (byte) 1;
                    Object h = ((ou2) qraVar.c).h(this);
                    if (h != t23Var) {
                        h = nucVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            jmf.b(obj);
                            return nucVar;
                        }
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                iv4 d = td3Var.c().d();
                boolean z = d instanceof d25;
                y31 y31Var = y31.b;
                iv4 l = z ? ((d25) d).l(0, y31Var) : new ol1(d, v94.a, 0, y31Var, (byte) 1);
                ed3 ed3Var = new ed3(td3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                ew6 ew6Var = td3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        jmf.b(obj);
                        if (!(ew6Var.a0() instanceof qq4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return ew6Var.a0();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                jmf.b(obj);
                                return (yjb) obj;
                            }
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jmf.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = td3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new tm9(-1, th);
                }
        }
    }
}
