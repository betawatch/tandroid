// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class g8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h8a b;

    public /* synthetic */ g8a(h8a h8aVar, byte b) {
        this.a = b;
        this.b = h8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h8a h8aVar = this.b;
        switch (b) {
            case 0:
                h8aVar.dismiss();
                break;
            default:
                h8aVar.b();
                break;
        }
    }
}
