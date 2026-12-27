// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ k5a(y5a y5aVar, Exception exc, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.l(exc);
                break;
            case 1:
                y5aVar.l(exc);
                break;
            case 2:
                y5aVar.l(exc);
                break;
            default:
                y5aVar.l(exc);
                break;
        }
    }
}
