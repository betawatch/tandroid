// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hrb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lrb b;

    public /* synthetic */ hrb(lrb lrbVar, byte b) {
        this.a = b;
        this.b = lrbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lrb lrbVar = this.b;
        switch (b) {
            case 0:
                j7d j7dVar = new j7d();
                j7dVar.message = lrbVar.S1.d.getText().toString();
                lrbVar.c2 = ConnectionsManager.getInstance(lrbVar.a).sendRequest(j7dVar, new sia(lrbVar, (byte) 12));
                break;
            case 1:
                lrbVar.Y0();
                break;
            default:
                p04 p04Var = lrbVar.S1;
                if (lrbVar.isShowing()) {
                    p04Var.d.requestFocus();
                    an.J3(p04Var.d);
                    break;
                }
                break;
        }
    }
}
