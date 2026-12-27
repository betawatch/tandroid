// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qnb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nob b;

    public /* synthetic */ qnb(nob nobVar, byte b) {
        this.a = b;
        this.b = nobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nob nobVar = this.b;
        switch (b) {
            case 0:
                nobVar.s = true;
                nobVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                nobVar.R = false;
                nobVar.S = null;
                break;
        }
    }
}
