// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class urf implements bsf {
    public final rof a;
    public final lsf b;

    public urf(lsf lsfVar, wpf wpfVar, rof rofVar) {
        this.b = lsfVar;
        this.a = rofVar;
    }

    @Override // bsf
    public final void a(Object obj) {
        this.b.getClass();
        ksf ksfVar = ((dqf) obj).zzc;
        if (ksfVar.d) {
            ksfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // bsf
    public final boolean b(dqf dqfVar, dqf dqfVar2) {
        this.b.getClass();
        return dqfVar.zzc.equals(dqfVar2.zzc);
    }

    @Override // bsf
    public final void c(Object obj, Object obj2) {
        csf.o(this.b, obj, obj2);
    }

    @Override // bsf
    public final int d(dqf dqfVar) {
        this.b.getClass();
        ksf ksfVar = dqfVar.zzc;
        int i = ksfVar.c;
        if (i != -1) {
            return i;
        }
        ksfVar.c = 0;
        return 0;
    }

    @Override // bsf
    public final int e(dqf dqfVar) {
        this.b.getClass();
        dqfVar.zzc.getClass();
        return 506991;
    }

    @Override // bsf
    public final boolean f(Object obj) {
        wt2.u(obj);
        throw null;
    }

    @Override // bsf
    public final void g(Object obj, hxd hxdVar) {
        wt2.u(obj);
        throw null;
    }

    @Override // bsf
    public final dqf zzc() {
        rof rofVar = this.a;
        return rofVar instanceof dqf ? (dqf) ((dqf) rofVar).h(4, null) : ((cqf) ((dqf) rofVar).h(5, null)).b();
    }
}
