// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x9c b;

    public /* synthetic */ g9c(x9c x9cVar, byte b) {
        this.a = b;
        this.b = x9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x9c x9cVar = this.b;
        switch (b) {
            case 0:
                if (x9cVar.i()) {
                    x9cVar.j();
                    break;
                }
                break;
            default:
                n9c n9cVar = x9cVar.K;
                n9cVar.G1(true);
                l9c l9cVar = x9cVar.y;
                l9cVar.G1(true);
                x9cVar.N.a(true, true);
                bm.Y3(l9cVar);
                bm.Y3(n9cVar);
                break;
        }
    }
}
