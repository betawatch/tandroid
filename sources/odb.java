// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class odb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ odb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.s = true;
                mebVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                mebVar.R = false;
                mebVar.S = null;
                break;
        }
    }
}
