// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ci0 implements bi0 {
    public final /* synthetic */ f2b a;

    public ci0(f2b f2bVar) {
        this.a = f2bVar;
    }

    @Override // bi0
    public final void a(sw2 sw2Var) {
        boolean c = sw2Var.c();
        f2b f2bVar = this.a;
        if (c) {
            f2bVar.j(null, f2bVar.E);
            return;
        }
        zzb zzbVar = f2bVar.u;
        if (zzbVar != null) {
            ((xa5) zzbVar.b).onConnectionFailed(sw2Var);
        }
    }
}
