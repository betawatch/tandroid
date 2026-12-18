// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fc3 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ pc3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fc3(pc3 pc3Var, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = pc3Var;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        pc3 pc3Var = this.c;
        switch (b) {
            case 0:
                return new fc3(pc3Var, v03Var, (byte) 0);
            default:
                return new fc3(pc3Var, v03Var, (byte) 1);
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
        }
        return ((fc3) create(q13Var, v03Var)).invokeSuspend(fscVar);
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
    
        if (r15.d(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        r13 r13Var = r13.a;
        pc3 pc3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                fsc fscVar = fsc.a;
                if (b2 == 0) {
                    wjf.b(obj);
                    zpa zpaVar = pc3Var.i;
                    this.b = (byte) 1;
                    Object h = ((lt2) zpaVar.c).h(this);
                    if (h != r13Var) {
                        h = fscVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            wjf.b(obj);
                            return fscVar;
                        }
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                du4 d = pc3Var.c().d();
                boolean z = d instanceof y05;
                y21 y21Var = y21.b;
                du4 o = z ? ((y05) d).o(0, y21Var) : new pk1(d, o84.a, 0, y21Var, (byte) 1);
                ac3 ac3Var = new ac3(pc3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                uu6 uu6Var = pc3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        wjf.b(obj);
                        if (!(uu6Var.a0() instanceof kp4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return uu6Var.a0();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                wjf.b(obj);
                                return (aib) obj;
                            }
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wjf.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = pc3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new zk9(-1, th);
                }
        }
    }
}
