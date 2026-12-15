// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class toa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lra b;
    public final /* synthetic */ int c;

    public /* synthetic */ toa(lra lraVar, int i, byte b) {
        this.a = b;
        this.b = lraVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lra lraVar = this.b;
        switch (b) {
            case 0:
                lraVar.h.scrollBy(0, i);
                break;
            case 1:
                lraVar.h.scrollBy(0, i);
                break;
            default:
                lraVar.h.scrollBy(0, i);
                break;
        }
    }
}
