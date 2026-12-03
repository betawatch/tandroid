// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class trf implements asf {
    public final qof a;
    public final ksf b;

    public trf(ksf ksfVar, vpf vpfVar, qof qofVar) {
        this.b = ksfVar;
        this.a = qofVar;
    }

    @Override // asf
    public final void a(Object obj) {
        this.b.getClass();
        jsf jsfVar = ((cqf) obj).zzc;
        if (jsfVar.d) {
            jsfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // asf
    public final boolean b(cqf cqfVar, cqf cqfVar2) {
        this.b.getClass();
        return cqfVar.zzc.equals(cqfVar2.zzc);
    }

    @Override // asf
    public final void c(Object obj, Object obj2) {
        bsf.o(this.b, obj, obj2);
    }

    @Override // asf
    public final int d(cqf cqfVar) {
        this.b.getClass();
        jsf jsfVar = cqfVar.zzc;
        int i = jsfVar.c;
        if (i != -1) {
            return i;
        }
        jsfVar.c = 0;
        return 0;
    }

    @Override // asf
    public final int e(cqf cqfVar) {
        this.b.getClass();
        cqfVar.zzc.getClass();
        return 506991;
    }

    @Override // asf
    public final boolean f(Object obj) {
        wt2.u(obj);
        throw null;
    }

    @Override // asf
    public final void g(Object obj, gxd gxdVar) {
        wt2.u(obj);
        throw null;
    }

    @Override // asf
    public final cqf zzc() {
        qof qofVar = this.a;
        return qofVar instanceof cqf ? (cqf) ((cqf) qofVar).h(4, null) : ((bqf) ((cqf) qofVar).h(5, null)).b();
    }
}
