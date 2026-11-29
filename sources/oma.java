// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oma extends yib implements mt4 {
    public boolean a;
    public /* synthetic */ qn4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ tma d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oma(tma tmaVar, fy2 fy2Var) {
        super(3, fy2Var);
        this.d = tmaVar;
    }

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        oma omaVar = new oma(this.d, (fy2) obj3);
        omaVar.b = (qn4) obj;
        omaVar.c = (Throwable) obj2;
        return omaVar.invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            w0f.b(obj);
            qn4 qn4Var = this.b;
            Throwable th = this.c;
            lca a = this.d.b.a(null);
            hca hcaVar = new hca(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            ht2.x(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = qn4Var.c(hcaVar, this);
            bz2 bz2Var = bz2.a;
            if (c == bz2Var) {
                return bz2Var;
            }
        } else {
            if (!z) {
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w0f.b(obj);
        }
        return icc.a;
    }
}
