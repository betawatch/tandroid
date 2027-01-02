// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m73 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ w73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m73(w73 w73Var, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = w73Var;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        w73 w73Var = this.c;
        switch (b) {
            case 0:
                return new m73(w73Var, iw2Var, (byte) 0);
            default:
                return new m73(w73Var, iw2Var, (byte) 1);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        cx2 cx2Var = (cx2) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((m73) create(cx2Var, iw2Var)).invokeSuspend(egfVar);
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
    
        if (r15.q(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        dx2 dx2Var = dx2.a;
        w73 w73Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                egf egfVar = egf.a;
                if (b2 == 0) {
                    d8i.b(obj);
                    f8a f8aVar = w73Var.i;
                    this.b = (byte) 1;
                    Object h = ((gp2) f8aVar.b).h(this);
                    if (h != dx2Var) {
                        h = egfVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            d8i.b(obj);
                            return egfVar;
                        }
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                zm4 d = w73Var.c().d();
                boolean z = d instanceof ot4;
                a21 a21Var = a21.b;
                zm4 I = z ? ((ot4) d).I(0, a21Var) : new aj1(d, j24.a, 0, a21Var, (byte) 1);
                h73 h73Var = new h73(w73Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                pk6 pk6Var = w73Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        d8i.b(obj);
                        if (!(pk6Var.r() instanceof hi4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return pk6Var.r();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                d8i.b(obj);
                                return (jya) obj;
                            }
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d8i.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = w73Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new d69(-1, th);
                }
        }
    }
}
