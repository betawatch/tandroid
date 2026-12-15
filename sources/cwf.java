// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cwf implements jwf {
    public final zsf a;
    public final twf b;

    public cwf(twf twfVar, euf eufVar, zsf zsfVar) {
        this.b = twfVar;
        this.a = zsfVar;
    }

    @Override // jwf
    public final void a(Object obj) {
        this.b.getClass();
        swf swfVar = ((luf) obj).zzc;
        if (swfVar.d) {
            swfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // jwf
    public final boolean b(luf lufVar, luf lufVar2) {
        this.b.getClass();
        return lufVar.zzc.equals(lufVar2.zzc);
    }

    @Override // jwf
    public final void c(Object obj, Object obj2) {
        kwf.o(this.b, obj, obj2);
    }

    @Override // jwf
    public final int d(luf lufVar) {
        this.b.getClass();
        swf swfVar = lufVar.zzc;
        int i = swfVar.c;
        if (i != -1) {
            return i;
        }
        swfVar.c = 0;
        return 0;
    }

    @Override // jwf
    public final int e(luf lufVar) {
        this.b.getClass();
        lufVar.zzc.getClass();
        return 506991;
    }

    @Override // jwf
    public final boolean f(Object obj) {
        zu2.t(obj);
        throw null;
    }

    @Override // jwf
    public final void g(Object obj, rle rleVar) {
        zu2.t(obj);
        throw null;
    }

    @Override // jwf
    public final luf zzc() {
        zsf zsfVar = this.a;
        return zsfVar instanceof luf ? (luf) ((luf) zsfVar).h(4, null) : ((kuf) ((luf) zsfVar).h(5, null)).b();
    }
}
