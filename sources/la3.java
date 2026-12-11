// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class la3 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ va3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la3(va3 va3Var, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = va3Var;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        va3 va3Var = this.c;
        switch (b) {
            case 0:
                return new la3(va3Var, dz2Var, (byte) 0);
            default:
                return new la3(va3Var, dz2Var, (byte) 1);
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
        }
        return ((la3) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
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
        zz2 zz2Var = zz2.a;
        va3 va3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                mhc mhcVar = mhc.a;
                if (b2 == 0) {
                    w6f.b(obj);
                    mga mgaVar = va3Var.i;
                    this.b = (byte) 1;
                    Object h = ((ur2) mgaVar.c).h(this);
                    if (h != zz2Var) {
                        h = mhcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            w6f.b(obj);
                            return mhcVar;
                        }
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                up4 d = va3Var.c().d();
                boolean z = d instanceof ew4;
                g21 g21Var = g21.b;
                up4 C = z ? ((ew4) d).C(0, g21Var) : new sj1(d, e54.a, 0, g21Var, (byte) 1);
                ga3 ga3Var = new ga3(va3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                ou9 ou9Var = va3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        w6f.b(obj);
                        if (!(ou9Var.A() instanceof el4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return ou9Var.A();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                w6f.b(obj);
                                return (o8b) obj;
                            }
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w6f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = va3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new wc9(-1, th);
                }
        }
    }
}
