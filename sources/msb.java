// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class msb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsb b;

    public /* synthetic */ msb(qsb qsbVar, byte b) {
        this.a = b;
        this.b = qsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qsb qsbVar = this.b;
        switch (b) {
            case 0:
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                tLMethod_messages_getWebPagePreview.message = qsbVar.S1.d.getText().toString();
                qsbVar.c2 = ConnectionsManager.getInstance(qsbVar.a).sendRequest(tLMethod_messages_getWebPagePreview, new aka(qsbVar, (byte) 12));
                break;
            case 1:
                qsbVar.Y0();
                break;
            default:
                v04 v04Var = qsbVar.S1;
                if (qsbVar.isShowing()) {
                    v04Var.d.requestFocus();
                    cn.I3(v04Var.d);
                    break;
                }
                break;
        }
    }
}
