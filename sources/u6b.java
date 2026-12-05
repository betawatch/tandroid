// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k7b b;

    public /* synthetic */ u6b(k7b k7bVar, byte b) {
        this.a = b;
        this.b = k7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k7b k7bVar = this.b;
        switch (b) {
            case 0:
                k7bVar.J1 = true;
                k7bVar.z0(null);
                pl.f3(new u6b(k7bVar, (byte) 1), 240L);
                break;
            case 1:
                k7bVar.dismiss();
                break;
            default:
                z6b z6bVar = k7bVar.o1;
                z6bVar.G = false;
                z6bVar.invalidate();
                break;
        }
    }
}
