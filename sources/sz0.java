// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4b b;

    public /* synthetic */ sz0(w4b w4bVar, byte b) {
        this.a = b;
        this.b = w4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w4b w4bVar = this.b;
        switch (b) {
            case 0:
                w4bVar.a(true);
                break;
            case 1:
                w4bVar.a(true);
                break;
            case 2:
                w4bVar.a(true);
                break;
            case 3:
                if (!w4bVar.L && w4bVar.c0) {
                    w4bVar.e();
                    break;
                }
                break;
            default:
                w4bVar.a(true);
                break;
        }
    }
}
