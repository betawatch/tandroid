// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hd3 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ rd3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd3(rd3 rd3Var, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = rd3Var;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        rd3 rd3Var = this.c;
        switch (b) {
            case 0:
                return new hd3(rd3Var, v13Var, (byte) 0);
            default:
                return new hd3(rd3Var, v13Var, (byte) 1);
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((hd3) create(q23Var, v13Var)).invokeSuspend(etcVar);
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
        r23 r23Var = r23.a;
        rd3 rd3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                etc etcVar = etc.a;
                if (b2 == 0) {
                    blf.b(obj);
                    qqa qqaVar = rd3Var.i;
                    this.b = (byte) 1;
                    Object h = ((mu2) qqaVar.c).h(this);
                    if (h != r23Var) {
                        h = etcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            blf.b(obj);
                            return etcVar;
                        }
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                gv4 d = rd3Var.c().d();
                boolean z = d instanceof b25;
                w31 w31Var = w31.b;
                gv4 l = z ? ((b25) d).l(0, w31Var) : new ml1(d, t94.a, 0, w31Var, (byte) 1);
                cd3 cd3Var = new cd3(rd3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                bw6 bw6Var = rd3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        blf.b(obj);
                        if (!(bw6Var.a0() instanceof oq4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return bw6Var.a0();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                blf.b(obj);
                                return (zib) obj;
                            }
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        blf.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = rd3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new tl9(-1, th);
                }
        }
    }
}
