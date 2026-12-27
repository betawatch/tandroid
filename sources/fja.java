// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gja b;

    public /* synthetic */ fja(gja gjaVar, byte b) {
        this.a = b;
        this.b = gjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gja gjaVar = this.b;
        switch (b) {
            case 0:
                gjaVar.dismiss();
                break;
            default:
                gjaVar.b();
                break;
        }
    }
}
