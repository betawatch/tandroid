// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3c b;

    public /* synthetic */ n3c(u3c u3cVar, byte b) {
        this.a = b;
        this.b = u3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u3c u3cVar = this.b;
        switch (b) {
            case 0:
                u3cVar.b(false);
                break;
            case 1:
                u3cVar.c();
                break;
            default:
                u3cVar.b(false);
                break;
        }
    }
}
