// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bd3 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ ld3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd3(ld3 ld3Var, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = ld3Var;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        ld3 ld3Var = this.c;
        switch (b) {
            case 0:
                return new bd3(ld3Var, p13Var, (byte) 0);
            default:
                return new bd3(ld3Var, p13Var, (byte) 1);
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
        }
        return ((bd3) create(k23Var, p13Var)).invokeSuspend(rdeVar);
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
        l23 l23Var = l23.a;
        ld3 ld3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                rde rdeVar = rde.a;
                if (b2 == 0) {
                    q5h.b(obj);
                    ira iraVar = ld3Var.i;
                    this.b = (byte) 1;
                    Object h = ((gu2) iraVar.c).h(this);
                    if (h != l23Var) {
                        h = rdeVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            q5h.b(obj);
                            return rdeVar;
                        }
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                cv4 d = ld3Var.c().d();
                boolean z = d instanceof x15;
                s31 s31Var = s31.b;
                cv4 n = z ? ((x15) d).n(0, s31Var) : new il1(d, p94.a, 0, s31Var, (byte) 1);
                wc3 wc3Var = new wc3(ld3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                mgf mgfVar = ld3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        q5h.b(obj);
                        if (!(mgfVar.h() instanceof hq4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return mgfVar.h();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                q5h.b(obj);
                                return (rjb) obj;
                            }
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q5h.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = ld3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new nm9(-1, th);
                }
        }
    }
}
