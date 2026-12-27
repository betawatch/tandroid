// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ npb b;

    public /* synthetic */ pob(npb npbVar, byte b) {
        this.a = b;
        this.b = npbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        npb npbVar = this.b;
        switch (b) {
            case 0:
                npbVar.s = true;
                npbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                npbVar.R = false;
                npbVar.S = null;
                break;
        }
    }
}
