// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3b b;

    public /* synthetic */ sz0(x3b x3bVar, byte b) {
        this.a = b;
        this.b = x3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x3b x3bVar = this.b;
        switch (b) {
            case 0:
                x3bVar.a(true);
                break;
            case 1:
                x3bVar.a(true);
                break;
            case 2:
                x3bVar.a(true);
                break;
            case 3:
                if (!x3bVar.L && x3bVar.c0) {
                    x3bVar.e();
                    break;
                }
                break;
            default:
                x3bVar.a(true);
                break;
        }
    }
}
