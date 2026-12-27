// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gia b;

    public /* synthetic */ fia(gia giaVar, byte b) {
        this.a = b;
        this.b = giaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gia giaVar = this.b;
        switch (b) {
            case 0:
                giaVar.dismiss();
                break;
            default:
                giaVar.b();
                break;
        }
    }
}
