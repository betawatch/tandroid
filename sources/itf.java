// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class itf implements ptf {
    public final fqf a;
    public final ztf b;

    public itf(ztf ztfVar, krf krfVar, fqf fqfVar) {
        this.b = ztfVar;
        this.a = fqfVar;
    }

    @Override // ptf
    public final void a(Object obj) {
        this.b.getClass();
        ytf ytfVar = ((rrf) obj).zzc;
        if (ytfVar.d) {
            ytfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ptf
    public final boolean b(rrf rrfVar, rrf rrfVar2) {
        this.b.getClass();
        return rrfVar.zzc.equals(rrfVar2.zzc);
    }

    @Override // ptf
    public final void c(Object obj, Object obj2) {
        qtf.o(this.b, obj, obj2);
    }

    @Override // ptf
    public final int d(rrf rrfVar) {
        this.b.getClass();
        ytf ytfVar = rrfVar.zzc;
        int i = ytfVar.c;
        if (i != -1) {
            return i;
        }
        ytfVar.c = 0;
        return 0;
    }

    @Override // ptf
    public final int e(rrf rrfVar) {
        this.b.getClass();
        rrfVar.zzc.getClass();
        return 506991;
    }

    @Override // ptf
    public final boolean f(Object obj) {
        zt2.t(obj);
        throw null;
    }

    @Override // ptf
    public final void g(Object obj, wyd wydVar) {
        zt2.t(obj);
        throw null;
    }

    @Override // ptf
    public final rrf zzc() {
        fqf fqfVar = this.a;
        return fqfVar instanceof rrf ? (rrf) ((rrf) fqfVar).h(4, null) : ((qrf) ((rrf) fqfVar).h(5, null)).b();
    }
}
