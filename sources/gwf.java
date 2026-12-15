// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gwf implements nwf {
    public final dtf a;
    public final xwf b;

    public gwf(xwf xwfVar, iuf iufVar, dtf dtfVar) {
        this.b = xwfVar;
        this.a = dtfVar;
    }

    @Override // nwf
    public final void a(Object obj) {
        this.b.getClass();
        wwf wwfVar = ((puf) obj).zzc;
        if (wwfVar.d) {
            wwfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // nwf
    public final boolean b(puf pufVar, puf pufVar2) {
        this.b.getClass();
        return pufVar.zzc.equals(pufVar2.zzc);
    }

    @Override // nwf
    public final void c(Object obj, Object obj2) {
        owf.o(this.b, obj, obj2);
    }

    @Override // nwf
    public final int d(puf pufVar) {
        this.b.getClass();
        wwf wwfVar = pufVar.zzc;
        int i = wwfVar.c;
        if (i != -1) {
            return i;
        }
        wwfVar.c = 0;
        return 0;
    }

    @Override // nwf
    public final int e(puf pufVar) {
        this.b.getClass();
        pufVar.zzc.getClass();
        return 506991;
    }

    @Override // nwf
    public final boolean f(Object obj) {
        zu2.t(obj);
        throw null;
    }

    @Override // nwf
    public final void g(Object obj, vle vleVar) {
        zu2.t(obj);
        throw null;
    }

    @Override // nwf
    public final puf zzc() {
        dtf dtfVar = this.a;
        return dtfVar instanceof puf ? (puf) ((puf) dtfVar).h(4, null) : ((ouf) ((puf) dtfVar).h(5, null)).b();
    }
}
