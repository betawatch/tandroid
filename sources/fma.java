// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fma extends oib implements ht4 {
    public boolean a;
    public /* synthetic */ kn4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ kma d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fma(kma kmaVar, ix2 ix2Var) {
        super(3, ix2Var);
        this.d = kmaVar;
    }

    @Override // ht4
    public final Object a(Object obj, Object obj2, Object obj3) {
        fma fmaVar = new fma(this.d, (ix2) obj3);
        fmaVar.b = (kn4) obj;
        fmaVar.c = (Throwable) obj2;
        return fmaVar.invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            k0f.b(obj);
            kn4 kn4Var = this.b;
            Throwable th = this.c;
            fca a = this.d.b.a(null);
            bca bcaVar = new bca(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            ks2.x(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = kn4Var.c(bcaVar, this);
            ey2 ey2Var = ey2.a;
            if (c == ey2Var) {
                return ey2Var;
            }
        } else {
            if (!z) {
                wtb.i("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k0f.b(obj);
        }
        return xbc.a;
    }
}
