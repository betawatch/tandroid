// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mna extends vjb implements mt4 {
    public boolean a;
    public /* synthetic */ pn4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ rna d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mna(rna rnaVar, kx2 kx2Var) {
        super(3, kx2Var);
        this.d = rnaVar;
    }

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        mna mnaVar = new mna(this.d, (kx2) obj3);
        mnaVar.b = (pn4) obj;
        mnaVar.c = (Throwable) obj2;
        return mnaVar.invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            e2f.b(obj);
            pn4 pn4Var = this.b;
            Throwable th = this.c;
            lda a = this.d.b.a(null);
            hda hdaVar = new hda(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            ls2.w(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = pn4Var.c(hdaVar, this);
            gy2 gy2Var = gy2.a;
            if (c == gy2Var) {
                return gy2Var;
            }
        } else {
            if (!z) {
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e2f.b(obj);
        }
        return edc.a;
    }
}
