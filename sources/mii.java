// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mii implements tii {
    public final jfi a;
    public final dji b;

    public mii(dji djiVar, ogi ogiVar, jfi jfiVar) {
        this.b = djiVar;
        this.a = jfiVar;
    }

    @Override // tii
    public final void a(Object obj) {
        this.b.getClass();
        cji cjiVar = ((vgi) obj).zzc;
        if (cjiVar.d) {
            cjiVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // tii
    public final boolean b(vgi vgiVar, vgi vgiVar2) {
        this.b.getClass();
        return vgiVar.zzc.equals(vgiVar2.zzc);
    }

    @Override // tii
    public final void c(Object obj, Object obj2) {
        uii.o(this.b, obj, obj2);
    }

    @Override // tii
    public final void d(Object obj, vrf vrfVar) {
        du2.u(obj);
        throw null;
    }

    @Override // tii
    public final int e(vgi vgiVar) {
        this.b.getClass();
        cji cjiVar = vgiVar.zzc;
        int i = cjiVar.c;
        if (i != -1) {
            return i;
        }
        cjiVar.c = 0;
        return 0;
    }

    @Override // tii
    public final int f(vgi vgiVar) {
        this.b.getClass();
        vgiVar.zzc.getClass();
        return 506991;
    }

    @Override // tii
    public final boolean g(Object obj) {
        du2.u(obj);
        throw null;
    }

    @Override // tii
    public final vgi zzc() {
        jfi jfiVar = this.a;
        return jfiVar instanceof vgi ? (vgi) ((vgi) jfiVar).h(4, null) : ((ugi) ((vgi) jfiVar).h(5, null)).b();
    }
}
