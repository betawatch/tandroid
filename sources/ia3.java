// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ia3 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ sa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia3(sa3 sa3Var, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = sa3Var;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        sa3 sa3Var = this.c;
        switch (b) {
            case 0:
                return new ia3(sa3Var, bz2Var, (byte) 0);
            default:
                return new ia3(sa3Var, bz2Var, (byte) 1);
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((ia3) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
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
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        xz2 xz2Var = xz2.a;
        sa3 sa3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                chc chcVar = chc.a;
                if (b2 == 0) {
                    i6f.b(obj);
                    zfa zfaVar = sa3Var.i;
                    this.b = (byte) 1;
                    Object h = ((qr2) zfaVar.b).h(this);
                    if (h != xz2Var) {
                        h = chcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            i6f.b(obj);
                            return chcVar;
                        }
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                qp4 d = sa3Var.c().d();
                boolean z = d instanceof bw4;
                b21 b21Var = b21.b;
                qp4 D = z ? ((bw4) d).D(0, b21Var) : new qj1(d, c54.a, 0, b21Var, (byte) 1);
                da3 da3Var = new da3(sa3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                mhd mhdVar = sa3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        i6f.b(obj);
                        if (!(mhdVar.G() instanceof al4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return mhdVar.G();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                i6f.b(obj);
                                return (x7b) obj;
                            }
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i6f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = sa3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new ac9(-1, th);
                }
        }
    }
}
