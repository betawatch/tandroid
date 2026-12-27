// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5b b;

    public /* synthetic */ o5b(q5b q5bVar, byte b) {
        this.a = b;
        this.b = q5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.X0 = false;
                if (!q5bVar.a1 && q5bVar.Y0) {
                    q5bVar.y(true);
                    break;
                }
                break;
            case 1:
                q5bVar.X0 = false;
                break;
            case 2:
                q5bVar.a1 = false;
                if (!q5bVar.X0 && q5bVar.Y0) {
                    q5bVar.y(true);
                    break;
                }
                break;
            default:
                q5bVar.a1 = false;
                break;
        }
    }
}
