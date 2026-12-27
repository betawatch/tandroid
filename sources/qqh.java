// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qqh implements xqh {
    public final mnh a;
    public final hrh b;

    public qqh(hrh hrhVar, soh sohVar, mnh mnhVar) {
        this.b = hrhVar;
        this.a = mnhVar;
    }

    @Override // xqh
    public final void a(Object obj) {
        this.b.getClass();
        grh grhVar = ((zoh) obj).zzc;
        if (grhVar.d) {
            grhVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // xqh
    public final void b(Object obj, qoh qohVar) {
        rw2.u(obj);
        throw null;
    }

    @Override // xqh
    public final boolean c(zoh zohVar, zoh zohVar2) {
        this.b.getClass();
        return zohVar.zzc.equals(zohVar2.zzc);
    }

    @Override // xqh
    public final void d(Object obj, Object obj2) {
        yqh.o(this.b, obj, obj2);
    }

    @Override // xqh
    public final int e(zoh zohVar) {
        this.b.getClass();
        grh grhVar = zohVar.zzc;
        int i = grhVar.c;
        if (i != -1) {
            return i;
        }
        grhVar.c = 0;
        return 0;
    }

    @Override // xqh
    public final int f(zoh zohVar) {
        this.b.getClass();
        zohVar.zzc.getClass();
        return 506991;
    }

    @Override // xqh
    public final boolean g(Object obj) {
        rw2.u(obj);
        throw null;
    }

    @Override // xqh
    public final zoh zzc() {
        mnh mnhVar = this.a;
        return mnhVar instanceof zoh ? (zoh) ((zoh) mnhVar).h(4, null) : ((yoh) ((zoh) mnhVar).h(5, null)).b();
    }
}
