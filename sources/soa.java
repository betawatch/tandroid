// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class soa extends alb implements ju4 {
    public boolean a;
    public /* synthetic */ no4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ xoa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public soa(xoa xoaVar, dy2 dy2Var) {
        super(3, dy2Var);
        this.d = xoaVar;
    }

    @Override // ju4
    public final Object a(Object obj, Object obj2, Object obj3) {
        soa soaVar = new soa(this.d, (dy2) obj3);
        soaVar.b = (no4) obj;
        soaVar.c = (Throwable) obj2;
        return soaVar.invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            l3f.b(obj);
            no4 no4Var = this.b;
            Throwable th = this.c;
            pea a = this.d.b.a(null);
            lea leaVar = new lea(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            et2.w(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = no4Var.c(leaVar, this);
            zy2 zy2Var = zy2.a;
            if (c == zy2Var) {
                return zy2Var;
            }
        } else {
            if (!z) {
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l3f.b(obj);
        }
        return jec.a;
    }
}
