// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gmi implements nmi {
    public final dji a;
    public final xmi b;

    public gmi(xmi xmiVar, iki ikiVar, dji djiVar) {
        this.b = xmiVar;
        this.a = djiVar;
    }

    @Override // nmi
    public final void a(Object obj) {
        this.b.getClass();
        wmi wmiVar = ((pki) obj).zzc;
        if (wmiVar.d) {
            wmiVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // nmi
    public final boolean b(pki pkiVar, pki pkiVar2) {
        this.b.getClass();
        return pkiVar.zzc.equals(pkiVar2.zzc);
    }

    @Override // nmi
    public final void c(Object obj, Object obj2) {
        omi.o(this.b, obj, obj2);
    }

    @Override // nmi
    public final void d(Object obj, ovf ovfVar) {
        eu2.u(obj);
        throw null;
    }

    @Override // nmi
    public final int e(pki pkiVar) {
        this.b.getClass();
        wmi wmiVar = pkiVar.zzc;
        int i = wmiVar.c;
        if (i != -1) {
            return i;
        }
        wmiVar.c = 0;
        return 0;
    }

    @Override // nmi
    public final int f(pki pkiVar) {
        this.b.getClass();
        pkiVar.zzc.getClass();
        return 506991;
    }

    @Override // nmi
    public final boolean g(Object obj) {
        eu2.u(obj);
        throw null;
    }

    @Override // nmi
    public final pki zzc() {
        dji djiVar = this.a;
        return djiVar instanceof pki ? (pki) ((pki) djiVar).h(4, null) : ((oki) ((pki) djiVar).h(5, null)).b();
    }
}
