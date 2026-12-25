// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class orb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ srb b;

    public /* synthetic */ orb(srb srbVar, byte b) {
        this.a = b;
        this.b = srbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        srb srbVar = this.b;
        switch (b) {
            case 0:
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                tLMethod_messages_getWebPagePreview.message = srbVar.S1.d.getText().toString();
                srbVar.c2 = ConnectionsManager.getInstance(srbVar.a).sendRequest(tLMethod_messages_getWebPagePreview, new aja(srbVar, (byte) 12));
                break;
            case 1:
                srbVar.Y0();
                break;
            default:
                t04 t04Var = srbVar.S1;
                if (srbVar.isShowing()) {
                    t04Var.d.requestFocus();
                    cn.I3(t04Var.d);
                    break;
                }
                break;
        }
    }
}
