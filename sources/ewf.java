// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ewf implements lwf {
    public final btf a;
    public final vwf b;

    public ewf(vwf vwfVar, guf gufVar, btf btfVar) {
        this.b = vwfVar;
        this.a = btfVar;
    }

    @Override // lwf
    public final void a(Object obj) {
        this.b.getClass();
        uwf uwfVar = ((nuf) obj).zzc;
        if (uwfVar.d) {
            uwfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // lwf
    public final boolean b(nuf nufVar, nuf nufVar2) {
        this.b.getClass();
        return nufVar.zzc.equals(nufVar2.zzc);
    }

    @Override // lwf
    public final void c(Object obj, Object obj2) {
        mwf.o(this.b, obj, obj2);
    }

    @Override // lwf
    public final int d(nuf nufVar) {
        this.b.getClass();
        uwf uwfVar = nufVar.zzc;
        int i = uwfVar.c;
        if (i != -1) {
            return i;
        }
        uwfVar.c = 0;
        return 0;
    }

    @Override // lwf
    public final int e(nuf nufVar) {
        this.b.getClass();
        nufVar.zzc.getClass();
        return 506991;
    }

    @Override // lwf
    public final boolean f(Object obj) {
        zu2.t(obj);
        throw null;
    }

    @Override // lwf
    public final void g(Object obj, tle tleVar) {
        zu2.t(obj);
        throw null;
    }

    @Override // lwf
    public final nuf zzc() {
        btf btfVar = this.a;
        return btfVar instanceof nuf ? (nuf) ((nuf) btfVar).h(4, null) : ((muf) ((nuf) btfVar).h(5, null)).b();
    }
}
