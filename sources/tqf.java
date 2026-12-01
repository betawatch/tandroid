// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tqf implements arf {
    public final qnf a;
    public final krf b;

    public tqf(krf krfVar, vof vofVar, qnf qnfVar) {
        this.b = krfVar;
        this.a = qnfVar;
    }

    @Override // arf
    public final void a(Object obj) {
        this.b.getClass();
        jrf jrfVar = ((cpf) obj).zzc;
        if (jrfVar.d) {
            jrfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // arf
    public final boolean b(cpf cpfVar, cpf cpfVar2) {
        this.b.getClass();
        return cpfVar.zzc.equals(cpfVar2.zzc);
    }

    @Override // arf
    public final void c(Object obj, Object obj2) {
        brf.o(this.b, obj, obj2);
    }

    @Override // arf
    public final int d(cpf cpfVar) {
        this.b.getClass();
        jrf jrfVar = cpfVar.zzc;
        int i = jrfVar.c;
        if (i != -1) {
            return i;
        }
        jrfVar.c = 0;
        return 0;
    }

    @Override // arf
    public final int e(cpf cpfVar) {
        this.b.getClass();
        cpfVar.zzc.getClass();
        return 506991;
    }

    @Override // arf
    public final boolean f(Object obj) {
        et2.t(obj);
        throw null;
    }

    @Override // arf
    public final void g(Object obj, jge jgeVar) {
        et2.t(obj);
        throw null;
    }

    @Override // arf
    public final cpf zzc() {
        qnf qnfVar = this.a;
        return qnfVar instanceof cpf ? (cpf) ((cpf) qnfVar).h(4, null) : ((bpf) ((cpf) qnfVar).h(5, null)).b();
    }
}
