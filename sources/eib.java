// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class eib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ eib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.j0(false);
                kjbVar.f2 = null;
                break;
            case 1:
                kjbVar.j0(false);
                kjbVar.f2 = null;
                break;
            default:
                kjbVar.T();
                break;
        }
    }
}
