// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ha3 extends ulb implements nu4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ oa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha3(oa3 oa3Var, xy2 xy2Var) {
        super(1, xy2Var);
        this.c = oa3Var;
    }

    @Override // og0
    public final xy2 create(xy2 xy2Var) {
        return new ha3(this.c, xy2Var);
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        return ((ha3) create((xy2) obj)).invokeSuspend(gfc.a);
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
        a6b a6bVar;
        byte b = this.b;
        oa3 oa3Var = this.c;
        tz2 tz2Var = tz2.a;
        try {
        } catch (Throwable th2) {
            jv5 c = oa3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != tz2Var) {
                obj = b2;
                th = th2;
            }
            return tz2Var;
        }
        if (b == 0) {
            j4f.b(obj);
            this.b = (byte) 1;
            obj = oa3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                j4f.b(obj);
                a6bVar = new ka9(((Number) obj).intValue(), th);
                return new q28(a6bVar, Boolean.TRUE);
            }
            j4f.b(obj);
        }
        a6bVar = (a6b) obj;
        return new q28(a6bVar, Boolean.TRUE);
    }
}
