// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ldb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odb b;

    public /* synthetic */ ldb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                odbVar.u = false;
                odbVar.w = true;
                yt7.f(odbVar.c).k(yt7.C5, odbVar, Boolean.FALSE);
                break;
            case 1:
                odbVar.z = false;
                break;
            case 2:
                odbVar.k.clear();
                odbVar.d(true);
                break;
            default:
                yt7.f(odbVar.c).k(yt7.C5, odbVar);
                break;
        }
    }
}
