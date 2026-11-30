// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class crc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hrc b;
    public final /* synthetic */ int c;

    public /* synthetic */ crc(hrc hrcVar, int i, byte b) {
        this.a = b;
        this.b = hrcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hrc hrcVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new crc(hrcVar, i, (byte) 2));
                break;
            case 1:
                hl.d3(new crc(hrcVar, i, (byte) 3));
                break;
            case 2:
                hrcVar.c(i);
                break;
            default:
                hrcVar.a(i);
                break;
        }
    }
}
