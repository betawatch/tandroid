// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
