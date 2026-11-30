// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uuc b;

    public /* synthetic */ tuc(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new tuc(uucVar, (byte) 1));
                break;
            default:
                uucVar.a();
                break;
        }
    }
}
