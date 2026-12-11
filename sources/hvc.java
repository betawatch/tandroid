// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nvc b;
    public final /* synthetic */ int c;

    public /* synthetic */ hvc(nvc nvcVar, int i, byte b) {
        this.a = b;
        this.b = nvcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nvc nvcVar = this.b;
        switch (b) {
            case 0:
                am.f3(new hvc(nvcVar, i, (byte) 2));
                break;
            case 1:
                am.f3(new hvc(nvcVar, i, (byte) 3));
                break;
            case 2:
                nvcVar.c(i);
                break;
            default:
                nvcVar.a(i);
                break;
        }
    }
}
