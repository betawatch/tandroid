// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ruc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wuc b;
    public final /* synthetic */ int c;

    public /* synthetic */ ruc(wuc wucVar, int i, byte b) {
        this.a = b;
        this.b = wucVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wuc wucVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new ruc(wucVar, i, (byte) 2));
                break;
            case 1:
                pl.e3(new ruc(wucVar, i, (byte) 3));
                break;
            case 2:
                wucVar.c(i);
                break;
            default:
                wucVar.a(i);
                break;
        }
    }
}
