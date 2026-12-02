// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
