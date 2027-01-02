// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class d6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6b b;

    public /* synthetic */ d6b(h6b h6bVar, byte b) {
        this.a = b;
        this.b = h6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h6b h6bVar = this.b;
        switch (b) {
            case 0:
                vce vceVar = new vce();
                vceVar.message = h6bVar.S1.d.getText().toString();
                h6bVar.c2 = ConnectionsManager.getInstance(h6bVar.a).sendRequest(vceVar, new xfa(h6bVar, (byte) 11));
                break;
            case 1:
                h6bVar.Y0();
                break;
            default:
                qu3 qu3Var = h6bVar.S1;
                if (h6bVar.isShowing()) {
                    qu3Var.d.requestFocus();
                    pm.J3(qu3Var.d);
                    break;
                }
                break;
        }
    }
}
