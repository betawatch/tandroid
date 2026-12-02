// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz b;

    public /* synthetic */ gz(qz qzVar, byte b) {
        this.a = b;
        this.b = qzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz qzVar = this.b;
        switch (b) {
            case 0:
                qzVar.onBackPressed();
                break;
            default:
                qzVar.V0();
                break;
        }
    }
}
