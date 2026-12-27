// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6b b;

    public /* synthetic */ n6b(p6b p6bVar, byte b) {
        this.a = b;
        this.b = p6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p6b p6bVar = this.b;
        switch (b) {
            case 0:
                p6bVar.X0 = false;
                if (!p6bVar.a1 && p6bVar.Y0) {
                    p6bVar.y(true);
                    break;
                }
                break;
            case 1:
                p6bVar.X0 = false;
                break;
            case 2:
                p6bVar.a1 = false;
                if (!p6bVar.X0 && p6bVar.Y0) {
                    p6bVar.y(true);
                    break;
                }
                break;
            default:
                p6bVar.a1 = false;
                break;
        }
    }
}
