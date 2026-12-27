// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ad3 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ kd3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ad3(kd3 kd3Var, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = kd3Var;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        kd3 kd3Var = this.c;
        switch (b) {
            case 0:
                return new ad3(kd3Var, o13Var, (byte) 0);
            default:
                return new ad3(kd3Var, o13Var, (byte) 1);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        j23 j23Var = (j23) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((ad3) create(j23Var, o13Var)).invokeSuspend(fceVar);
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
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        k23 k23Var = k23.a;
        kd3 kd3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                fce fceVar = fce.a;
                if (b2 == 0) {
                    c4h.b(obj);
                    jqa jqaVar = kd3Var.i;
                    this.b = (byte) 1;
                    Object h = ((fu2) jqaVar.c).h(this);
                    if (h != k23Var) {
                        h = fceVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            c4h.b(obj);
                            return fceVar;
                        }
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                bv4 d = kd3Var.c().d();
                boolean z = d instanceof w15;
                r31 r31Var = r31.b;
                bv4 n = z ? ((w15) d).n(0, r31Var) : new hl1(d, o94.a, 0, r31Var, (byte) 1);
                vc3 vc3Var = new vc3(kd3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                xef xefVar = kd3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        c4h.b(obj);
                        if (!(xefVar.h() instanceof gq4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return xefVar.h();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                c4h.b(obj);
                                return (sib) obj;
                            }
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c4h.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = kd3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new ol9(-1, th);
                }
        }
    }
}
