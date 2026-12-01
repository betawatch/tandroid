// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksc b;
    public final /* synthetic */ int c;

    public /* synthetic */ fsc(ksc kscVar, int i, byte b) {
        this.a = b;
        this.b = kscVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ksc kscVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new fsc(kscVar, i, (byte) 2));
                break;
            case 1:
                gl.d3(new fsc(kscVar, i, (byte) 3));
                break;
            case 2:
                kscVar.c(i);
                break;
            default:
                kscVar.a(i);
                break;
        }
    }
}
