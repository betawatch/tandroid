// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class io4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvb b;

    public /* synthetic */ io4(rvb rvbVar, byte b) {
        this.a = b;
        this.b = rvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rvb rvbVar = this.b;
        switch (b) {
            case 0:
                yt7.e().k(yt7.y4, rvbVar, Boolean.TRUE, null, -1);
                break;
            default:
                rvbVar.r();
                break;
        }
    }
}
