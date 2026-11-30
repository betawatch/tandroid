// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rpf implements ypf {
    public final omf a;
    public final iqf b;

    public rpf(iqf iqfVar, tnf tnfVar, omf omfVar) {
        this.b = iqfVar;
        this.a = omfVar;
    }

    @Override // ypf
    public final void a(Object obj) {
        this.b.getClass();
        hqf hqfVar = ((aof) obj).zzc;
        if (hqfVar.d) {
            hqfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ypf
    public final boolean b(aof aofVar, aof aofVar2) {
        this.b.getClass();
        return aofVar.zzc.equals(aofVar2.zzc);
    }

    @Override // ypf
    public final void c(Object obj, Object obj2) {
        zpf.o(this.b, obj, obj2);
    }

    @Override // ypf
    public final int d(aof aofVar) {
        this.b.getClass();
        hqf hqfVar = aofVar.zzc;
        int i = hqfVar.c;
        if (i != -1) {
            return i;
        }
        hqfVar.c = 0;
        return 0;
    }

    @Override // ypf
    public final void e(Object obj, fge fgeVar) {
        ls2.t(obj);
        throw null;
    }

    @Override // ypf
    public final int f(aof aofVar) {
        this.b.getClass();
        aofVar.zzc.getClass();
        return 506991;
    }

    @Override // ypf
    public final boolean g(Object obj) {
        ls2.t(obj);
        throw null;
    }

    @Override // ypf
    public final aof zzc() {
        omf omfVar = this.a;
        return omfVar instanceof aof ? (aof) ((aof) omfVar).h(4, null) : ((znf) ((aof) omfVar).h(5, null)).b();
    }
}
