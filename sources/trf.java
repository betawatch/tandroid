// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        zt2.u(obj);
        throw null;
    }

    @Override // asf
    public final void g(Object obj, gxd gxdVar) {
        zt2.u(obj);
        throw null;
    }

    @Override // asf
    public final cqf zzc() {
        qof qofVar = this.a;
        return qofVar instanceof cqf ? (cqf) ((cqf) qofVar).h(4, null) : ((bqf) ((cqf) qofVar).h(5, null)).b();
    }
}
