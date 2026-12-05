// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class da3 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ na3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da3(na3 na3Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = na3Var;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                return new da3(na3Var, wy2Var, (byte) 0);
            default:
                return new da3(na3Var, wy2Var, (byte) 1);
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((da3) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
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
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        sz2 sz2Var = sz2.a;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                vgc vgcVar = vgc.a;
                if (b2 == 0) {
                    e6f.b(obj);
                    ofa ofaVar = na3Var.i;
                    this.b = (byte) 1;
                    Object h = ((mr2) ofaVar.b).h(this);
                    if (h != sz2Var) {
                        h = vgcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            e6f.b(obj);
                            return vgcVar;
                        }
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                op4 d = na3Var.c().d();
                boolean z = d instanceof wv4;
                w11 w11Var = w11.b;
                op4 D = z ? ((wv4) d).D(0, w11Var) : new kj1(d, y44.a, 0, w11Var, (byte) 1);
                y93 y93Var = new y93(na3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                qt9 qt9Var = na3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        e6f.b(obj);
                        if (!(qt9Var.w() instanceof yk4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return qt9Var.w();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                e6f.b(obj);
                                return (o7b) obj;
                            }
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e6f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = na3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new rb9(-1, th);
                }
        }
    }
}
