// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oa3 extends hob implements dv4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ va3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa3(va3 va3Var, dz2 dz2Var) {
        super(1, dz2Var);
        this.c = va3Var;
    }

    @Override // yg0
    public final dz2 create(dz2 dz2Var) {
        return new oa3(this.c, dz2Var);
    }

    @Override // dv4
    public final Object invoke(Object obj) {
        return ((oa3) create((dz2) obj)).invokeSuspend(mhc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        o8b o8bVar;
        byte b = this.b;
        va3 va3Var = this.c;
        zz2 zz2Var = zz2.a;
        try {
        } catch (Throwable th2) {
            yw5 c = va3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != zz2Var) {
                obj = b2;
                th = th2;
            }
            return zz2Var;
        }
        if (b == 0) {
            w6f.b(obj);
            this.b = (byte) 1;
            obj = va3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                w6f.b(obj);
                o8bVar = new wc9(((Number) obj).intValue(), th);
                return new b58(o8bVar, Boolean.TRUE);
            }
            w6f.b(obj);
        }
        o8bVar = (o8b) obj;
        return new b58(o8bVar, Boolean.TRUE);
    }
}
