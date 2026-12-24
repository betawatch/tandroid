// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w6b b;

    public /* synthetic */ u6b(w6b w6bVar, byte b) {
        this.a = b;
        this.b = w6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w6b w6bVar = this.b;
        switch (b) {
            case 0:
                w6bVar.X0 = false;
                if (!w6bVar.a1 && w6bVar.Y0) {
                    w6bVar.y(true);
                    break;
                }
                break;
            case 1:
                w6bVar.X0 = false;
                break;
            case 2:
                w6bVar.a1 = false;
                if (!w6bVar.X0 && w6bVar.Y0) {
                    w6bVar.y(true);
                    break;
                }
                break;
            default:
                w6bVar.a1 = false;
                break;
        }
    }
}
