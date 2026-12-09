// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z1c b;

    public /* synthetic */ r1c(z1c z1cVar, byte b) {
        this.a = b;
        this.b = z1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z1c z1cVar = this.b;
        switch (b) {
            case 0:
                z1cVar.b(false);
                break;
            case 1:
                z1cVar.c();
                break;
            default:
                z1cVar.b(false);
                break;
        }
    }
}
