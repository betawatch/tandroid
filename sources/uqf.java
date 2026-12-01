// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class uqf implements brf {
    public final rnf a;
    public final lrf b;

    public uqf(lrf lrfVar, wof wofVar, rnf rnfVar) {
        this.b = lrfVar;
        this.a = rnfVar;
    }

    @Override // brf
    public final void a(Object obj) {
        this.b.getClass();
        krf krfVar = ((dpf) obj).zzc;
        if (krfVar.d) {
            krfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // brf
    public final boolean b(dpf dpfVar, dpf dpfVar2) {
        this.b.getClass();
        return dpfVar.zzc.equals(dpfVar2.zzc);
    }

    @Override // brf
    public final void c(Object obj, Object obj2) {
        crf.o(this.b, obj, obj2);
    }

    @Override // brf
    public final int d(dpf dpfVar) {
        this.b.getClass();
        krf krfVar = dpfVar.zzc;
        int i = krfVar.c;
        if (i != -1) {
            return i;
        }
        krfVar.c = 0;
        return 0;
    }

    @Override // brf
    public final int e(dpf dpfVar) {
        this.b.getClass();
        dpfVar.zzc.getClass();
        return 506991;
    }

    @Override // brf
    public final boolean f(Object obj) {
        et2.t(obj);
        throw null;
    }

    @Override // brf
    public final void g(Object obj, kge kgeVar) {
        et2.t(obj);
        throw null;
    }

    @Override // brf
    public final dpf zzc() {
        rnf rnfVar = this.a;
        return rnfVar instanceof dpf ? (dpf) ((dpf) rnfVar).h(4, null) : ((cpf) ((dpf) rnfVar).h(5, null)).b();
    }
}
