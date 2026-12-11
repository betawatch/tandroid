// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u8a b;

    public /* synthetic */ t8a(u8a u8aVar, byte b) {
        this.a = b;
        this.b = u8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u8a u8aVar = this.b;
        switch (b) {
            case 0:
                u8aVar.dismiss();
                break;
            default:
                u8aVar.b();
                break;
        }
    }
}
