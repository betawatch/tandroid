// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ptb b;

    public /* synthetic */ tm8(ptb ptbVar, byte b) {
        this.a = b;
        this.b = ptbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ptb ptbVar = this.b;
        switch (b) {
            case 0:
                ptbVar.dismiss();
                break;
            case 1:
                ptbVar.dismiss();
                break;
            default:
                ptbVar.onBackPressed();
                break;
        }
    }
}
