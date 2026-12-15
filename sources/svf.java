// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class svf implements zvf {
    public final psf a;
    public final jwf b;

    public svf(jwf jwfVar, utf utfVar, psf psfVar) {
        this.b = jwfVar;
        this.a = psfVar;
    }

    @Override // zvf
    public final void a(Object obj) {
        this.b.getClass();
        iwf iwfVar = ((buf) obj).zzc;
        if (iwfVar.d) {
            iwfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // zvf
    public final boolean b(buf bufVar, buf bufVar2) {
        this.b.getClass();
        return bufVar.zzc.equals(bufVar2.zzc);
    }

    @Override // zvf
    public final void c(Object obj, Object obj2) {
        awf.o(this.b, obj, obj2);
    }

    @Override // zvf
    public final int d(buf bufVar) {
        this.b.getClass();
        iwf iwfVar = bufVar.zzc;
        int i = iwfVar.c;
        if (i != -1) {
            return i;
        }
        iwfVar.c = 0;
        return 0;
    }

    @Override // zvf
    public final int e(buf bufVar) {
        this.b.getClass();
        bufVar.zzc.getClass();
        return 506991;
    }

    @Override // zvf
    public final boolean f(Object obj) {
        zu2.t(obj);
        throw null;
    }

    @Override // zvf
    public final void g(Object obj, hle hleVar) {
        zu2.t(obj);
        throw null;
    }

    @Override // zvf
    public final buf zzc() {
        psf psfVar = this.a;
        return psfVar instanceof buf ? (buf) ((buf) psfVar).h(4, null) : ((auf) ((buf) psfVar).h(5, null)).b();
    }
}
