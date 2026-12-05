// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ga3 extends hnb implements vu4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ na3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga3(na3 na3Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = na3Var;
    }

    @Override // og0
    public final wy2 create(wy2 wy2Var) {
        return new ga3(this.c, wy2Var);
    }

    @Override // vu4
    public final Object invoke(Object obj) {
        return ((ga3) create((wy2) obj)).invokeSuspend(vgc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        o7b o7bVar;
        byte b = this.b;
        na3 na3Var = this.c;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Throwable th2) {
            rv5 c = na3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != sz2Var) {
                obj = b2;
                th = th2;
            }
            return sz2Var;
        }
        if (b == 0) {
            e6f.b(obj);
            this.b = (byte) 1;
            obj = na3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                e6f.b(obj);
                o7bVar = new rb9(((Number) obj).intValue(), th);
                return new y38(o7bVar, Boolean.TRUE);
            }
            e6f.b(obj);
        }
        o7bVar = (o7b) obj;
        return new y38(o7bVar, Boolean.TRUE);
    }
}
