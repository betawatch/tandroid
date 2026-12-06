// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class otf implements vtf {
    public final lqf a;
    public final fuf b;

    public otf(fuf fufVar, qrf qrfVar, lqf lqfVar) {
        this.b = fufVar;
        this.a = lqfVar;
    }

    @Override // vtf
    public final void a(Object obj) {
        this.b.getClass();
        euf eufVar = ((xrf) obj).zzc;
        if (eufVar.d) {
            eufVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // vtf
    public final boolean b(xrf xrfVar, xrf xrfVar2) {
        this.b.getClass();
        return xrfVar.zzc.equals(xrfVar2.zzc);
    }

    @Override // vtf
    public final void c(Object obj, crd crdVar) {
        gu2.t(obj);
        throw null;
    }

    @Override // vtf
    public final void d(Object obj, Object obj2) {
        wtf.o(this.b, obj, obj2);
    }

    @Override // vtf
    public final int e(xrf xrfVar) {
        this.b.getClass();
        euf eufVar = xrfVar.zzc;
        int i = eufVar.c;
        if (i != -1) {
            return i;
        }
        eufVar.c = 0;
        return 0;
    }

    @Override // vtf
    public final int f(xrf xrfVar) {
        this.b.getClass();
        xrfVar.zzc.getClass();
        return 506991;
    }

    @Override // vtf
    public final boolean g(Object obj) {
        gu2.t(obj);
        throw null;
    }

    @Override // vtf
    public final xrf zzc() {
        lqf lqfVar = this.a;
        return lqfVar instanceof xrf ? (xrf) ((xrf) lqfVar).h(4, null) : ((wrf) ((xrf) lqfVar).h(5, null)).b();
    }
}
