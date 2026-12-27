// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksb b;

    public /* synthetic */ gsb(ksb ksbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                t8d t8dVar = new t8d();
                t8dVar.message = ksbVar.S1.d.getText().toString();
                ksbVar.c2 = ConnectionsManager.getInstance(ksbVar.a).sendRequest(t8dVar, new sja(ksbVar, (byte) 12));
                break;
            case 1:
                ksbVar.Y0();
                break;
            default:
                q04 q04Var = ksbVar.S1;
                if (ksbVar.isShowing()) {
                    q04Var.d.requestFocus();
                    an.J3(q04Var.d);
                    break;
                }
                break;
        }
    }
}
