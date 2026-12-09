// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c9a b;

    public /* synthetic */ b9a(c9a c9aVar, byte b) {
        this.a = b;
        this.b = c9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c9a c9aVar = this.b;
        switch (b) {
            case 0:
                c9aVar.dismiss();
                break;
            default:
                c9aVar.b();
                break;
        }
    }
}
