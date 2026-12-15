// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ffb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cgb b;

    public /* synthetic */ ffb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cgb cgbVar = this.b;
        switch (b) {
            case 0:
                cgbVar.s = true;
                cgbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                cgbVar.R = false;
                cgbVar.S = null;
                break;
        }
    }
}
