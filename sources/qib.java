// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class qib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uib b;

    public /* synthetic */ qib(uib uibVar, byte b) {
        this.a = b;
        this.b = uibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uib uibVar = this.b;
        switch (b) {
            case 0:
                o3e o3eVar = new o3e();
                o3eVar.message = uibVar.S1.d.getText().toString();
                uibVar.c2 = ConnectionsManager.getInstance(uibVar.a).sendRequest(o3eVar, new dra(uibVar, (byte) 11));
                break;
            case 1:
                uibVar.Y0();
                break;
            default:
                qx3 qx3Var = uibVar.S1;
                if (uibVar.isShowing()) {
                    qx3Var.d.requestFocus();
                    nm.J3(qx3Var.d);
                    break;
                }
                break;
        }
    }
}
