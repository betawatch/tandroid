// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qyb b;

    public /* synthetic */ iyb(qyb qybVar, byte b) {
        this.a = b;
        this.b = qybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qyb qybVar = this.b;
        switch (b) {
            case 0:
                qybVar.b(false);
                break;
            case 1:
                qybVar.c();
                break;
            default:
                qybVar.b(false);
                break;
        }
    }
}
