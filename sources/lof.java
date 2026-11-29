// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lof implements sof {
    public final ilf a;
    public final cpf b;

    public lof(cpf cpfVar, nmf nmfVar, ilf ilfVar) {
        this.b = cpfVar;
        this.a = ilfVar;
    }

    @Override // sof
    public final void a(Object obj) {
        this.b.getClass();
        bpf bpfVar = ((umf) obj).zzc;
        if (bpfVar.d) {
            bpfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // sof
    public final boolean b(umf umfVar, umf umfVar2) {
        this.b.getClass();
        return umfVar.zzc.equals(umfVar2.zzc);
    }

    @Override // sof
    public final void c(Object obj, Object obj2) {
        tof.o(this.b, obj, obj2);
    }

    @Override // sof
    public final int d(umf umfVar) {
        this.b.getClass();
        bpf bpfVar = umfVar.zzc;
        int i = bpfVar.c;
        if (i != -1) {
            return i;
        }
        bpfVar.c = 0;
        return 0;
    }

    @Override // sof
    public final void e(Object obj, zee zeeVar) {
        ht2.u(obj);
        throw null;
    }

    @Override // sof
    public final int f(umf umfVar) {
        this.b.getClass();
        umfVar.zzc.getClass();
        return 506991;
    }

    @Override // sof
    public final boolean g(Object obj) {
        ht2.u(obj);
        throw null;
    }

    @Override // sof
    public final umf zzc() {
        ilf ilfVar = this.a;
        return ilfVar instanceof umf ? (umf) ((umf) ilfVar).h(4, null) : ((tmf) ((umf) ilfVar).h(5, null)).b();
    }
}
