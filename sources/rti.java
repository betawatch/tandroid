// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rti implements yti {
    public final oqi a;
    public final iui b;

    public rti(iui iuiVar, tri triVar, oqi oqiVar) {
        this.b = iuiVar;
        this.a = oqiVar;
    }

    @Override // yti
    public final void a(Object obj) {
        this.b.getClass();
        hui huiVar = ((asi) obj).zzc;
        if (huiVar.d) {
            huiVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // yti
    public final boolean b(asi asiVar, asi asiVar2) {
        this.b.getClass();
        return asiVar.zzc.equals(asiVar2.zzc);
    }

    @Override // yti
    public final void c(Object obj, Object obj2) {
        zti.o(this.b, obj, obj2);
    }

    @Override // yti
    public final void d(Object obj, w6b w6bVar) {
        os2.u(obj);
        throw null;
    }

    @Override // yti
    public final int e(asi asiVar) {
        this.b.getClass();
        hui huiVar = asiVar.zzc;
        int i = huiVar.c;
        if (i != -1) {
            return i;
        }
        huiVar.c = 0;
        return 0;
    }

    @Override // yti
    public final int f(asi asiVar) {
        this.b.getClass();
        asiVar.zzc.getClass();
        return 506991;
    }

    @Override // yti
    public final boolean g(Object obj) {
        os2.u(obj);
        throw null;
    }

    @Override // yti
    public final asi zzc() {
        oqi oqiVar = this.a;
        return oqiVar instanceof asi ? (asi) ((asi) oqiVar).h(4, null) : ((zri) ((asi) oqiVar).h(5, null)).b();
    }
}
