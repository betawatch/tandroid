// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
