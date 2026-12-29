// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fa3 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ pa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa3(pa3 pa3Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = pa3Var;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        pa3 pa3Var = this.c;
        switch (b) {
            case 0:
                return new fa3(pa3Var, wy2Var, (byte) 0);
            default:
                return new fa3(pa3Var, wy2Var, (byte) 1);
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((fa3) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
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
        sz2 sz2Var = sz2.a;
        pa3 pa3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                a8f a8fVar = a8f.a;
                if (b2 == 0) {
                    wzh.b(obj);
                    zzf zzfVar = pa3Var.i;
                    this.b = (byte) 1;
                    Object h = ((sr2) zzfVar.c).h(this);
                    if (h != sz2Var) {
                        h = a8fVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            wzh.b(obj);
                            return a8fVar;
                        }
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                fr4 d = pa3Var.c().d();
                boolean z = d instanceof yx4;
                r21 r21Var = r21.b;
                fr4 l = z ? ((yx4) d).l(0, r21Var) : new yj1(d, a64.a, 0, r21Var, (byte) 1);
                aa3 aa3Var = new aa3(pa3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                kq6 kq6Var = pa3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        wzh.b(obj);
                        if (!(kq6Var.j() instanceof om4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return kq6Var.j();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                wzh.b(obj);
                                return (gab) obj;
                            }
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wzh.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = pa3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new ef9(-1, th);
                }
        }
    }
}
