// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fsh implements msh {
    public final bph a;
    public final wsh b;

    public fsh(wsh wshVar, hqh hqhVar, bph bphVar) {
        this.b = wshVar;
        this.a = bphVar;
    }

    @Override // msh
    public final void a(Object obj) {
        this.b.getClass();
        vsh vshVar = ((oqh) obj).zzc;
        if (vshVar.d) {
            vshVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // msh
    public final void b(Object obj, fqh fqhVar) {
        sw2.u(obj);
        throw null;
    }

    @Override // msh
    public final boolean c(oqh oqhVar, oqh oqhVar2) {
        this.b.getClass();
        return oqhVar.zzc.equals(oqhVar2.zzc);
    }

    @Override // msh
    public final void d(Object obj, Object obj2) {
        nsh.o(this.b, obj, obj2);
    }

    @Override // msh
    public final int e(oqh oqhVar) {
        this.b.getClass();
        vsh vshVar = oqhVar.zzc;
        int i = vshVar.c;
        if (i != -1) {
            return i;
        }
        vshVar.c = 0;
        return 0;
    }

    @Override // msh
    public final int f(oqh oqhVar) {
        this.b.getClass();
        oqhVar.zzc.getClass();
        return 506991;
    }

    @Override // msh
    public final boolean g(Object obj) {
        sw2.u(obj);
        throw null;
    }

    @Override // msh
    public final oqh zzc() {
        bph bphVar = this.a;
        return bphVar instanceof oqh ? (oqh) ((oqh) bphVar).h(4, null) : ((nqh) ((oqh) bphVar).h(5, null)).b();
    }
}
